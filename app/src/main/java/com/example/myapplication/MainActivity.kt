package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupRecyclerView()
        setupButtons()
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.rvPremiumFeatures)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val mockFeatures = listOf(
            PremiumFeature(
                "Unlimited Cloud Storage",
                "Store all your photos and videos securely.",
                android.R.drawable.ic_menu_camera
            ),
            PremiumFeature(
                "Ad-Free Experience",
                "Enjoy the app without any interruptions.",
                android.R.drawable.ic_menu_info_details
            ),
            PremiumFeature(
                "Advanced Analytics",
                "Get deep insights with premium metrics.",
                android.R.drawable.ic_menu_sort_by_size
            ),
            PremiumFeature(
                "Priority Support",
                "24/7 dedicated customer service.",
                android.R.drawable.ic_menu_call
            )
        )

        val adapter = PremiumAdapter(mockFeatures)
        recyclerView.adapter = adapter

        val controller = AnimationUtils.loadLayoutAnimation(this, R.anim.layout_animation_fall_down)
        recyclerView.layoutAnimation = controller
        recyclerView.scheduleLayoutAnimation()
    }

    private fun setupButtons() {
        val btnUpgrade: Button = findViewById(R.id.btnUpgrade)
        btnUpgrade.setOnClickListener { view ->
            Snackbar.make(view, "Upgrade Initiated. Connecting to billing...", Snackbar.LENGTH_LONG)
                .setAction("Cancel") {
                    Toast.makeText(this, "Upgrade cancelled.", Toast.LENGTH_SHORT).show()
                }.show()
        }
    }
}