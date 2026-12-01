package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R

class ChildAdapter(
    private val data: List<ChildItem>
) : RecyclerView.Adapter<ChildAdapter.ChildViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): ChildViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_child, parent, false)
        return ChildViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ChildViewHolder, position: Int
    ) {
        val childItem = data[position]
        holder.childLogoIv.setImageResource(childItem.logo)
        holder.childTitleTv.text = childItem.title
    }

    override fun getItemCount(): Int {
        return data.size
    }

    class ChildViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val childLogoIv: ImageView = itemView.findViewById(R.id.childLogoIv)
        val childTitleTv: TextView = itemView.findViewById(R.id.childTitleTv)
    }

}