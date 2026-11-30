package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.SearchViewRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R

class LanguageAdapter(
    private var data: List<LanguageData>
) : RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LanguageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_view_recycerview, parent, false)
        return LanguageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: LanguageViewHolder,
        position: Int
    ) {
        val languageData = data[position]
        holder.logo.setImageResource(languageData.logo)
        holder.title.text = languageData.title
        holder.description.text = languageData.description

        val isExpandable: Boolean = languageData.isExpandable

        holder.description.visibility = if (isExpandable) View.VISIBLE else View.GONE
        holder.arrowIv.rotation = if (isExpandable) 180f else 0f

        val toggleExpand = {
            isAnyItemExpanded(position)
            languageData.isExpandable = !languageData.isExpandable
            notifyItemChanged(position)
        }

        holder.constraintLayout.setOnClickListener { toggleExpand() }
        holder.arrowIv.setOnClickListener { toggleExpand() }
    }

    override fun getItemCount(): Int {
        return data.size
    }

    class LanguageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var logo: ImageView = itemView.findViewById(R.id.logoIv)
        var title: TextView = itemView.findViewById(R.id.titleTv)
        var description: TextView = itemView.findViewById(R.id.txtDesLanguage)
        val constraintLayout: ConstraintLayout = itemView.findViewById(R.id.clLanguage)
        var arrowIv: ImageView = itemView.findViewById(R.id.arrowIv)
    }

    fun setFilteredList(data: List<LanguageData>) {
        this.data = data
        notifyDataSetChanged()
    }

    private fun isAnyItemExpanded(position: Int) {
        val temp = data.indexOfFirst {
            it.isExpandable
        }
        if (temp >= 0 && temp != position) {
            data[temp].isExpandable = false
            notifyItemChanged(temp, 0)
        }

    }
}