package com.example.driftura

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 👤 User name TextView
        val tvUserName = findViewById<TextView>(R.id.tvUserName)

        // 📦 Get saved user name
        val userName = UserPrefs.getName(this)

        // 🧠 Show name on Home UI
        if (!userName.isNullOrEmpty()) {
            tvUserName.text = userName
        }

        // ▶️ Demo Monitoring Card
        val btnDemoMonitoring =
            findViewById<MaterialCardView>(R.id.btnDemoMonitoring)

        btnDemoMonitoring.setOnClickListener {
            startActivity(
                Intent(this, DemoMonitoringActivity::class.java)
            )
        }
    }
}
