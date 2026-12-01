package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedMultiViewTypeRecyclerView

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.databinding.BannerItemBinding
import com.example.androidwithkotlin.databinding.ItemEachProductBinding

class NestedMultiViewTypeRecyclerViewAdapter(
    private val data: List<NestedMultiViewTypeRecyclerViewData>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    class BannerItemViewHolder(private val binding: BannerItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindBannerView(bannerData: BannerData) {
            binding.bannerIv.setImageResource(bannerData.image)
        }
    }

    class ChildMultiViewViewHolder(private val binding: ItemEachProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.childRecyclerView.setHasFixedSize(true)
            binding.childRecyclerView.layoutManager = LinearLayoutManager(
                binding.root.context,
                RecyclerView.HORIZONTAL, false
            )
        }

        fun bindClothingRecyclerView(childNestedMultiViewTypeRecyclerViewData: List<ChildNestedMultiViewTypeRecyclerViewData>) {
            val adapter = ChildMultiViewAdapter(
                viewType = Constant.CLOTHING,
                childNestedMultiViewTypeRecyclerViewData
            )
            binding.childRecyclerView.adapter = adapter
        }

        fun bindBestSellerRecyclerView(childNestedMultiViewTypeRecyclerViewData: List<ChildNestedMultiViewTypeRecyclerViewData>) {

            val snapHelper = PagerSnapHelper()
            snapHelper.attachToRecyclerView(binding.childRecyclerView)
            val adapter = ChildMultiViewAdapter(
                viewType = Constant.BEST_SELLER,
                childNestedMultiViewTypeRecyclerViewData
            )
            binding.childRecyclerView.adapter = adapter
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (data[position].viewType) {
            Constant.BANNER -> R.layout.banner_item
            else -> R.layout.item_each_product
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        when (viewType) {
            R.layout.banner_item -> {
                val binding =
                    BannerItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return BannerItemViewHolder(binding)
            }

            else -> {
                val binding = ItemEachProductBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                return ChildMultiViewViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is BannerItemViewHolder -> {
                data[position].banner?.let { holder.bindBannerView(it) }
            }

            else -> {
                when (data[position].viewType) {
                    Constant.BEST_SELLER -> {
                        data[position].childNestedMultiViewTypeRecyclerViewData?.let {
                            (holder as ChildMultiViewViewHolder).bindBestSellerRecyclerView(
                                it
                            )
                        }
                    }

                    else -> {
                        data[position].childNestedMultiViewTypeRecyclerViewData?.let {
                            (holder as ChildMultiViewViewHolder).bindClothingRecyclerView(
                                it
                            )
                        }
                    }
                }
            }
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }
}