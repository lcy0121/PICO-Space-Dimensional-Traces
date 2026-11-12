package com.lcy.spatiallearning.core.lesson
import com.lcy.spatiallearning.core.math.*
fun assessMappingSeparation(points: List<Vec2>,expected: List<Boolean>,amount: Double,height: Double): AssessmentResult = try {
    if(points.isEmpty() || points.size!=expected.size) throw MathInputException(MathError.PARAMETER_OUT_OF_RANGE,"Samples and labels must be nonempty and matched")
    val wrong=points.indices.count { classify(points[it],amount,height)!=expected[it] }
    if(wrong==0) AssessmentResult.Correct else AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH,wrong.toDouble()/points.size)
} catch(e: MathInputException) { AssessmentResult.InvalidInput(e.code,e.message.orEmpty()) }
