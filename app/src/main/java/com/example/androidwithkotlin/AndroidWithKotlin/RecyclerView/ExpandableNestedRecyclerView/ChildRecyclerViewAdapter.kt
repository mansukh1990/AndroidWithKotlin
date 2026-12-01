package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.ExpandableNestedRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R

class ChildRecyclerViewAdapter(
    private val data: List<ChildItemData>
) : RecyclerView.Adapter<ChildRecyclerViewAdapter.ChildRecyclerViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChildRecyclerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_child, parent, false)
        return ChildRecyclerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ChildRecyclerViewHolder,
        position: Int
    ) {
        val data = data[position]
        holder.childLogoIv.setImageResource(data.logo)
        holder.childTitleTv.text = data.title

    }

    override fun getItemCount() = data.size

    class ChildRecyclerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val childLogoIv: ImageView = itemView.findViewById(R.id.childLogoIv)
        val childTitleTv: TextView = itemView.findViewById(R.id.childTitleTv)

    }

}