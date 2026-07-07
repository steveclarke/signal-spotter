package com.example.signalspotter.data

enum class TrackRecordingMode(val preferenceValue: String) {
  FULL_ROUTE("full_route"),
  SIGNAL_ONLY("signal_only");

  companion object {
    fun fromPreference(value: String?): TrackRecordingMode =
      entries.firstOrNull { it.preferenceValue == value } ?: FULL_ROUTE
  }
}

object TrackPointPolicy {
  fun shouldRecord(mode: TrackRecordingMode, inService: Boolean?): Boolean =
    mode == TrackRecordingMode.FULL_ROUTE || inService == true
}
