package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedExpandableRecyclerView

data class ParentNestedExpandableItem(
    val parentContentNestedExpandableItem1: ParentContentNestedExpandableItem,
    val parentContentNestedExpandableItem2: ParentContentNestedExpandableItem
)

data class ParentContentNestedExpandableItem(
    val image: Int,
    val title: String,
    val childNestedExpandableItem: List<ChildNestedExpandableItem>,
    var isExpanded: Boolean = false
)

data class ChildNestedExpandableItem(
    val title: String, val image: Int
)
