package com.example.androidwithkotlin.baseModel.ui.adapter

import android.content.Context
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.baseModel.model.AlphabetModel
import com.example.androidwithkotlin.baseModel.ui.base.BaseRecyclerviewAdapter
import com.example.androidwithkotlin.databinding.ItemAlphabetViewBinding

class AlphabetAdapter(
    val context: Context,
    val items: ArrayList<AlphabetModel>
) : BaseRecyclerviewAdapter<AlphabetModel, ItemAlphabetViewBinding>(items) {
    override fun getLayout(): Int {
        return R.layout.item_alphabet_view
    }

    override fun onBindViewHolder(
        holder: BaseViewHolder<ItemAlphabetViewBinding>,
        position: Int
    ) {
        holder.binding.alphabetModel = items[position]
        holder.binding.alphabet.setOnClickListener {
            itemClickListener?.invoke(it, items[position], position)
        }
    }
}