package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedExpandableRecyclerView

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.databinding.ItemChildNestedExpandableBinding

class ChildNestedExpandableRecyclerViewAdapter(
    private val childNestedExpandableItemList: List<ChildNestedExpandableItem>
) : RecyclerView.Adapter<ChildNestedExpandableRecyclerViewAdapter.ChildNestedExpandableViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChildNestedExpandableViewHolder {
        val binding = ItemChildNestedExpandableBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ChildNestedExpandableViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: ChildNestedExpandableViewHolder,
        position: Int
    ) {
        holder.bind(childNestedExpandableItemList[position])
    }

    override fun getItemCount(): Int {
        return childNestedExpandableItemList.size
    }

    inner class ChildNestedExpandableViewHolder(private val binding: ItemChildNestedExpandableBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(childNestedExpandableItem: ChildNestedExpandableItem) {
            binding.childTitleTv.text = childNestedExpandableItem.title
            binding.childLogoIv.setImageResource(childNestedExpandableItem.image)
        }

    }
}