package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedMultiViewTypeRecyclerView

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.databinding.ActivityNestedMultiViewTypeRecyclerViewBinding

class NestedMultiViewTypeRecyclerViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNestedMultiViewTypeRecyclerViewBinding
    private lateinit var mList: ArrayList<NestedMultiViewTypeRecyclerViewData>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNestedMultiViewTypeRecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvNestedMultiview.setHasFixedSize(true)
        binding.rvNestedMultiview.layoutManager = LinearLayoutManager(this)

        mList = ArrayList()
        setRecyclerViewData()
        val adapter = NestedMultiViewTypeRecyclerViewAdapter(mList)
        binding.rvNestedMultiview.adapter = adapter
    }

    private fun setRecyclerViewData() {
        // best seller
        val bestSellerList = ArrayList<ChildNestedMultiViewTypeRecyclerViewData>()
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.bags,
                "Up to 20% off"
            )
        )
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.mobiles,
                "Up to 10% off"
            )
        )
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.watches,
                "Up to 40% off"
            )
        )
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.bags,
                "Up to 20% off"
            )
        )
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.mobiles,
                "Up to 10% off"
            )
        )
        bestSellerList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.watches,
                "Up to 40% off"
            )
        )

        //clothing
        val clothingList = ArrayList<ChildNestedMultiViewTypeRecyclerViewData>()
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.levis_clothing,
                "Up to 25% off"
            )
        )
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.women_clothing,
                "Up to 30% off"
            )
        )
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.nikeshoes,
                "Up to 35% off"
            )
        )
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.levis_clothing,
                "Up to 25% off"
            )
        )
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.women_clothing,
                "Up to 30% off"
            )
        )
        clothingList.add(
            ChildNestedMultiViewTypeRecyclerViewData(
                R.drawable.nikeshoes,
                "Up to 35% off"
            )
        )

        mList.add(NestedMultiViewTypeRecyclerViewData(Constant.BEST_SELLER, bestSellerList))
        mList.add(
            NestedMultiViewTypeRecyclerViewData(
                Constant.BANNER,
                BannerData(R.drawable.tv_offer)
            )
        )
        mList.add(NestedMultiViewTypeRecyclerViewData(Constant.CLOTHING, clothingList))
        mList.add(
            NestedMultiViewTypeRecyclerViewData(
                Constant.BANNER,
                BannerData(R.drawable.nikon_canon_offer)
            )
        )
        mList.add(
            NestedMultiViewTypeRecyclerViewData(
                Constant.BEST_SELLER,
                bestSellerList.asReversed()
            )
        )
        mList.add(
            NestedMultiViewTypeRecyclerViewData(
                Constant.BANNER,
                BannerData(R.drawable.offer_shoping)
            )
        )
    }
}