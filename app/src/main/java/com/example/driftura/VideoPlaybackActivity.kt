package com.example.driftura

import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.*
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.driftura.pose.*
import com.google.mediapipe.tasks.vision.poselandmarker.PoseLandmarkerResult

class VideoPlaybackActivity : AppCompatActivity() {

    private lateinit var videoView: VideoView
    private lateinit var tvStatus: TextView
    private lateinit var tvMotionInfo: TextView
    private lateinit var overlay: PoseOverlayView

    private lateinit var poseAnalyzer: PoseAnalyzer
    private val poseHelper = PoseHelper()

    private val handler = Handler(Looper.getMainLooper())
    private val retriever = MediaMetadataRetriever()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_playback)

        videoView = findViewById(R.id.videoView)
        tvStatus = findViewById(R.id.tvStatus)
        tvMotionInfo = findViewById(R.id.tvMotionInfo)
        overlay = findViewById(R.id.poseOverlay)

        poseAnalyzer = PoseAnalyzer(this)

        val videoUri = intent.getStringExtra("VIDEO_URI")?.let {
            Uri.parse(it)
        } ?: Uri.parse("android.resource://$packageName/${R.raw.demo_patient}")

        videoView.setVideoURI(videoUri)
        retriever.setDataSource(this, videoUri)

        videoView.setOnPreparedListener {
            it.isLooping = true
            videoView.start()
            startPoseAnalysis()
        }
    }

    private fun startPoseAnalysis() {
        handler.postDelayed(object : Runnable {
            override fun run() {

                val frameTimeUs = videoView.currentPosition * 1000L
                val frame: Bitmap? =
                    retriever.getFrameAtTime(frameTimeUs, MediaMetadataRetriever.OPTION_CLOSEST)

                frame?.let {
                    val result: PoseLandmarkerResult = poseAnalyzer.analyze(it)

                    overlay.setResult(result)

                    val landmarkCount =
                        result.landmarks().firstOrNull()?.size ?: 0

                    val state = poseHelper.evaluateMovement(landmarkCount.toFloat())
                    updateUI(state)
                }

                handler.postDelayed(this, 800)
            }
        }, 800)
    }

    private fun updateUI(state: MovementState) {
        when (state) {
            MovementState.SAFE -> {
                tvStatus.text = getString(R.string.status_safe)
                tvMotionInfo.text = getString(R.string.motion_safe)
            }
            MovementState.WARNING -> {
                tvStatus.text = getString(R.string.status_warning)
                tvMotionInfo.text = getString(R.string.motion_warning)
            }
            MovementState.ALERT -> {
                tvStatus.text = getString(R.string.status_alert)
                tvMotionInfo.text = getString(R.string.motion_alert)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        retriever.release()
        poseAnalyzer.close()
    }
}
