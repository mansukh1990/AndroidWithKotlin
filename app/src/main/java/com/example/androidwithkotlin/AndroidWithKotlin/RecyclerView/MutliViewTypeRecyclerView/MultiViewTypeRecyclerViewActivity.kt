package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.MutliViewTypeRecyclerView

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityMultiViewTypeRecyclerViewBinding

class MultiViewTypeRecyclerViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMultiViewTypeRecyclerViewBinding
    private lateinit var mList: ArrayList<MultiViewTypeRecyclerViewData>
    private lateinit var multiViewTypeRecyclerViewAdapter: MultiViewTypeRecyclerViewAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMultiViewTypeRecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvMultiview.setHasFixedSize(true)
        binding.rvMultiview.layoutManager = LinearLayoutManager(this)

        mList = ArrayList()

        setRecyclerViewData()
        multiViewTypeRecyclerViewAdapter = MultiViewTypeRecyclerViewAdapter(mList)
        binding.rvMultiview.adapter = multiViewTypeRecyclerViewAdapter
    }

    private fun setRecyclerViewData() {
        mList.add(
            MultiViewTypeRecyclerViewData(
                "Captain America : The First Avenger",
                "During World War II, Steve Rogers decides to volunteer in an experiment that transforms his weak body. He must now battle a secret Nazi organisation headed by Johann Schmidt to defend his nation.",
                R.drawable.captain,
                null
            )
        )
        mList.add(
            MultiViewTypeRecyclerViewData(
                "The Incredible Hulk",
                null,
                null,
                R.drawable.hulk_logo
            )
        )

        mList.add(
            MultiViewTypeRecyclerViewData(
                "Avengers: Endgame",
                "After Thanos, an intergalactic warlord, disintegrates half of the universe, the Avengers must reunite and assemble again to reinvigorate their trounced allies and restore balance.",
                R.drawable.avengers_endgame,
                null
            )
        )

        mList.add(
            MultiViewTypeRecyclerViewData(
                "Doctor Strange",
                null,
                null,
                R.drawable.doc_strange_logo
            )
        )

        mList.add(
            MultiViewTypeRecyclerViewData(
                "Captain America : The First Avenger",
                "During World War II, Steve Rogers decides to volunteer in an experiment that transforms his weak body. He must now battle a secret Nazi organisation headed by Johann Schmidt to defend his nation.",
                R.drawable.captain,
                null
            )
        )

        mList.add(
            MultiViewTypeRecyclerViewData(
                "Avengers: Endgame",
                "After Thanos, an intergalactic warlord, disintegrates half of the universe, the Avengers must reunite and assemble again to reinvigorate their trounced allies and restore balance.",
                R.drawable.avengers_endgame,
                null
            )
        )

        mList.add(
            MultiViewTypeRecyclerViewData(
                "The Incredible Hulk",
                null,
                null,
                R.drawable.hulk_logo
            )
        )
    }
}