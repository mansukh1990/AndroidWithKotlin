package com.example.androidwithkotlin.baseModel.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.baseModel.model.NumberModel
import com.example.androidwithkotlin.baseModel.ui.activity.OneActivity
import com.example.androidwithkotlin.baseModel.ui.adapter.NumberAdapter
import com.example.androidwithkotlin.baseModel.ui.base.BaseFragment
import com.example.androidwithkotlin.databinding.FragmentOneBinding

class OneFragment : BaseFragment<FragmentOneBinding>(
) {

    private lateinit var numberAdapter: NumberAdapter
    private val numberList = ArrayList<NumberModel>()

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentOneBinding
        get() = FragmentOneBinding::inflate

    override fun setupView(binding: FragmentOneBinding) {
        // binding.tvFragmentOne.text = "One Fragment"
        (requireActivity() as OneActivity).setToolbarTitle("One Fragment")

        for (number in 1..20) {
            numberList.add(NumberModel(number))
        }

        numberAdapter = NumberAdapter(
            context = requireContext(),
            items = numberList
        )
        binding.recyclerViewNumbers.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewNumbers.adapter = numberAdapter
        numberAdapter.addItems(numberList)

        numberAdapter.itemClickListener = { view, item, position ->

            if (view.id == R.id.tvNumber) {
                Toast.makeText(
                    requireContext(),
                    "Selected Number is ${item.number}",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }

    }


    override fun setonClickListener() {
//        binding.tvFragmentOne.setOnClickListener {
//            Toast.makeText(requireContext(), binding.tvFragmentOne.text, Toast.LENGTH_SHORT).show()
//        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setObserver()
    }

    override fun setObserver() {
        super.setObserver()
        Toast.makeText(requireActivity(), "Mansukh", Toast.LENGTH_SHORT).show()
    }


}