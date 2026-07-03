package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ItemNatureBinding

class NatureAdapter : RecyclerView.Adapter<NatureAdapter.NatureViewHolder>() {

    private var items: List<NatureItem> = emptyList()

    fun submitList(newItems: List<NatureItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NatureViewHolder {
        val binding = ItemNatureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NatureViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NatureViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class NatureViewHolder(private val binding: ItemNatureBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: NatureItem) {
            binding.titleTextView.text = item.title
            binding.descriptionTextView.text = item.description

            Glide.with(binding.imageView.context)
                .load(item.imageUrl)
                .centerCrop()
                .into(binding.imageView)
        }
    }
}