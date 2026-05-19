package com.lekhna.devarakaadu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val groveButton = findViewById<Button>(R.id.groveButton)
        val speciesButton = findViewById<Button>(R.id.speciesButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val alertButton = findViewById<Button>(R.id.alertButton)

        groveButton.setOnClickListener {
            startActivity(Intent(this, GroveActivity::class.java))
        }

        speciesButton.setOnClickListener {
            startActivity(Intent(this, SpeciesActivity::class.java))
        }

        mythButton.setOnClickListener {
            startActivity(Intent(this, MythActivity::class.java))
        }

        alertButton.setOnClickListener {
            startActivity(Intent(this, AlertActivity::class.java))
        }
    }
}