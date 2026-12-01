package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.ExpandableNestedRecyclerView

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedRecyclerView.ChildItem
import com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedRecyclerView.ParentItem
import com.example.androidwithkotlin.R

class ExpandableNestedRecyclerViewActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var parentRecyclerViewList: ArrayList<ParentItemData>
    private lateinit var parentRecyclerViewAdapter: ParentRecyclerViewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_expandable_nested_recycler_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.rvParent)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        parentRecyclerViewList = ArrayList()

        setRecyclerViewData()

        parentRecyclerViewAdapter = ParentRecyclerViewAdapter(parentRecyclerViewList)
        recyclerView.adapter = parentRecyclerViewAdapter

    }

    private fun setRecyclerViewData() {
        val childItemList6 = ArrayList<ChildItemData>()
        childItemList6.add(ChildItemData("C", R.drawable.c))
        childItemList6.add(ChildItemData("C#", R.drawable.csharp))
        childItemList6.add(ChildItemData("Java", R.drawable.java))
        childItemList6.add(ChildItemData("C++", R.drawable.cplusplus))

        parentRecyclerViewList.add(
            ParentItemData(
                "Game Development",
                R.drawable.console,
                childItemList6
            )
        )

        val childItem7 = ArrayList<ChildItemData>()
        childItem7.add(ChildItemData("Kotlin", R.drawable.kotlin))
        childItem7.add(ChildItemData("XML", R.drawable.xml))
        childItem7.add(ChildItemData("Java", R.drawable.java))

        parentRecyclerViewList.add(ParentItemData("Android Development", R.drawable.android, childItem7))

        val childItem8 = ArrayList<ChildItemData>()
        childItem8.add(ChildItemData("JavaScript", R.drawable.javascript))
        childItem8.add(ChildItemData("HTML", R.drawable.html))
        childItem8.add(ChildItemData("CSS", R.drawable.css))

        parentRecyclerViewList.add(
            ParentItemData(
                "Front End Web",
                R.drawable.front_end,
                childItem8
            )
        )

        val childItem9 = ArrayList<ChildItemData>()
        childItem9.add(ChildItemData("Julia", R.drawable.julia))
        childItem9.add(ChildItemData("Python", R.drawable.python))
        childItem9.add(ChildItemData("R", R.drawable.r))

        parentRecyclerViewList.add(
            ParentItemData(
                "Artificial Intelligence",
                R.drawable.ai,
                childItem9
            )
        )

        val childItem10 = ArrayList<ChildItemData>()
        childItem10.add(ChildItemData("Java", R.drawable.java))
        childItem10.add(ChildItemData("Python", R.drawable.python))
        childItem10.add(ChildItemData("PHP", R.drawable.php))
        childItem10.add(ChildItemData("JavaScript", R.drawable.javascript))

        parentRecyclerViewList.add(ParentItemData("Back End Web", R.drawable.backend, childItem10))

        val childItemList = ArrayList<ChildItemData>()
        childItemList.add(ChildItemData("C", R.drawable.c))
        childItemList.add(ChildItemData("C#", R.drawable.csharp))
        childItemList.add(ChildItemData("Java", R.drawable.java))
        childItemList.add(ChildItemData("C++", R.drawable.cplusplus))

        parentRecyclerViewList.add(
            ParentItemData(
                "Game Development",
                R.drawable.console,
                childItemList
            )
        )

        val childItem2 = ArrayList<ChildItemData>()
        childItem2.add(ChildItemData("Kotlin", R.drawable.kotlin))
        childItem2.add(ChildItemData("XML", R.drawable.xml))
        childItem2.add(ChildItemData("Java", R.drawable.java))

        parentRecyclerViewList.add(ParentItemData("Android Development", R.drawable.android, childItem2))

        val childItem3 = ArrayList<ChildItemData>()
        childItem3.add(ChildItemData("JavaScript", R.drawable.javascript))
        childItem3.add(ChildItemData("HTML", R.drawable.html))
        childItem3.add(ChildItemData("CSS", R.drawable.css))

        parentRecyclerViewList.add(
            ParentItemData(
                "Front End Web",
                R.drawable.front_end,
                childItem3
            )
        )

        val childItem4 = ArrayList<ChildItemData>()
        childItem4.add(ChildItemData("Julia", R.drawable.julia))
        childItem4.add(ChildItemData("Python", R.drawable.python))
        childItem4.add(ChildItemData("R", R.drawable.r))

        parentRecyclerViewList.add(
            ParentItemData(
                "Artificial Intelligence",
                R.drawable.ai,
                childItem4
            )
        )

        val childItem5 = ArrayList<ChildItemData>()
        childItem5.add(ChildItemData("Java", R.drawable.java))
        childItem5.add(ChildItemData("Python", R.drawable.python))
        childItem5.add(ChildItemData("PHP", R.drawable.php))
        childItem5.add(ChildItemData("JavaScript", R.drawable.javascript))

        parentRecyclerViewList.add(ParentItemData("Back End Web", R.drawable.backend, childItem5))
    }
}