package com.example.signalspotter.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TrackPointPolicyTest {
    @Test
    fun fullRouteRecordsRegardlessOfCellService() {
        assertTrue(TrackPointPolicy.shouldRecord(TrackRecordingMode.FULL_ROUTE, inService = true))
        assertTrue(TrackPointPolicy.shouldRecord(TrackRecordingMode.FULL_ROUTE, inService = false))
        assertTrue(TrackPointPolicy.shouldRecord(TrackRecordingMode.FULL_ROUTE, inService = null))
    }

    @Test
    fun signalOnlyRecordsOnlyWhenCellServiceIsKnownAvailable() {
        assertTrue(TrackPointPolicy.shouldRecord(TrackRecordingMode.SIGNAL_ONLY, inService = true))
        assertFalse(TrackPointPolicy.shouldRecord(TrackRecordingMode.SIGNAL_ONLY, inService = false))
        assertFalse(TrackPointPolicy.shouldRecord(TrackRecordingMode.SIGNAL_ONLY, inService = null))
    }
}
