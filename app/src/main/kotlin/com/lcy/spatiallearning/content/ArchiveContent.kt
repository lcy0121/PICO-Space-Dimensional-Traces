package com.lcy.spatiallearning.content

data class ArchiveRow(val id: String,val label: String,val optionId: String)
data class ArchiveFragment(val clueId: String,val lesson: LessonId,val title: String,val opening: String,val closing: String,
    val text: String,val task: String,val rows: List<ArchiveRow>,val choices: List<Choice>,val hints: List<String>)
data class ArchiveContent(val introduction: String,val endingTitle: String,val ending: String,val fragments: Map<String,ArchiveFragment>)

internal fun loadArchive(read: (String)->String): ArchiveContent {
    val name="archive.json"
    val text=try { read(name) } catch(e: Exception) { throw ContentException(name,"Cannot read asset: ${e.message}") }
    val root=fields(parse(text,name),name,"schemaVersion","introduction","endingTitle","ending","fragments")
    if(root.integer("schemaVersion")!=1) root.bad("Unsupported archive schema")
    val fragments=root.array("fragments").mapIndexed { i,node ->
        val f=fields(node,"archive.fragments[$i]","clueId","lesson","title","opening","closing","text","task","rows","choices","hints")
        val rows=f.array("rows").map { fields(it,f.path+".rows","id","label","optionId").let { row -> ArchiveRow(row.text("id"),row.text("label"),row.text("optionId")) } }
        val choices=f.array("choices").map { fields(it,f.path+".choices","id","text").let { option -> Choice(option.text("id"),option.text("text")) } }
        val hints=f.array("hints").map { (it as? kotlinx.serialization.json.JsonPrimitive)?.takeIf { p->p.isString }?.content ?: f.bad("Hint must be text") }
        ArchiveFragment(f.text("clueId"),enumValue(f.text("lesson"),f.path),f.text("title"),f.text("opening"),f.text("closing"),f.text("text"),f.text("task"),immutable(rows),immutable(choices),immutable(hints))
    }
    if(fragments.map { it.clueId }.distinct().size!=fragments.size) root.bad("Duplicate fragment ID")
    return ArchiveContent(root.text("introduction"),root.text("endingTitle"),root.text("ending"),immutable(fragments.associateBy { it.clueId }))
}

internal fun validateArchive(c: ContentCatalog) {
    val a=c.archive
    fun check(ok: Boolean,why: String) { if(!ok) throw ContentException("archive",why) }
    val id=Regex("[A-Za-z][A-Za-z0-9_.-]{0,79}")
    check(listOf(a.introduction,a.endingTitle,a.ending).all { it.isNotBlank() },"Missing narrative text")
    check(a.fragments.keys==c.clues.keys && a.fragments.size==2,"Archive must cover exactly the two existing clues")
    check(a.fragments.values.map { it.lesson }.toSet()==setOf(LessonId.PROJECTION,LessonId.MAPPING),"Each main topic needs a fragment")
    for(f in a.fragments.values) {
        check(listOf(f.title,f.opening,f.closing,f.text,f.task).all { it.isNotBlank() },"Empty fragment text")
        val owners=c.lessons.values.flatMap { l->l.steps.filter { it.clueId==f.clueId }.map { l to it } }
        check(owners.size==1 && owners.single().first.id==f.lesson && owners.single().second.optional,"Fragment requires one optional owning step in its topic")
        check(f.rows.size in 2..4 && f.rows.map { it.id }.distinct().size==f.rows.size && f.rows.all { id.matches(it.id) && it.label.isNotBlank() },"Invalid matching rows")
        check(f.choices.size==f.rows.size && f.choices.map { it.id }.distinct().size==f.choices.size && f.choices.all { id.matches(it.id) && it.text.isNotBlank() },"Invalid matching choices")
        check(f.rows.map { it.optionId }.toSet()==f.choices.map { it.id }.toSet(),"Every relation must reference a distinct known choice")
        check(f.hints.size in 1..2 && f.hints.all { it.isNotBlank() },"Invalid fragment hints")
    }
}
