package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R

class ParentAdapter(
    private val data: List<ParentItem>,
) : RecyclerView.Adapter<ParentAdapter.ParentViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ParentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_parent, parent, false)
        return ParentViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: ParentViewHolder,
        position: Int
    ) {
        val item = data[position]
        holder.logoIv.setImageResource(item.logo)
        holder.titleTv.text = item.title

        holder.childRecyclerView.setHasFixedSize(true)
        holder.childRecyclerView.layoutManager = GridLayoutManager(holder.itemView.context, 3)
        holder.childRecyclerView.adapter = ChildAdapter(item.childItemList)

    }

    override fun getItemCount(): Int {
        return data.size
    }

    class ParentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val logoIv: ImageView = itemView.findViewById(R.id.parentLogoIv)
        val titleTv: TextView = itemView.findViewById(R.id.parentTitleTv)
        val childRecyclerView: RecyclerView = itemView.findViewById(R.id.langRecyclerView)
    }


}