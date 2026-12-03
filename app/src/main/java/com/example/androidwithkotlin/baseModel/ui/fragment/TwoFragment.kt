package com.example.androidwithkotlin.baseModel.ui.fragment

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.baseModel.model.AlphabetModel
import com.example.androidwithkotlin.baseModel.ui.activity.TwoActivity
import com.example.androidwithkotlin.baseModel.ui.adapter.AlphabetAdapter
import com.example.androidwithkotlin.baseModel.ui.base.BaseFragment
import com.example.androidwithkotlin.databinding.FragmentTwoBinding

class TwoFragment : BaseFragment<FragmentTwoBinding>() {

    private lateinit var alphabetAdapter: AlphabetAdapter
    private val alphabetList = ArrayList<AlphabetModel>()


    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentTwoBinding
        get() = FragmentTwoBinding::inflate

    override fun setupView(binding: FragmentTwoBinding) {
        // binding.tvFragmentTwo.text = "Two Fragment"
        (requireActivity() as TwoActivity).setToolbarTitle("Two Fragment")

        for (alphabet in 'A'..'Z') {
            alphabetList.add(AlphabetModel(alphabet.toString()))
        }
        binding.recyclerViewAlphabet.layoutManager = LinearLayoutManager(requireActivity())
        alphabetAdapter = AlphabetAdapter(
            context = requireContext(),
            items = alphabetList
        )

        binding.recyclerViewAlphabet.adapter = alphabetAdapter
        alphabetAdapter.addItems(alphabetList)

        alphabetAdapter.itemClickListener = { view, item, position ->
            Toast.makeText(
                requireContext(),
                "Selected Alphabet is ${item.alphabet}",
                Toast.LENGTH_SHORT
            ).show()
        }

    }


    override fun setonClickListener() {
//        binding.tvFragmentTwo.setOnClickListener {
//            Toast.makeText(requireContext(), binding.tvFragmentTwo.text, Toast.LENGTH_SHORT).show()
//        }
    }

}