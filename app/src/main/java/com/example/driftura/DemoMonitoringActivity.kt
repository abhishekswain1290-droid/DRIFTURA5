package com.example.driftura

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class DemoMonitoringActivity : AppCompatActivity() {

    private lateinit var btnUseDemo: MaterialCardView
    private lateinit var btnPickVideo: MaterialCardView

    companion object {
        private const val PICK_VIDEO_REQUEST = 101
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_demo_monitoring)

        // ✅ Correct view binding
        btnUseDemo = findViewById(R.id.btnUseDemoVideo)
        btnPickVideo = findViewById(R.id.btnPickVideo)

        // ▶ Use demo video
        btnUseDemo.setOnClickListener {
            val intent = Intent(this, VideoPlaybackActivity::class.java)
            intent.putExtra("USE_DEMO", true)
            startActivity(intent)
        }

        // 📁 Pick video from phone gallery
        btnPickVideo.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_PICK,
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            )
            startActivityForResult(intent, PICK_VIDEO_REQUEST)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_VIDEO_REQUEST && resultCode == RESULT_OK) {
            val videoUri: Uri = data?.data ?: return

            val intent = Intent(this, VideoPlaybackActivity::class.java)
            intent.putExtra("VIDEO_URI", videoUri.toString())
            startActivity(intent)
        }
    }
}
