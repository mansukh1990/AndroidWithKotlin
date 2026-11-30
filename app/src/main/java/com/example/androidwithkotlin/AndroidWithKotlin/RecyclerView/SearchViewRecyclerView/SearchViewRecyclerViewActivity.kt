package com.example.androidwithkotlin.AndroidWithKotlin.RecyclerView.SearchViewRecyclerView

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidwithkotlin.R
import java.util.Locale

class SearchViewRecyclerViewActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private lateinit var tvNoData: TextView
    private var languageList = ArrayList<LanguageData>()
    private lateinit var languageAdapter: LanguageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search_view_recycler_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.searchView)
        tvNoData = findViewById(R.id.tvNoData)

        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        addDataToList()
        languageAdapter = LanguageAdapter(languageList)
        recyclerView.adapter = languageAdapter

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }

        })

    }

    private fun filterList(query: String?) {
        if (query != null) {
            val lowerCaseQuery = query.lowercase(Locale.ROOT)
            val filteredList = ArrayList<LanguageData>()
            for (i in languageList) {
                if (i.title.lowercase(Locale.ROOT).contains(lowerCaseQuery)) {
                    filteredList.add(i)
                }
            }

            if (filteredList.isEmpty()) {
                tvNoData.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvNoData.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
            }
            languageAdapter.setFilteredList(filteredList)
        }
    }

    private fun addDataToList() {
        languageList.add(
            LanguageData(
                "Java",
                R.drawable.java,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "Kotlin",
                R.drawable.kotlin,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "C++",
                R.drawable.cplusplus,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "Python",
                R.drawable.python,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "HTML",
                R.drawable.html,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "Swift",
                R.drawable.swift,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "C#",
                R.drawable.csharp,
                resources.getString(R.string.str_language_desc)
            )
        )
        languageList.add(
            LanguageData(
                "JavaScript",
                R.drawable.javascript,
                resources.getString(R.string.str_language_desc)
            )
        )

    }
}