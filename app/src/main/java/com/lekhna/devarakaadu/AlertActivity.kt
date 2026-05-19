package com.lekhna.devarakaadu

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AlertActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alert)

        val backButton = findViewById<Button>(R.id.backButton)
        val submitButton = findViewById<Button>(R.id.submitButton)

        backButton.setOnClickListener {
            finish()
        }

        submitButton.setOnClickListener {
            Toast.makeText(
                this,
                "Alert Submitted Successfully!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}