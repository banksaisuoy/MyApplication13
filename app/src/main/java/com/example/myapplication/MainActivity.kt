package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val helloTextView: TextView = findViewById(R.id.helloTextView)
        val loadDataButton: Button = findViewById(R.id.loadDataButton)

        viewModel.uiState.observe(this) { state ->
            helloTextView.text = state

            // Apply a simple fade-in micro-animation when text changes
            helloTextView.alpha = 0f
            helloTextView.animate().alpha(1f).setDuration(300).start()
        }

        loadDataButton.setOnClickListener {
            viewModel.loadMockData()

            // Add a small scale animation to the button to show click feedback
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            }.start()
        }
    }
}
