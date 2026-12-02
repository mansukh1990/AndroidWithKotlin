package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedExpandableRecyclerView

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ItemParentNestedExpandableBinding

class ParentNestedExpandableRecyclerViewAdapter(
    private val parentNestedExpandableList: List<ParentNestedExpandableItem>
) : RecyclerView.Adapter<ParentNestedExpandableRecyclerViewAdapter.ParentNestedExpandableViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ParentNestedExpandableViewHolder {
        val binding = ItemParentNestedExpandableBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ParentNestedExpandableViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ParentNestedExpandableViewHolder,
        position: Int
    ) {
        holder.bind(parentNestedExpandableList[position])
    }

    override fun onBindViewHolder(
        holder: ParentNestedExpandableViewHolder,
        position: Int,
        payloads: MutableList<Any>
    ) {
        if (payloads.isNotEmpty() && ((payloads[0] == 0) or (payloads[0] == 1))) {
            holder.closeExpandedViews(payloads[0] as Int)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    override fun getItemCount(): Int {
        return parentNestedExpandableList.size
    }

    inner class ParentNestedExpandableViewHolder(private val binding: ItemParentNestedExpandableBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private fun setChildRecyclerView(childNestedExpandableItem: List<ChildNestedExpandableItem>) {
            binding.recyclerCard.visibility = View.VISIBLE
            val adapter = ChildNestedExpandableRecyclerViewAdapter(childNestedExpandableItem)
            binding.childRecyclerView.adapter = adapter
        }

        private fun isAnyItemOpened(position: Int) {
            if (position != RecyclerView.NO_POSITION) {
                var whichItemOpened: Int? = null
                val temp = parentNestedExpandableList.indexOfFirst {
                    it.parentContentNestedExpandableItem1.isExpanded or it.parentContentNestedExpandableItem2.isExpanded
                }

                if (temp >= 0 && temp != position) {
                    if (parentNestedExpandableList[temp].parentContentNestedExpandableItem1.isExpanded) {
                        parentNestedExpandableList[temp].parentContentNestedExpandableItem1.isExpanded = false
                        whichItemOpened = 0
                    } else if (parentNestedExpandableList[temp].parentContentNestedExpandableItem2.isExpanded) {
                        parentNestedExpandableList[temp].parentContentNestedExpandableItem2.isExpanded = false
                        whichItemOpened = 1
                    }
                    notifyItemChanged(temp, whichItemOpened)
                }
            }
        }

        fun closeExpandedViews(whichItemOpened: Int) {
            val upAnim = AnimationUtils.loadAnimation(binding.root.context, R.anim.up)

            when (whichItemOpened) {
                0 -> {
                    binding.card1.startAnimation(upAnim)
                }
                1 -> {
                    binding.card2.startAnimation(upAnim)
                }
            }

            binding.recyclerCard.visibility = View.GONE
        }

        init {
            binding.childRecyclerView.setHasFixedSize(true)
            binding.childRecyclerView.layoutManager = LinearLayoutManager(binding.root.context)

            binding.card1.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    val upAnim = AnimationUtils.loadAnimation(binding.root.context, R.anim.up)
                    val downAnim = AnimationUtils.loadAnimation(binding.root.context, R.anim.down)

                    val parentContent = parentNestedExpandableList[pos].parentContentNestedExpandableItem1
                    isAnyItemOpened(pos)

                    parentContent.isExpanded = !parentContent.isExpanded

                    if (parentContent.isExpanded) {
                        binding.card1.startAnimation(downAnim)
                    } else {
                        binding.card1.startAnimation(upAnim)
                    }

                    if (parentNestedExpandableList[pos].parentContentNestedExpandableItem2.isExpanded) {
                        binding.card2.startAnimation(upAnim)
                        parentNestedExpandableList[pos].parentContentNestedExpandableItem2.isExpanded = false
                    }

                    notifyItemChanged(pos, Unit)
                }
            }

            binding.card2.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    val upAnim = AnimationUtils.loadAnimation(binding.root.context, R.anim.up)
                    val downAnim = AnimationUtils.loadAnimation(binding.root.context, R.anim.down)

                    val parentContent = parentNestedExpandableList[pos].parentContentNestedExpandableItem2
                    isAnyItemOpened(pos)

                    parentContent.isExpanded = !parentContent.isExpanded

                    if (parentContent.isExpanded) {
                        binding.card2.startAnimation(downAnim)
                    } else {
                        binding.card2.startAnimation(upAnim)
                    }

                    if (parentNestedExpandableList[pos].parentContentNestedExpandableItem1.isExpanded) {
                        binding.card1.startAnimation(upAnim)
                        parentNestedExpandableList[pos].parentContentNestedExpandableItem1.isExpanded = false
                    }

                    notifyItemChanged(pos, Unit)
                }
            }
        }

        fun bind(parentNestedExpandableItem: ParentNestedExpandableItem) {

            binding.parentTv.text = parentNestedExpandableItem.parentContentNestedExpandableItem1.title
            binding.parentIv.setImageResource(parentNestedExpandableItem.parentContentNestedExpandableItem1.image)

            binding.parent2Tv.text = parentNestedExpandableItem.parentContentNestedExpandableItem2.title
            binding.parent2Iv.setImageResource(parentNestedExpandableItem.parentContentNestedExpandableItem2.image)

            when (true){
                parentNestedExpandableItem.parentContentNestedExpandableItem1.isExpanded -> {
                    setChildRecyclerView(parentNestedExpandableItem.parentContentNestedExpandableItem1.childNestedExpandableItem)
                }

                parentNestedExpandableItem.parentContentNestedExpandableItem2.isExpanded -> {
                    setChildRecyclerView(parentNestedExpandableItem.parentContentNestedExpandableItem2.childNestedExpandableItem)
                }

                else -> {
                    binding.recyclerCard.visibility = View.GONE
                }
            }
        }
    }
}