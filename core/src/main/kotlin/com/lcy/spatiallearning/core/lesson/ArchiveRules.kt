package com.lcy.spatiallearning.core.lesson

sealed interface ArchiveMatchResult {
    data object Matched: ArchiveMatchResult
    data class Incomplete(val rows: Set<String>): ArchiveMatchResult
    data class Mismatch(val rows: Set<String>): ArchiveMatchResult
    data object InvalidSelection: ArchiveMatchResult
}

/** Match explicit relations, independently of course answers, camera or rendered geometry. */
fun assessArchiveMatches(expected: Map<String,String>,selected: Map<String,String>): ArchiveMatchResult {
    if(expected.isEmpty() || expected.values.distinct().size!=expected.size ||
        selected.keys.any { it !in expected } || selected.values.any { it !in expected.values }) return ArchiveMatchResult.InvalidSelection
    fun snapshot(rows: Collection<String>): Set<String> = java.util.Collections.unmodifiableSet(LinkedHashSet(rows))
    val missing=expected.keys-selected.keys
    if(missing.isNotEmpty()) return ArchiveMatchResult.Incomplete(snapshot(missing))
    val wrong=expected.keys.filter { expected[it]!=selected[it] }
    return if(wrong.isEmpty()) ArchiveMatchResult.Matched else ArchiveMatchResult.Mismatch(snapshot(wrong))
}

fun archiveComplete(required: Set<String>,collected: Set<String>): Boolean = required.isNotEmpty() && collected.containsAll(required)
