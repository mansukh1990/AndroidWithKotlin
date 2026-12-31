package com.example.androidwithkotlin.AndroidWithKotlin.shimmerlayout

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityShimmerLayoutBinding

class ShimmerLayoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShimmerLayoutBinding
    private lateinit var adapter: ShimmerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityShimmerLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        val user = User("GeeksforGeeks", "www.geeksforgeeks.org", R.drawable.ic_launcher_background)
        adapter = ShimmerAdapter(arrayListOf(user, user, user, user, user, user, user, user,user,user,user,user,user,user,user))
        binding.recyclerView.adapter = adapter

        binding.startButton.setOnClickListener {
            binding.shimmerLayout.startShimmer()
            binding.shimmerLayout.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        }

        binding.stopButton.setOnClickListener {
            binding.shimmerLayout.stopShimmer()
            binding.shimmerLayout.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }
}
