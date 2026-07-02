package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ItemNatureBinding

class NatureAdapter : ListAdapter<NatureItem, NatureAdapter.NatureViewHolder>(NatureDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NatureViewHolder {
        val binding = ItemNatureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NatureViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NatureViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class NatureViewHolder(private val binding: ItemNatureBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: NatureItem) {
            binding.natureTitle.text = item.title
            binding.natureDescription.text = item.description

            Glide.with(binding.root.context)
                .load(item.imageUrl)
                .into(binding.natureImage)
        }
    }
}

class NatureDiffCallback : DiffUtil.ItemCallback<NatureItem>() {
    override fun areItemsTheSame(oldItem: NatureItem, newItem: NatureItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: NatureItem, newItem: NatureItem): Boolean {
        return oldItem == newItem
    }
}
