package com.example.myapplication

import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class PremiumAdapter(private val features: List<PremiumFeature>) :
    RecyclerView.Adapter<PremiumAdapter.FeatureViewHolder>() {

    class FeatureViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivIcon: ImageView = view.findViewById(R.id.ivFeatureIcon)
        val tvTitle: TextView = view.findViewById(R.id.tvFeatureTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvFeatureDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeatureViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_premium_feature, parent, false)
        return FeatureViewHolder(view)
    }

    override fun onBindViewHolder(holder: FeatureViewHolder, position: Int) {
        val feature = features[position]
        holder.tvTitle.text = feature.title
        holder.tvDescription.text = feature.description
        holder.ivIcon.setImageResource(feature.iconResId)

        holder.itemView.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150).start()
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    view.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
                }
            }
            false
        }

        holder.itemView.setOnClickListener { view ->
            Snackbar.make(view, "Selected: ${feature.title}", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount() = features.size
}