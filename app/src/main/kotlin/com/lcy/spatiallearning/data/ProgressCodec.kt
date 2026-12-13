package com.lcy.spatiallearning.data

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.state.*
import kotlinx.serialization.json.*
import java.nio.ByteBuffer
import java.nio.charset.CodingErrorAction

class ProgressCodec(val reducer: LearningReducer) {
    fun encode(progress: SavedProgress): ByteArray {
        val s=progress.state
        val json=buildJsonObject {
            put("schemaVersion",6);put("revision",s.revision);put("lastLesson",s.lastLesson?.let { JsonPrimitive(it.name) } ?: JsonNull)
            putJsonObject("settings") { put("audioEnabled",s.settings.audioEnabled);put("reducedMotion",s.settings.reducedMotion)
                put("musicEnabled",s.settings.musicEnabled);put("autoNarrate",s.settings.autoNarrate)
                putJsonArray("levels") { add(s.settings.musicLevel); add(s.settings.cueLevel); add(s.settings.voiceLevel) }
            }
            putJsonObject("clues") { s.clues.forEach { (k,v)->put(k,v) } }
            putJsonObject("lessons") { s.lessons.forEach { (id,p)->putJsonObject(id.name) {
                put("stepId",p.stepId)
                putJsonObject("parameters") {
                    put("u",vector(p.parameters.basis.u));put("v",vector(p.parameters.basis.v));put("amount",p.parameters.amount);put("height",p.parameters.height)
                    if (id == LessonId.DISTANCE) { put("k",p.parameters.knn.k); put("xScale",p.parameters.knn.xScale) }
                }
                put("visited",JsonArray(p.visited.sorted().map(::JsonPrimitive)))
                putJsonObject("exercises") { p.exercises.forEach { (k,e)->putJsonObject(k) {
                    put("attempts",e.attempts);put("hintsUsed",e.hintsUsed);put("explanationViewed",e.explanationViewed)
                    put("solved",e.solved);put("independentCorrect",e.independentCorrect);put("afterExplanationCorrect",e.afterExplanationCorrect)
                    put("answer",e.answer?.let(::JsonPrimitive) ?: JsonNull)
                    put("selectedSamples",JsonArray(e.selectedSamples.map(::JsonPrimitive)))
                } } }
            } } }
        }
        val bytes=json.toString().toByteArray(Charsets.UTF_8)
        val checked=decode(bytes)
        require(checked is DecodedProgress.Ready && checked.notices.isEmpty()) { "Refusing to save an invalid snapshot: $checked" }
        return bytes
    }
    fun decode(bytes: ByteArray): DecodedProgress = try {
        if(bytes.size>1_048_576) throw ContentException("save","Payload exceeds 1 MiB")
        val text=Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString()
        val raw=parse(text,"save") as? JsonObject ?: throw ContentException("save","Expected object")
        val version=(raw["schemaVersion"] as? JsonPrimitive)?.takeUnless { it.isString }?.intOrNull ?: throw ContentException("save","Missing integer version")
        if(version !in 1..6) DecodedProgress.Unsupported(version) else {
            val notes=linkedSetOf<String>()
            val root=if(version==1) {
                fields(raw,"v1","schemaVersion","revision","lastLesson","lessons","clues","soundEnabled","reducedMotion")
                notes.add("MIGRATED_V1")
                JsonObject(raw.filterKeys { it !in setOf("soundEnabled","reducedMotion") } + ("settings" to buildJsonObject { put("audioEnabled",raw["soundEnabled"]!!);put("reducedMotion",raw["reducedMotion"]!!) }))
            } else raw
            val f=fields(root,"save","schemaVersion","revision","lastLesson","lessons","clues","settings")
            val revNode=f.node("revision") as? JsonPrimitive
            val revision=revNode?.takeUnless { it.isString }?.longOrNull ?: f.bad("Invalid revision")
            if(revision<0 || revision>Long.MAX_VALUE-1024) f.bad("Revision outside limits")
            val settings = if (version < 3) {
                if (version == 2) notes.add("MIGRATED_V2")
                fields(f.node("settings"),"settings","audioEnabled","reducedMotion").let { Settings(it.bool("audioEnabled"),it.bool("reducedMotion")) }
            } else {
                val extra = when (version) {
                    6 -> arrayOf("musicEnabled", "autoNarrate")
                    5 -> arrayOf("musicEnabled")
                    else -> emptyArray()
                }
                val sf=fields(f.node("settings"),"settings","audioEnabled","reducedMotion","levels",*extra)
                val levels=sf.array("levels").map { value ->
                    (value as? JsonPrimitive)?.takeUnless { it.isString }?.intOrNull?.takeIf { it in 0..4 } ?: sf.bad("Invalid audio level")
                }
                // V5 had no voice track. V3/V4 already carried its preferred volume, including mute.
                val expected=if (version==5) 2 else 3
                if (levels.size != expected) sf.bad("Expected $expected audio levels")
                Settings(sf.bool("audioEnabled"),sf.bool("reducedMotion"),levels[0],levels[1],
                    musicEnabled=version<5 || sf.bool("musicEnabled"),
                    voiceLevel=levels.getOrElse(2) { Settings().voiceLevel },
                    autoNarrate=version>=6 && sf.bool("autoNarrate"))
            }
            if(version in 3..5) notes.add("MIGRATED_V$version")
            val initial=reducer.initial()
            val lessonObjects=f.node("lessons") as? JsonObject ?: f.bad("Invalid lessons")
            if(lessonObjects.keys.any { key -> initial.lessons.keys.none { it.name==key } }) f.bad("Unknown lesson in save")
            val lessons=initial.lessons.mapValues { (id,default)->
                val n=lessonObjects[id.name]
                if(n==null) { if(id!=LessonId.DISTANCE || version>=4) notes.add("MISSING_LESSON:$id");default } else {
                    val lf=fields(n,id.name,"stepId","parameters","visited","exercises")
                    val l=reducer.catalog.lessons.getValue(id)
                    val step=l.steps.firstOrNull { it.id==lf.text("stepId") } ?: l.steps.first().also { notes.add("UNKNOWN_STEP:$id") }
                    val extra = if(id == LessonId.DISTANCE) arrayOf("k","xScale") else emptyArray()
                    val pf=fields(lf.node("parameters"),"$id.parameters","u","v","amount","height",*extra)
                    val basis=try { orthonormalBasis(PlaneBasis(readVector(pf.node("u")),readVector(pf.node("v")))) } catch(e: MathInputException) { notes.add("INVALID_BASIS:$id");step.initial.basis }
                    val amount=pf.number("amount");val height=pf.number("height")
                    var params=Parameters(basis,amount.coerceIn(0.0,1.0),height.coerceIn(-1.0,12.0))
                    if(id == LessonId.DISTANCE) {
                        val stored = KnnSettings(pf.integer("k"),pf.number("xScale"))
                        if(!stored.valid()) notes.add("PARAMETERS_RECOVERED:$id")
                        params = params.copy(knn=if(stored.valid()) stored else step.initial.knn)
                    }
                    if(params.amount!=amount || params.height!=height) notes.add("PARAMETERS_RECOVERED:$id")
                    if(!step.adjustable && params!=step.initial) { params=step.initial;notes.add("LOCKED_PARAMETERS_RESET:$id") }
                    val visited=lf.array("visited").map { (it as? JsonPrimitive)?.takeIf { v->v.isString }?.content ?: lf.bad("Invalid visited ID") }
                    val validVisited=visited.filter { key->l.steps.any { it.id==key } }.toSet()
                    if(validVisited.size!=visited.size) notes.add("VISITED_RECOVERED:$id")
                    val exObjects=lf.node("exercises") as? JsonObject ?: lf.bad("Invalid exercises")
                    val ex=linkedMapOf<String,ExerciseProgress>()
                    for((key,value) in exObjects) {
                        val definition=reducer.catalog.exercises[key]?.takeIf { it.lesson==id }
                        if(definition==null) { notes.add("UNKNOWN_EXERCISE:$key");continue }
                        val ef=fields(value,key,"attempts","hintsUsed","explanationViewed","solved","independentCorrect","afterExplanationCorrect","answer","selectedSamples")
                        val a=ef.integer("attempts");val h=ef.integer("hintsUsed")
                        val attempts=a.coerceIn(0,1_000_000);val hints=h.coerceIn(0,definition.hints.size)
                        if(a!=attempts || h!=hints) notes.add("COUNTERS_RECOVERED:$key")
                        val explained=ef.bool("explanationViewed")
                        val solved=ef.bool("solved") && attempts>0
                        val independent=ef.bool("independentCorrect") && solved
                        val after=ef.bool("afterExplanationCorrect") && solved && explained
                        if(solved!=ef.bool("solved") || independent!=ef.bool("independentCorrect") || after!=ef.bool("afterExplanationCorrect")) notes.add("STATUS_RECOVERED:$key")
                        val answer=if(ef.node("answer")==JsonNull) null else ef.text("answer")
                        val validAnswer=answer?.takeIf { choice->definition.choices.any { it.id==choice } }
                        if(answer!=validAnswer) notes.add("ANSWER_RECOVERED:$key")
                        val selected=if("selectedSamples" in ef.value) ef.array("selectedSamples").map {
                            (it as? JsonPrimitive)?.takeUnless { p->p.isString }?.intOrNull ?: ef.bad("Invalid selected sample index")
                        } else emptyList()
                        val validSelection=if(definition.kind==ExerciseKind.PROJECTION_PAIR && selected.size<=2 && selected.distinct().size==selected.size && selected.all { it in reducer.catalog.datasets.getValue(definition.datasetId).points.indices }) selected else emptyList()
                        if(validSelection!=selected) notes.add("SELECTION_RECOVERED:$key")
                        ex[key]=ExerciseProgress(attempts,hints,explained,solved,independent,after,validAnswer,immutable(validSelection))
                    }
                    LessonProgress(step.id,params,java.util.Collections.unmodifiableSet(validVisited),immutable(ex))
                }
            }
            val cluesObj=f.node("clues") as? JsonObject ?: f.bad("Invalid clues")
            val clues=cluesObj.filterKeys { it in reducer.catalog.clues }.mapValues { boolean(it.value,"clues.${it.key}") }
            if(clues.size!=cluesObj.size) notes.add("CLUES_RECOVERED")
            val last=if(f.node("lastLesson")==JsonNull) null else initial.lessons.keys.firstOrNull { it.name==f.text("lastLesson") }.also { if(it==null) notes.add("LAST_LESSON_RECOVERED") }
            DecodedProgress.Ready(SavedProgress(LearningState(revision=revision,lastLesson=last,lessons=immutable(lessons),clues=immutable(clues),settings=settings)),immutable(notes.toList()))
        }
    } catch(e: Exception) { DecodedProgress.Corrupt(e.message ?: "Malformed saved progress") }
    private fun vector(v: Vec3)=JsonArray(listOf(v.x,v.y,v.z).map(::JsonPrimitive))
    private fun readVector(n: JsonElement): Vec3 {
        val a=n as? JsonArray ?: throw ContentException("basis","Expected array")
        if(a.size!=3) throw ContentException("basis","Expected three coordinates")
        return Vec3(number(a[0],"basis"),number(a[1],"basis"),number(a[2],"basis"))
    }
}
