package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.NestedExpandableRecyclerView

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityNestedExpandableRecyclerViewBinding

class NestedExpandableRecyclerViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNestedExpandableRecyclerViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNestedExpandableRecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvNestedExpandable.setHasFixedSize(true)
        binding.rvNestedExpandable.layoutManager = LinearLayoutManager(this)

        setRecyclerViewData(binding)
    }

    private fun setRecyclerViewData(binding: ActivityNestedExpandableRecyclerViewBinding) {

        val parentNestedExpandableItemList = mutableListOf<ParentNestedExpandableItem>()

        val childNestedExpandableItem1 = mutableListOf<ChildNestedExpandableItem>()

        childNestedExpandableItem1.add(ChildNestedExpandableItem("C" , R.drawable.c))
        childNestedExpandableItem1.add(ChildNestedExpandableItem("C++" , R.drawable.cplusplus))
        childNestedExpandableItem1.add(ChildNestedExpandableItem("Java" , R.drawable.java))
        childNestedExpandableItem1.add(ChildNestedExpandableItem("C#" , R.drawable.csharp))
        val parentContent1 = ParentContentNestedExpandableItem(R.drawable.console , "Game Development" , childNestedExpandableItem1)

        val childItems2 = mutableListOf<ChildNestedExpandableItem>()
        childItems2.add(ChildNestedExpandableItem("Kotlin" , R.drawable.kotlin))
        childItems2.add(ChildNestedExpandableItem("XML" , R.drawable.xml))
        childItems2.add(ChildNestedExpandableItem("Java" , R.drawable.java))
        val parentContent2 = ParentContentNestedExpandableItem(R.drawable.android , "Android Development" , childItems2)
        parentNestedExpandableItemList.add(ParentNestedExpandableItem(parentContent1 , parentContent2))

        val childItems3 = ArrayList<ChildNestedExpandableItem>()
        childItems3.add(ChildNestedExpandableItem("JavaScript", R.drawable.javascript))
        childItems3.add(ChildNestedExpandableItem("HTML", R.drawable.html))
        childItems3.add(ChildNestedExpandableItem("CSS", R.drawable.css))
        val parentContent3 = ParentContentNestedExpandableItem(R.drawable.front_end, "Front End Web", childItems3)

        val childItems4 = ArrayList<ChildNestedExpandableItem>()
        childItems4.add(ChildNestedExpandableItem("Julia", R.drawable.julia))
        childItems4.add(ChildNestedExpandableItem("Python", R.drawable.python))
        childItems4.add(ChildNestedExpandableItem("R", R.drawable.r))

        val parentContent4 = ParentContentNestedExpandableItem(R.drawable.ai, "Artificial Intelligence", childItems4)
        parentNestedExpandableItemList.add(ParentNestedExpandableItem(parentContent3, parentContent4))

        val childItems5 = ArrayList<ChildNestedExpandableItem>()
        childItems5.add(ChildNestedExpandableItem("Java", R.drawable.java))
        childItems5.add(ChildNestedExpandableItem("Python", R.drawable.python))
        childItems5.add(ChildNestedExpandableItem("PHP", R.drawable.php))
        childItems5.add(ChildNestedExpandableItem("JavaScript", R.drawable.javascript))

        val parentContent5 = ParentContentNestedExpandableItem(R.drawable.backend, "Back End Web", childItems5)
        val parentContent6 = ParentContentNestedExpandableItem(R.drawable.console, "Game", childNestedExpandableItem1)
        parentNestedExpandableItemList.add(ParentNestedExpandableItem(parentContent5, parentContent6))


        val parentContent7 = ParentContentNestedExpandableItem(R.drawable.front_end, "Front End Web", childItems3)
        val parentContent8 = ParentContentNestedExpandableItem(R.drawable.ai, "Artificial Intelligence", childItems4)

        parentNestedExpandableItemList.add(ParentNestedExpandableItem(parentContent7, parentContent8))

        val adapter = ParentNestedExpandableRecyclerViewAdapter(parentNestedExpandableItemList)
        binding.rvNestedExpandable.adapter = adapter

    }
}