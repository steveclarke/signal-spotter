package com.example.signalspotter.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** One-shot state for notifying the user on the next signal-regain event. */
class SignalAlertState {
  private val _armed = MutableStateFlow(false)
  val armed: StateFlow<Boolean> = _armed.asStateFlow()

  @Synchronized fun arm() {
    _armed.value = true
  }

  @Synchronized fun cancel() {
    _armed.value = false
  }

  @Synchronized fun consumeIfArmed(): Boolean {
    if (!_armed.value) return false
    _armed.value = false
    return true
  }
}
