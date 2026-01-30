package com.example.driftura.pose

class DemoFallTimer(
    private val triggerAfterMs: Long = 8_000L // 8 seconds
) {
    private var startTime: Long = 0L
    private var started = false

    fun start() {
        if (!started) {
            startTime = System.currentTimeMillis()
            started = true
        }
    }

    fun reset() {
        started = false
        startTime = 0L
    }

    fun shouldTriggerRed(): Boolean {
        return started && (System.currentTimeMillis() - startTime >= triggerAfterMs)
    }
}
