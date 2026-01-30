package com.example.driftura.pose

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import com.google.mediapipe.tasks.vision.poselandmarker.PoseLandmarkerResult

class PoseOverlayView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var result: PoseLandmarkerResult? = null

    private val pointPaint = Paint().apply {
        color = Color.GREEN
        style = Paint.Style.FILL
        strokeWidth = 10f
    }

    fun setResult(result: PoseLandmarkerResult) {
        this.result = result
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val landmarks = result?.landmarks()?.firstOrNull() ?: return

        for (lm in landmarks) {
            canvas.drawCircle(
                lm.x() * width,
                lm.y() * height,
                8f,
                pointPaint
            )
        }
    }
}
