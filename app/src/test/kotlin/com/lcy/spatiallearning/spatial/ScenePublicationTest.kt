package com.lcy.spatiallearning.spatial

import org.junit.Assert.*
import org.junit.Test

class ScenePublicationTest {
    @Test fun updatesDuringPopulationArePublishedOnlyAfterTheWholePoolIsReady() {
        val p=ScenePublication<String>()
        p.seed("hub")
        assertNull(p.offer("topic after first native batch"))
        assertNull(p.offer("latest parameters after second native batch"))
        assertEquals("latest parameters after second native batch",p.ready())
        assertEquals("later observation",p.offer("later observation"))
    }
    @Test fun initialClosureCannotOverwriteAnEarlierNewerUpdate() {
        val p=ScenePublication<String>();p.offer("new state");p.seed("stale initial capture")
        assertEquals("new state",p.ready())
    }
    @Test fun disposalDuringSuspensionRejectsAllLaterPublication() {
        val p=ScenePublication<String>();p.seed("before yield");p.dispose()
        assertTrue(p.disposed);assertNull(p.ready());assertNull(p.offer("resumed after disposal"))
    }
}
