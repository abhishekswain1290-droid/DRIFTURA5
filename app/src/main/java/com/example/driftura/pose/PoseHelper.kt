package com.example.driftura.pose

import kotlin.math.abs

class PoseHelper {

    private var lastScore = 0f
    private var stillCounter = 0

    fun evaluateMovement(currentScore: Float): MovementState {

        val delta = abs(currentScore - lastScore)
        lastScore = currentScore

        return when {
            delta > 8f -> {
                stillCounter = 0
                MovementState.SAFE
            }

            delta in 3f..8f -> {
                stillCounter = 0
                MovementState.WARNING
            }

            else -> {
                stillCounter++
                if (stillCounter >= 3) {
                    MovementState.ALERT
                } else {
                    MovementState.WARNING
                }
            }
        }
    }
}
