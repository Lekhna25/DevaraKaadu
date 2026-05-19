package com.lekhna.devarakaadu

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SpeciesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_species)

        val backButton = findViewById<Button>(R.id.backButton)

        backButton.setOnClickListener {
            finish()
        }
    }
}