package com.example.signalspotter.export

import com.example.signalspotter.data.LoggedSpot
import com.example.signalspotter.data.TrackPoint
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GpxExporterTest {
  @Test
  fun canExportWaypointsWithoutTrack() {
    val spots =
      listOf(
        LoggedSpot(
          timestampMillis = 1_000L,
          latitude = 47.5615,
          longitude = -52.7126,
          accuracyMeters = 5f,
          carrier = "Test Carrier",
        )
      )
    val track =
      listOf(
        TrackPoint(latitude = 47.5615, longitude = -52.7126, timestampMillis = 1_000L),
        TrackPoint(latitude = 47.5620, longitude = -52.7130, timestampMillis = 2_000L),
      )

    val full = GpxExporter.build(spots, track)
    val pointsOnly = GpxExporter.build(spots, track, includeTrack = false)

    assertTrue(full.contains("<wpt "))
    assertTrue(full.contains("<trk>"))
    assertTrue(full.contains("<trkseg>"))
    assertTrue(full.contains("<trkpt "))

    assertTrue(pointsOnly.contains("<wpt "))
    assertFalse(pointsOnly.contains("<trk>"))
    assertFalse(pointsOnly.contains("<trkseg>"))
    assertFalse(pointsOnly.contains("<trkpt "))
  }
}
