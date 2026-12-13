package com.lcy.spatiallearning.content

import com.lcy.spatiallearning.core.math.*

object ContentValidator {
    fun validate(c: ContentCatalog) {
        fun requireAt(ok: Boolean,path: String,why: String) { if(!ok) throw ContentException(path,why) }
        val id=Regex("[A-Za-z][A-Za-z0-9_.-]{0,79}")
        requireAt(c.lessons.keys==LessonId.entries.toSet(),"lessons","Expected all stable lesson IDs")
        requireAt(c.lessons.filterValues { it.available }.keys==LessonId.entries.toSet(),"lessons","Expected all three main topics")
        for(d in c.datasets.values) {
            requireAt(id.matches(d.id) && d.generation.isNotBlank(),d.id,"Invalid provenance or ID")
            requireAt(d.dimension in 2..3 && d.points.size in 1..256,d.id,"Invalid dataset size or dimension")
            requireAt(d.points.all { it.size==d.dimension && it.all(Double::isFinite) },d.id,"Invalid coordinates")
            requireAt(d.labels.isEmpty() || d.labels.size==d.points.size,d.id,"Label count mismatch")
        }
        val steps=c.lessons.values.flatMap { it.steps }
        requireAt(steps.map { it.id }.distinct().size==steps.size,"steps","Duplicate ID")
        for(l in c.lessons.values) {
            requireAt(l.title.isNotBlank() && l.question.isNotBlank() && (if(l.available) l.steps.isNotEmpty() else l.steps.isEmpty()),l.id.name,"Invalid lesson availability")
            for(s in l.steps) {
                requireAt(id.matches(s.id) && s.id.startsWith(l.id.name.lowercase()+".") && s.title.isNotBlank() && s.text.isNotBlank(),s.id,"Invalid step ID or text")
                val d=c.datasets[s.datasetId] ?: throw ContentException(s.id,"Missing dataset ${s.datasetId}")
                requireAt(d.dimension==if(l.id==LessonId.PROJECTION) 3 else 2,s.id,"Dataset dimension does not match topic")
                requireAt(s.initial.amount in 0.0..1.0 && s.initial.height in -1.0..12.0,s.id,"Initial parameter outside limits")
                if (l.id == LessonId.DISTANCE) {
                    requireAt(s.query != null && s.initial.knn.valid() && d.points.size in 5..8 &&
                        d.sampleIds.size == d.points.size && d.sampleIds.distinct().size == d.points.size &&
                        d.sampleIds.all(id::matches) && d.labels.size == d.points.size && d.labels.toSet().size == 2,
                        s.id, "Invalid KNN query, parameters or training beacons")
                } else requireAt(s.query == null && s.initial.knn == KnnSettings(),s.id,"Unexpected KNN settings")
                s.clueId?.let { requireAt(it in c.clues,s.id,"Missing clue") }
                s.exerciseId?.let { ref ->
                    val e=c.exercises[ref] ?: throw ContentException(s.id,"Missing exercise $ref")
                    requireAt(e.lesson==l.id && e.datasetId==s.datasetId,s.id,"Exercise context mismatch")
                    if(e.kind in setOf(ExerciseKind.PROJECTION_RATIO,ExerciseKind.RECONSTRUCTION_RATIO,ExerciseKind.MAPPING_SEPARATION)) requireAt(s.adjustable,s.id,"Parameter exercise has no adjustment route")
                }
            }
        }
        for(e in c.exercises.values) {
            requireAt(id.matches(e.id) && listOf(e.prompt,e.explanation,e.success,e.retry).all { it.isNotBlank() },e.id,"Missing exercise text")
            requireAt(e.choices.size>=2 && e.choices.map { it.id }.distinct().size==e.choices.size && e.choices.all { id.matches(it.id) && it.text.isNotBlank() },e.id,"Invalid choices")
            requireAt(e.correctChoice in e.choices.map { it.id } && e.hints.size in 1..2 && e.hints.all { it.isNotBlank() },e.id,"Invalid answer or hints")
            val d=c.datasets[e.datasetId] ?: throw ContentException(e.id,"Missing dataset")
            requireAt(steps.count { it.exerciseId==e.id }==1,e.id,"Exercise must have one owning step")
            val allowed = when (e.kind) {
                ExerciseKind.KNN_PREDICTION, ExerciseKind.KNN_SCALE, ExerciseKind.KNN_VOTE -> e.lesson == LessonId.DISTANCE
                ExerciseKind.MAPPING_PREDICTION, ExerciseKind.MAPPING_SEPARATION -> e.lesson == LessonId.MAPPING
                ExerciseKind.CHOICE -> true
                else -> e.lesson == LessonId.PROJECTION
            }
            requireAt(allowed,e.id,"Rule/topic mismatch")
            if (e.lesson == LessonId.DISTANCE) {
                val owner = steps.single { it.exerciseId == e.id }
                if (e.kind == ExerciseKind.KNN_PREDICTION) {
                    val expected = classifyNeighbors(d.beacons(),owner.query!!,owner.initial.knn).prediction
                    requireAt(!owner.adjustable && e.correctChoice == expected && e.choices.map { it.id }.toSet()==setOf("A","B"),e.id,"Invalid blind prediction")
                } else requireAt(owner.adjustable,e.id,"Expected adjustable neighbors")
            }
            val ratio=e.kind in setOf(ExerciseKind.PROJECTION_RATIO,ExerciseKind.RECONSTRUCTION_RATIO)
            requireAt(if(ratio) e.threshold!=null && e.threshold in 0.0..1.0 else e.threshold==null,e.id,"Invalid threshold")
            requireAt((e.kind==ExerciseKind.MAPPING_PREDICTION)==(e.probe!=null),e.id,"Invalid probe rule")
            if(e.kind==ExerciseKind.PROJECTION_PAIR) {
                val owner=steps.single { it.exerciseId==e.id }
                requireAt(!owner.adjustable,e.id,"Pair question requires a fixed projection")
                val projected=project(d.points3(),owner.initial.basis).projected
                requireAt(d.points.indices.any { a->(a+1 until d.points.size).any { b->
                    d.points[a]!=d.points[b] && Math.hypot(projected[a].x-projected[b].x,projected[a].y-projected[b].y)<=1e-9
                } },e.id,"Pair question has no valid distinct samples")
            }
            if(e.kind==ExerciseKind.MAPPING_PREDICTION) {
                val owner=steps.single { it.exerciseId==e.id }
                requireAt(!owner.adjustable && e.choices.map { it.id }.toSet()==setOf("positive","negative"),e.id,"Prediction requires fixed parameters and positive/negative choices")
                val answer=if(classify(e.probe!!,owner.initial.amount,owner.initial.height)) "positive" else "negative"
                requireAt(e.correctChoice==answer,e.id,"Prediction answer contradicts fixed parameters")
            }
            if(ratio) requireAt(project(d.points3(),basis("XY")).totalVariance>0.0,e.id,"Ratio question cannot use zero variance")
            if(e.kind==ExerciseKind.MAPPING_SEPARATION) requireAt(d.labels.size==d.points.size && d.labels.toSet()==setOf(false,true),e.id,"Separation requires both labels")
        }
        validateArchive(c)
        c.clues.forEach { (key,value)->requireAt(id.matches(key) && value.isNotBlank(),key,"Invalid clue") }
    }
}
