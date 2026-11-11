package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import java.io.File
import org.junit.Assert.*
import org.junit.Test

class PcaComparisonTest {
    private val points=catalog().datasets.getValue("PROJ_BOX_B").points3()
    @Test fun referenceUsesTheComputedOptimumWhileManualMathStaysUntouched() {
        val manual=ProjectionPresenter.present(points,basis("XZ"))
        val preview=ProjectionPresenter.present(points,basis("XZ"),previewPca=true)
        assertTrue(preview.isPcaPreview)
        assertEquals(10.0,preview.manual.retainedVariance,1e-10)
        assertEquals(13.0,preview.displayed.retainedVariance,1e-10);assertEquals(1.0,preview.displayed.reconstructionMse,1e-10)
        assertEquals(manual.manual,preview.manual);assertEquals(manual.scale,preview.scale,0.0)
        assertEquals(manual.points.map { it.worldOriginal },preview.points.map { it.worldOriginal })
        assertNotEquals(manual.points.map { it.worldReconstructed },preview.points.map { it.worldReconstructed })
        assertEquals(manual,ProjectionPresenter.present(points,basis("XZ"),previewPca=false))
    }
    @Test fun transferReferenceComesFromItsOwnDataRatherThanAlwaysUsingXy() {
        val data=catalog().datasets.getValue("PROJ_TRANSFER_XZ").points3()
        val f=ProjectionPresenter.present(data,basis("XY"),previewPca=true)
        assertEquals(.5,f.manual.reconstructionMse,1e-10);assertEquals(0.0,f.displayed.reconstructionMse,1e-10)
        assertEquals(0.0,subspaceDistance(basis("XZ"),f.displayed.basis),1e-10)
    }
    @Test fun degeneracyFlagsDistinguishNonuniqueAxesFromNonuniquePlaneAndZero() {
        val tied=ProjectionPresenter.present(listOf(Vec3.X,Vec3.X*-1.0,Vec3.Y,Vec3.Y*-1.0),basis("XY"),previewPca=true)
        assertTrue(tied.pca.nonUniqueAxes);assertFalse(tied.pca.nonUniquePrincipalPlane)
        val rankOne=ProjectionPresenter.present(listOf(Vec3.X,Vec3.X*-1.0),basis("XY"),previewPca=true)
        assertTrue(rankOne.pca.nonUniquePrincipalPlane);assertTrue(rankOne.isPcaPreview)
        val zero=ProjectionPresenter.present(List(4) { Vec3.ZERO },basis("XY"),previewPca=true)
        assertTrue(zero.pca.zeroVariance);assertFalse(zero.isPcaPreview);assertNull(zero.pcaProjection)
    }
    @Test fun p04IndependentFixturesKeepTheirObjectivesAfterWorldAndRecordAdaptation() {
        val root=generateSequence(File(System.getProperty("content.dir"))) { it.parentFile }.first { File(it,"settings.gradle.kts").isFile }
        val lines=File(root,"core/src/test/resources/pca-reference.tsv").readLines().filter { it.isNotBlank() && !it.startsWith('#') }
        assertEquals(36,lines.size)
        for(line in lines) {
            val f=line.split('|');val data=f[1].split(';').map { p->p.split(',').map(String::toDouble).let { Vec3(it[0],it[1],it[2]) } }
            val spectrum=f[3].split(',').map(String::toDouble)
            val frame=ProjectionPresenter.present(data,basis("XZ"),previewPca=true)
            val epsilon=spectrum[0]*1e-8
            assertEquals(f[0],spectrum[0]+spectrum[1],frame.displayed.retainedVariance,epsilon)
            assertEquals(f[0],spectrum[2],frame.displayed.reconstructionMse,epsilon)
            assertEquals(frame.manual.totalVariance,frame.displayed.totalVariance,epsilon)
        }
    }
}
