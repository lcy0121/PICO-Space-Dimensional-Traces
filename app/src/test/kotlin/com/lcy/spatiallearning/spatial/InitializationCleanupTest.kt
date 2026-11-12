package com.lcy.spatiallearning.spatial
import org.junit.Assert.*
import org.junit.Test
class InitializationCleanupTest {
 @Test fun disposingBeforePopulationReleasesAllPendingAllocations() { val owner=InitializationCleanup();val freed=mutableListOf<Int>();owner.register { freed.add(1) };owner.register { freed.add(2) };owner.close();assertEquals(listOf(2,1),freed) }
 @Test fun repeatedDisposalDoesNotReleaseTwice() { val owner=InitializationCleanup();var calls=0;owner.register { calls++ };owner.close();owner.close();assertEquals(1,calls) }
 @Test fun lateRegistrationCannotLeakAfterOwnerDisposal() { val owner=InitializationCleanup();owner.close();var released=false;owner.register { released=true };assertTrue(released) }
 @Test fun oneReleaseFailureCannotSkipOtherAllocations() { val owner=InitializationCleanup();var released=false;owner.register { released=true };owner.register { error("release failed") };try { owner.close();fail("Failure lost") } catch(_:IllegalStateException) {};assertTrue(released);owner.close() }
}
