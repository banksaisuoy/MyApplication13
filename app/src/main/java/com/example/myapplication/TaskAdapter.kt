package com.example.myapplication

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.databinding.ItemTaskBinding

class TaskAdapter : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class TaskViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task) {
            binding.taskTitle.text = task.title
            binding.taskDescription.text = task.description
            binding.taskStatus.text = task.status.name

            // Status pill color
            val statusColor = when (task.status) {
                TaskStatus.TODO -> Color.parseColor("#9E9E9E")
                TaskStatus.IN_PROGRESS -> Color.parseColor("#2196F3")
                TaskStatus.DONE -> Color.parseColor("#4CAF50")
            }

            // We must call .mutate() before changing the color to avoid sharing the state across all instances
            val bg = binding.taskStatus.background?.mutate() as? GradientDrawable
            if (bg != null) {
                bg.setColor(statusColor)
            } else {
                val newBg = GradientDrawable()
                newBg.cornerRadius = 32f
                newBg.setColor(statusColor)
                binding.taskStatus.background = newBg
            }
            binding.taskStatus.setTextColor(Color.WHITE)

            // Image handling
            if (!task.imageUrl.isNullOrEmpty()) {
                binding.taskImage.visibility = View.VISIBLE
                Glide.with(binding.root.context)
                    .load(task.imageUrl)
                    .centerCrop()
                    .into(binding.taskImage)
            } else {
                binding.taskImage.visibility = View.GONE
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}
