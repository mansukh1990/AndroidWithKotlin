package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.ExpandableNestedRecyclerView

data class ParentItemData(
    val title: String,
    val logo: Int,
    val childItemList: ArrayList<ChildItemData>,
    var isExpanded: Boolean = false
)
