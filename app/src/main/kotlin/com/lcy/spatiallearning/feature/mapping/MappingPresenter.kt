package com.lcy.spatiallearning.feature.mapping

import com.lcy.spatiallearning.core.math.*

data class MappingSample(val index: Int,val original: Vec2,val lifted: Vec3,val world: Vec3,val record: Vec3,val expected: Boolean,val positive: Boolean)
data class MappingFrame(val amount: Double,val height: Double,val samples: List<MappingSample>,val boundary: Boundary2D,val circleVisible: Boolean,val focus: Int,val probe: MappingSample?,val truePositive: Int,val trueNegative: Int,val falsePositive: Int,val falseNegative: Int) {
    val correct get()=truePositive+trueNegative
}
/** Zero draws the centre cross. Hidden and clipped loci have no board geometry. */
internal val MappingFrame.drawnRadius: Double?
    get() = (boundary as? Boundary2D.Circle)?.radius?.takeIf { circleVisible }

object MappingPresenter {
    fun present(points: List<Vec2>,labels: List<Boolean>,amount: Double,height: Double,focus: Int=0,probe: Vec2?=null): MappingFrame {
        require(points.isNotEmpty() && labels.size==points.size)
        val lifted=lift(points,amount)
        fun sample(i: Int,p: Vec2,expected: Boolean): MappingSample {
            val v=if(i>=0) lifted[i] else lift(listOf(p),amount).single()
            return MappingSample(i,p,v,Vec3(v.x*.13,v.z*.13-.65,-v.y*.13),Vec3(p.x*.18,p.y*.18,0.0),expected,classify(p,amount,height))
        }
        val values=points.mapIndexed { i,p->sample(i,p,labels[i]) }
        val locus=boundary(amount,height)
        return MappingFrame(amount,height,com.lcy.spatiallearning.content.immutable(values),locus,
            locus is Boundary2D.Circle && locus.radius<=4.0,focus.coerceIn(points.indices),probe?.let { sample(-1,it,false) },
            values.count { it.expected && it.positive },values.count { !it.expected && !it.positive },
            values.count { !it.expected && it.positive },values.count { it.expected && !it.positive })
    }
}
