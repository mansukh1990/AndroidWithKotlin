package com.example.androidwithkotlin.baseModel.ui.base

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView

class GenericRecyclerViewAdapter<T, VB : ViewDataBinding>(
    @LayoutRes val layoutResId: Int,
    private val bindingInflater: (VB, T) -> Unit
) : RecyclerView.Adapter<GenericRecyclerViewAdapter<T, VB>.GenericViewHolder>() {

    inner class GenericViewHolder(val binding: VB) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: T) {
            bindingInflater.invoke(binding, item)

        }

    }

    val listItems = mutableListOf<T>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): GenericRecyclerViewAdapter<T, VB>.GenericViewHolder {
        return GenericViewHolder(
            DataBindingUtil.inflate(
                LayoutInflater.from(parent.context),
                layoutResId,
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: GenericRecyclerViewAdapter<T, VB>.GenericViewHolder,
        position: Int
    ) {
        holder.bind(listItems[position])
    }

    override fun getItemCount(): Int {
        return listItems.size
    }

    fun addItems(items: MutableList<T>) {
        listItems.addAll(items)
        notifyDataSetChanged()

    }

}