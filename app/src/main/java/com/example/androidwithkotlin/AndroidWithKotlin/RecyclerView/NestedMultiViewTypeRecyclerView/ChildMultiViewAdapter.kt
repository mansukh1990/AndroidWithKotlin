package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedMultiViewTypeRecyclerView

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.databinding.BestSellerLayoutBinding
import com.example.androidwithkotlin.databinding.ClothingLayoutBinding

class ChildMultiViewAdapter(
    private val viewType: Int,
    private val data: List<ChildNestedMultiViewTypeRecyclerViewData>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    class BestSellerViewHolder(private val binding: BestSellerLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindBestSellerView(childNestedMultiViewTypeRecyclerViewData: ChildNestedMultiViewTypeRecyclerViewData) {
            binding.bestSellerImage.setImageResource(childNestedMultiViewTypeRecyclerViewData.image)
            binding.bestSellerText.text = childNestedMultiViewTypeRecyclerViewData.offer
        }
    }

    class ClothingViewHolder(private val binding: ClothingLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindClothingView(childNestedMultiViewTypeRecyclerViewData: ChildNestedMultiViewTypeRecyclerViewData) {
            binding.clothingImage.setImageResource(childNestedMultiViewTypeRecyclerViewData.image)
            binding.clothingOfferTv.text = childNestedMultiViewTypeRecyclerViewData.offer
        }
    }

    override fun getItemViewType(position: Int): Int {
        return viewType
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        when (viewType) {
            Constant.BEST_SELLER -> {
                val binding = BestSellerLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                return BestSellerViewHolder(binding)
            }

            else -> {
                val binding = ClothingLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                return ClothingViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is BestSellerViewHolder -> {
                holder.bindBestSellerView(data[position])
            }

            is ClothingViewHolder -> {
                holder.bindClothingView(data[position])
            }
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }
}