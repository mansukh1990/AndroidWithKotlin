package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedRecyclerView

data class ParentItem(
    val title: String,
    val logo: Int,
    val childItemList: List<ChildItem>
)
