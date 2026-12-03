package com.example.androidwithkotlin.baseModel.ui.fragment

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.baseModel.model.NumberModel
import com.example.androidwithkotlin.baseModel.ui.activity.ThreeActivity
import com.example.androidwithkotlin.baseModel.ui.base.BaseFragment
import com.example.androidwithkotlin.baseModel.ui.base.GenericRecyclerViewAdapter
import com.example.androidwithkotlin.databinding.FragmentThreeBinding
import com.example.androidwithkotlin.databinding.ItemNumberViewBinding


class ThreeFragment : BaseFragment<FragmentThreeBinding>() {

    private lateinit var adapter: GenericRecyclerViewAdapter<NumberModel, ItemNumberViewBinding>
    private var numberList: MutableList<NumberModel> = mutableListOf()

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentThreeBinding
        get() = FragmentThreeBinding::inflate

    override fun setupView(binding: FragmentThreeBinding) {
        (requireActivity() as ThreeActivity).setToolbarTitle("Three Fragment")

        for (number in 1..50) {
            numberList.add(NumberModel(number))

        }

        adapter = GenericRecyclerViewAdapter(R.layout.item_number_view,listener)
        binding.recyclerViewNumbers.layoutManager = LinearLayoutManager(requireActivity())
        binding.recyclerViewNumbers.adapter = adapter
        adapter.addItems(numberList)


    }
    private val listener : (ItemNumberViewBinding,NumberModel) -> Unit = {
        binding,item ->
        binding.numberModel = item
        binding.tvNumber.setOnClickListener {
            Toast.makeText(requireActivity(), "Selected Number is : ${item.number}", Toast.LENGTH_SHORT).show()
        }

    }

    override fun setonClickListener() {

    }


}