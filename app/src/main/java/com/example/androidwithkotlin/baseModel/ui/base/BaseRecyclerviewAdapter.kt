package com.example.androidwithkotlin.baseModel.ui.base

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView

abstract class BaseRecyclerviewAdapter<T, VB : ViewDataBinding>(private var items: ArrayList<T>) :
    RecyclerView.Adapter<BaseRecyclerviewAdapter.BaseViewHolder<VB>>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder<VB> {
        val binding = DataBindingUtil.inflate<VB>(
            LayoutInflater.from(parent.context), getLayout(), parent, false
        )
        return BaseViewHolder(binding)
    }

    class BaseViewHolder<VB : ViewDataBinding>(val binding: VB) :
        RecyclerView.ViewHolder(binding.root)


    fun addItems(items: List<T>) {
        this.items.addAll(items)
        notifyDataSetChanged()

    }

    var itemClickListener: ((view: View, item: T, position: Int) -> Unit)? = null

    abstract fun getLayout(): Int

    override fun getItemCount(): Int = items.size



}