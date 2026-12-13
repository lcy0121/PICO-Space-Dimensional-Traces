package com.lcy.spatiallearning.core.math

data class KnnSettings(val k: Int = 1, val xScale: Double = 1.0) {
    fun valid() = k in listOf(1, 3, 5) && xScale in 0.5..1.5
}

data class Beacon(val id: String, val position: Vec2, val classB: Boolean)
data class Neighbor(val beacon: Beacon, val distance: Double)
class KnnResult internal constructor(ranked: List<Neighbor>, val k: Int) {
    val ranking = frozen(ranked)
    val neighbors = frozen(ranked.take(k))
    val votesB = neighbors.count { it.beacon.classB }
    val votesA = k - votesB
    val prediction = if (votesB > votesA) "B" else "A"
    val radius = neighbors.last().distance

    override fun equals(other: Any?) = this === other ||
        (other is KnnResult && k == other.k && ranking == other.ranking)
    override fun hashCode() = 31 * ranking.hashCode() + k
}

/** Weighted Euclidean distance in the experiment coordinates. Stable IDs settle equal distances. */
fun classifyNeighbors(beacons: List<Beacon>, query: Vec2, settings: KnnSettings): KnnResult {
    if (!settings.valid() || settings.k > beacons.size || beacons.map { it.id }.distinct().size != beacons.size)
        fail(MathError.PARAMETER_OUT_OF_RANGE, "Invalid K, feature scale or duplicate beacon ID")
    fun checkPoint(point: Vec2) {
        if (!point.x.isFinite() || !point.y.isFinite()) fail(MathError.NON_FINITE_INPUT, "Invalid beacon coordinate")
    }
    checkPoint(query)
    val ranked = beacons.map { beacon ->
        checkPoint(beacon.position)
        val dx = finite(beacon.position.x - query.x)
        val weighted = finite(dx * settings.xScale)
        if (dx != 0.0 && weighted == 0.0) fail(MathError.NUMERICAL_RANGE, "Weighted difference underflows")
        Neighbor(beacon, finite(Math.hypot(weighted, finite(beacon.position.y - query.y))))
    }.sortedWith(compareBy<Neighbor> { it.distance }.thenBy { it.beacon.id })
    return KnnResult(ranked, settings.k)
}
