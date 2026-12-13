package com.lcy.spatiallearning.core.math

import org.junit.Assert.*
import org.junit.Test

class KnnTest {
    private val points = listOf(Beacon("A1", Vec2(.75,0.0),false), Beacon("A2",Vec2(1.1,.45),false),
        Beacon("A3",Vec2(1.2,-.4),false), Beacon("B1",Vec2(.1,1.0),true), Beacon("B2",Vec2(-.1,-1.1),true))
    private val origin = Vec2(0.0,0.0)
    @Test fun equalityIncludesKAndEvenTheUnselectedNeighbors() {
        fun rank(data: List<Beacon>, k: Int = 1) = classifyNeighbors(data, origin, KnnSettings(k))
        val first = rank(points)
        val reordered = rank(points.reversed())
        assertEquals(first, reordered)
        assertEquals(first.hashCode(), reordered.hashCode())
        assertNotEquals(first, rank(points, 3))
        assertNotEquals(first, rank(points.map { if (it.id == "A3") it.copy(classB = true) else it }))
    }
    @Test fun bothFlipsAndUnseenQuery() {
        fun run(k: Int, scale: Double, q: Vec2 = origin) = classifyNeighbors(points,q,KnnSettings(k,scale))
        assertEquals("A1", run(1,1.0).neighbors.single().beacon.id)
        assertEquals(listOf("A1","B1","B2"),run(3,1.0).neighbors.map { it.beacon.id })
        assertEquals("B",run(3,1.0).prediction)
        assertEquals(listOf("A1","A2","A3"),run(3,.5).neighbors.map { it.beacon.id })
        val transfer = run(3,1.0,Vec2(0.0,-.85))
        assertEquals(listOf("B2","A1","A3"),transfer.neighbors.map { it.beacon.id })
        assertEquals("A",transfer.prediction)
        assertEquals(2,run(5,1.5).votesB)
    }
    @Test fun constantFeatureAndTies() {
        val same = points.reversed().map { it.copy(position=origin) }
        val r = classifyNeighbors(same,origin,KnnSettings(3,.5))
        assertEquals(listOf("A1","A2","A3"),r.neighbors.map { it.beacon.id })
        assertEquals(0.0,r.radius,0.0)
    }
    @Test fun rejectsInvalidInputs() {
        for (settings in listOf(KnnSettings(2),KnnSettings(7),KnnSettings(1,Double.NaN),KnnSettings(3,.4)))
            assertThrows(MathInputException::class.java) { classifyNeighbors(points,origin,settings) }
        assertThrows(MathInputException::class.java) { classifyNeighbors(points.take(2),origin,KnnSettings(3)) }
        assertThrows(MathInputException::class.java) { classifyNeighbors(points,Vec2(Double.POSITIVE_INFINITY,0.0),KnnSettings()) }
    }
}
