package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val greetButton = findViewById<Button>(R.id.greetButton)
        val greetingTextView = findViewById<TextView>(R.id.greetingTextView)

        greetButton.setOnClickListener {
            val name = nameEditText.text.toString()
            greetingTextView.text = GreetingService.generateGreeting(name)
        }
    }
}
