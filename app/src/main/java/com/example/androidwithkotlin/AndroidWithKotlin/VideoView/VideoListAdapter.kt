package com.example.androidwithkotlin.AndroidWithKotlin.VideoView

import android.R
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.databinding.ItemVideoLinkBinding

class VideoListAdapter(
    private val urls: List<String>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<VideoListAdapter.ViewHolder>() {

    private var currentPlayingPosition = 0
    private var isPlaying = false

    fun updatePlayingState(position: Int, playing: Boolean) {
        val oldPosition = currentPlayingPosition
        currentPlayingPosition = position
        isPlaying = playing
        notifyItemChanged(oldPosition)
        notifyItemChanged(currentPlayingPosition)
    }

    class ViewHolder(val binding: ItemVideoLinkBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemVideoLinkBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url = urls[position]
        holder.binding.tvVideoTitle.text = "Video ${position + 1}: $url"

        if (position == currentPlayingPosition && isPlaying) {
            holder.binding.ivPlayPauseIcon.setImageResource(R.drawable.ic_media_pause)
        } else {
            holder.binding.ivPlayPauseIcon.setImageResource(R.drawable.ic_media_play)
        }

        holder.itemView.setOnClickListener {
            onItemClick(position)
        }
    }

    override fun getItemCount() = urls.size
}
