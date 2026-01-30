package com.example.driftura

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.Locale

class CreateAccountActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_account)

        // 🔗 View references
        val etName = findViewById<EditText>(R.id.etName)
        val etDob = findViewById<EditText>(R.id.etDob)
        val btnCreate = findViewById<Button>(R.id.btnCreateAccount)

        // 📅 Date of Birth picker
        etDob.setOnClickListener {

            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    val formattedDate = String.format(
                        Locale.getDefault(),
                        "%02d/%02d/%04d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )

                    etDob.setText(formattedDate)
                },
                year,
                month,
                day
            )

            // ❌ Prevent future dates
            datePicker.datePicker.maxDate = System.currentTimeMillis()

            datePicker.show()
        }

        // ✅ Create Account button
        btnCreate.setOnClickListener {

            val name = etName.text.toString().trim()
            val dob = etDob.text.toString().trim()

            if (name.isEmpty() || dob.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 💾 Save user locally
            UserPrefs.saveUser(this, name, dob)

            // ➡️ Go to MainActivity
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
