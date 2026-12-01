package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedMultiViewTypeRecyclerView

data class NestedMultiViewTypeRecyclerViewData(val viewType: Int) {
    var childNestedMultiViewTypeRecyclerViewData: List<ChildNestedMultiViewTypeRecyclerViewData>? = null
    var banner: BannerData? = null

    constructor(
        viewType: Int,
        childNestedMultiViewTypeRecyclerViewData: List<ChildNestedMultiViewTypeRecyclerViewData>
    ) : this(viewType) {
        this.childNestedMultiViewTypeRecyclerViewData = childNestedMultiViewTypeRecyclerViewData
    }

    constructor(viewType: Int, banner: BannerData) : this(viewType) {
        this.banner = banner
    }
}

data class ChildNestedMultiViewTypeRecyclerViewData(
    val image: Int,
    val offer: String
)

data class BannerData(
    val image: Int
)
