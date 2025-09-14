package com.example.lab_week_01

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameSubmit = findViewById<Button>(R.id.name_submit)

        nameSubmit.setOnClickListener {
            val nameInput = findViewById<TextInputEditText>(R.id.name_input)
                ?.text.toString().trim()
            val numberInput = findViewById<TextInputEditText>(R.id.number_input)
                ?.text.toString().trim()

            when {
                nameInput.isEmpty() -> {
                    Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_LONG)
                        .apply { setGravity(Gravity.CENTER, 0, 0); show() }
                }
                numberInput.length != 11 -> {
                    Toast.makeText(this, getString(R.string.number_invalid), Toast.LENGTH_LONG)
                        .apply { setGravity(Gravity.CENTER, 0, 0); show() }
                }
                else -> {
                    nameDisplay.text = "${getString(R.string.name_greet)} $nameInput\nID: $numberInput"
                }
            }
        }
    }
}