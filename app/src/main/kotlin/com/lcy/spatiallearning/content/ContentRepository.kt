package com.lcy.spatiallearning.content

import com.lcy.spatiallearning.core.math.*
import kotlinx.serialization.json.*

class ContentRepository(private val read: (String)->String) {
    fun loadCatalog(): ContentCatalog {
        fun document(name: String,key: String,version: Int): Fields {
            val text=try { read(name) } catch(e: Exception) { throw ContentException(name,"Cannot read asset: ${e.message}") }
            return fields(parse(text,name),name,"schemaVersion",key,*if(key=="lessons") arrayOf("clues") else emptyArray()).also {
                if(it.integer("schemaVersion")!=version) it.bad("Unsupported content schema")
            }
        }
        val data=document("datasets.json","datasets",1).array("datasets").mapIndexed { i,n ->
            val f=fields(n,"datasets[$i]","id","dimension","generation","points","labels","sampleIds")
            Dataset(f.text("id"),f.integer("dimension"),f.text("generation"),immutable(f.array("points").mapIndexed { j,p ->
                immutable((p as? JsonArray ?: f.bad("Point $j must be an array")).map { number(it,"${f.path}.points[$j]") })
            }),immutable((if("labels" in f.value) f.array("labels") else JsonArray(emptyList())).map { boolean(it,"${f.path}.labels") }),
                immutable(f.value["sampleIds"]?.let { f.array("sampleIds").map { item ->
                    (item as? JsonPrimitive)?.takeIf { it.isString }?.content ?: f.bad("Invalid sample ID")
                } }.orEmpty()))
        }
        val exercises=document("exercises.json","exercises",2).array("exercises").mapIndexed { i,n ->
            val f=fields(n,"exercises[$i]","id","lesson","datasetId","kind","prompt","choices","correctChoice","hints","explanation","success","retry","threshold","probe")
            val choices=f.array("choices").map { fields(it,"${f.path}.choice","id","text").let { c -> Choice(c.text("id"),c.text("text")) } }
            val hints=f.array("hints").map { (it as? JsonPrimitive)?.takeIf { p -> p.isString }?.content ?: f.bad("Hint must be text") }
            val probe=(f.value["probe"] as? JsonArray)?.let { a -> if(a.size!=2) f.bad("Probe must have 2 coordinates");Vec2(number(a[0],"probe"),number(a[1],"probe")) }
            if("probe" in f.value && probe==null) f.bad("Invalid probe")
            Exercise(f.text("id"),enumValue(f.text("lesson"),f.path),f.text("datasetId"),enumValue(f.text("kind"),f.path),f.text("prompt"),immutable(choices),f.text("correctChoice"),immutable(hints),f.text("explanation"),f.text("success"),f.text("retry"),if("threshold" in f.value) f.number("threshold") else null,probe)
        }
        val doc=document("lessons.json","lessons",2)
        val lessons=doc.array("lessons").mapIndexed { i,n ->
            val f=fields(n,"lessons[$i]","id","title","question","available","steps")
            val steps=f.array("steps").map { node ->
                val st=fields(node,"${f.path}.steps","id","title","datasetId","text","adjustable","basis","amount","height","optional","exerciseId","clueId","query","k","xScale")
                val knn = if ("k" in st.value || "xScale" in st.value) KnnSettings(st.integer("k"), st.number("xScale")) else KnnSettings()
                val query = st.value["query"]?.let {
                    val q = st.array("query")
                    if (q.size != 2) st.bad("Expected two query coordinates")
                    Vec2(number(q[0],st.path), number(q[1],st.path))
                }
                Step(st.text("id"),st.text("title"),st.text("datasetId"),st.text("text"),st.bool("adjustable"),Parameters(basis(st.text("basis")),st.number("amount"),st.number("height"),knn),st.bool("optional"),st.optionalText("exerciseId"),st.optionalText("clueId"),query)
            }
            Lesson(enumValue(f.text("id"),f.path),f.text("title"),f.text("question"),f.bool("available"),immutable(steps))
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
