package com.example.androidwithkotlin.baseModel.ui.adapter

import android.content.Context
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.baseModel.model.NumberModel
import com.example.androidwithkotlin.baseModel.ui.base.BaseRecyclerviewAdapter
import com.example.androidwithkotlin.databinding.ItemNumberViewBinding

class NumberAdapter(
    val context: Context,
    val items: ArrayList<NumberModel>
) : BaseRecyclerviewAdapter<NumberModel, ItemNumberViewBinding>(items) {
    override fun getLayout(): Int {
        return R.layout.item_number_view
    }

    override fun onBindViewHolder(
        holder: BaseViewHolder<ItemNumberViewBinding>,
        position: Int
    ) {
        holder.binding.numberModel = items[position]
        holder.binding.tvNumber.setOnClickListener {
            itemClickListener?.invoke(it, items[position], position)
        }

    }
}