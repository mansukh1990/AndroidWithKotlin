package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.MutliViewTypeRecyclerView

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.databinding.ItemWithPosterBinding
import com.example.androidwithkotlin.databinding.ItemWithoutPosterBinding

const val ITEM_WITH_POSTER = 0
const val ITEM_WITHOUT_POSTER = 1

class MultiViewTypeRecyclerViewAdapter(
    private val data: List<MultiViewTypeRecyclerViewData>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    class ItemWithPosterViewHolder(private val binding: ItemWithPosterBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindPosterView(data: MultiViewTypeRecyclerViewData) {
            binding.movieTitleTv.text = data.title
            data.poster?.let { binding.posterIv.setImageResource(it) }
            binding.movieDescTv.text = data.description

        }
    }

    class ItemWithoutPosterViewHolder(private val binding: ItemWithoutPosterBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindWithoutPosterView(data: MultiViewTypeRecyclerViewData) {
            data.logo?.let { binding.logoIv.setImageResource(it) }
            binding.movieTitleTv.text = data.title

        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        if (viewType == ITEM_WITH_POSTER) {
            val binding =
                ItemWithPosterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return ItemWithPosterViewHolder(binding)

        } else {
            val binding =
                ItemWithoutPosterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return ItemWithoutPosterViewHolder(binding)
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        if (getItemViewType(position) == ITEM_WITH_POSTER) {
            (holder as ItemWithPosterViewHolder).bindPosterView(data[position])
        } else {
            (holder as ItemWithoutPosterViewHolder).bindWithoutPosterView(data[position])
        }
    }

    override fun getItemCount() = data.size

    override fun getItemViewType(position: Int): Int {
        return if (data[position].poster != null) {
            ITEM_WITH_POSTER
        } else {
            ITEM_WITHOUT_POSTER
        }
    }

}