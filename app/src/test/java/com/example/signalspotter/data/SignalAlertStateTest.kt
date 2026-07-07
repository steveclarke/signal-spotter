package com.example.signalspotter.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SignalAlertStateTest {
  @Test
  fun consumesArmedAlertOnce() {
    val state = SignalAlertState()

    assertFalse(state.armed.value)

    state.arm()

    assertTrue(state.armed.value)
    assertTrue(state.consumeIfArmed())
    assertFalse(state.armed.value)
    assertFalse(state.consumeIfArmed())
  }
}
