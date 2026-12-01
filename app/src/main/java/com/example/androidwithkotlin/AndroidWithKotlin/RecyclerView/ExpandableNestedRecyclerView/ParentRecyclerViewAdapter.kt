package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.ExpandableNestedRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R

class ParentRecyclerViewAdapter(
    private val data: List<ParentItemData>
) : RecyclerView.Adapter<ParentRecyclerViewAdapter.ParentRecyclerViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ParentRecyclerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_parent, parent, false)
        return ParentRecyclerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ParentRecyclerViewHolder,
        position: Int
    ) {
        val parentItem = data[position]
        holder.ivLogo.setImageResource(parentItem.logo)
        holder.title.text = parentItem.title

        holder.childRecyclerView.setHasFixedSize(true)
        holder.childRecyclerView.layoutManager = GridLayoutManager(holder.itemView.context, 3)

        val childAdapter = ChildRecyclerViewAdapter(parentItem.childItemList)
        holder.childRecyclerView.adapter = childAdapter

        //expandable

        val isExpandable = parentItem.isExpanded
        holder.childRecyclerView.visibility = if (isExpandable) View.VISIBLE else View.GONE

        holder.constraintLayout.setOnClickListener {

            isAnyItemExpanded(position)
            parentItem.isExpanded = !parentItem.isExpanded
            notifyItemChanged(position)
        }

    }

    override fun getItemCount() = data.size

    class ParentRecyclerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivLogo: ImageView = itemView.findViewById(R.id.parentLogoIv)
        val title: TextView = itemView.findViewById(R.id.parentTitleTv)
        val childRecyclerView: RecyclerView = itemView.findViewById(R.id.langRecyclerView)
        val constraintLayout: ConstraintLayout = itemView.findViewById(R.id.constraintLayout)
    }

    private fun isAnyItemExpanded(position: Int) {
        val anyItemExpanded = data.indexOfFirst {
            it.isExpanded
        }
        if (anyItemExpanded >= 0 && anyItemExpanded != position) {
            data[anyItemExpanded].isExpanded = false
            notifyItemChanged(anyItemExpanded)
        }
    }
}