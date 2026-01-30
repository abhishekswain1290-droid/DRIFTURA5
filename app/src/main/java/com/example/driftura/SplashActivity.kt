package com.example.driftura

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({

            if (UserPrefs.isUserCreated(this)) {
                // User already created → go Home
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                // First time → Create Account
                startActivity(Intent(this, CreateAccountActivity::class.java))
            }

            finish()
        }, 2000) // 2 seconds splash
    }
}
