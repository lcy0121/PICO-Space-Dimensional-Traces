package com.lcy.spatiallearning.content

import com.lcy.spatiallearning.core.math.Vec2
import kotlinx.serialization.json.*

class ContentRepository(private val read: (String)->String) {
    fun loadCatalog(): ContentCatalog {
        fun document(name: String,key: String): Fields {
            val text=try { read(name) } catch(e: Exception) { throw ContentException(name,"Cannot read asset: ${e.message}") }
            return fields(parse(text,name),name,"schemaVersion",key,*if(key=="lessons") arrayOf("clues") else emptyArray()).also {
                if(it.integer("schemaVersion")!=1) it.bad("Unsupported content schema")
            }
        }
        val data=document("datasets.json","datasets").array("datasets").mapIndexed { i,n ->
            val f=fields(n,"datasets[$i]","id","dimension","generation","points","labels")
            Dataset(f.text("id"),f.integer("dimension"),f.text("generation"),immutable(f.array("points").mapIndexed { j,p ->
                immutable((p as? JsonArray ?: f.bad("Point $j must be an array")).map { number(it,"${f.path}.points[$j]") })
            }),immutable((if("labels" in f.value) f.array("labels") else JsonArray(emptyList())).map { boolean(it,"${f.path}.labels") }))
        }
        val exercises=document("exercises.json","exercises").array("exercises").mapIndexed { i,n ->
            val f=fields(n,"exercises[$i]","id","lesson","datasetId","kind","prompt","choices","correctChoice","hints","explanation","threshold","probe")
            val choices=f.array("choices").map { fields(it,"${f.path}.choice","id","text").let { c -> Choice(c.text("id"),c.text("text")) } }
            val hints=f.array("hints").map { (it as? JsonPrimitive)?.takeIf { p -> p.isString }?.content ?: f.bad("Hint must be text") }
            val probe=(f.value["probe"] as? JsonArray)?.let { a -> if(a.size!=2) f.bad("Probe must have 2 coordinates");Vec2(number(a[0],"probe"),number(a[1],"probe")) }
            if("probe" in f.value && probe==null) f.bad("Invalid probe")
            Exercise(f.text("id"),enumValue(f.text("lesson"),f.path),f.text("datasetId"),enumValue(f.text("kind"),f.path),f.text("prompt"),immutable(choices),f.text("correctChoice"),immutable(hints),f.text("explanation"),if("threshold" in f.value) f.number("threshold") else null,probe)
        }
        val doc=document("lessons.json","lessons")
        val lessons=doc.array("lessons").mapIndexed { i,n ->
            val f=fields(n,"lessons[$i]","id","title","available","steps")
            val steps=f.array("steps").map { node ->
                val st=fields(node,"${f.path}.steps","id","datasetId","text","adjustable","basis","amount","height","optional","exerciseId","clueId")
                Step(st.text("id"),st.text("datasetId"),st.text("text"),st.bool("adjustable"),Parameters(basis(st.text("basis")),st.number("amount"),st.number("height")),st.bool("optional"),st.optionalText("exerciseId"),st.optionalText("clueId"))
            }
            Lesson(enumValue(f.text("id"),f.path),f.text("title"),f.bool("available"),immutable(steps))
        }
        val clues=doc.array("clues").map { fields(it,"clues","id","text").let { f -> f.text("id") to f.text("text") } }
        fun <T,K> index(items: List<T>,key: (T)->K,path: String): Map<K,T> {
            if(items.map(key).distinct().size!=items.size) throw ContentException(path,"Duplicate ID")
            return immutable(items.associateBy(key))
        }
        if(clues.map { it.first }.distinct().size!=clues.size) throw ContentException("clues","Duplicate ID")
        return ContentCatalog(index(lessons,{it.id},"lessons"),index(data,{it.id},"datasets"),index(exercises,{it.id},"exercises"),immutable(clues.toMap()),loadArchive(read)).also(ContentValidator::validate)
    }
}
