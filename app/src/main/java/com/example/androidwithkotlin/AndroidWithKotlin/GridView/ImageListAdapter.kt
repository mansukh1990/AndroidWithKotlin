package com.example.androidwithkotlin.AndroidWithKotlin.GridView

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ListItemGridViewBinding

class ImageListAdapter(
    context: Context,
    resource: Int,
    private val itemList: Array<String>?
) : ArrayAdapter<String>(context, resource, itemList ?: emptyArray()) {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: ListItemGridViewBinding
        val view: View
        if (convertView == null) {
            binding = ListItemGridViewBinding.inflate(inflater, parent, false)
            view = binding.root
            view.tag = binding
        } else {
            binding = convertView.tag as ListItemGridViewBinding
            view = convertView
        }

        binding.textView.text = getItem(position) ?: ""
        binding.icon.setImageResource(R.mipmap.ic_launcher_round)

        return view
    }
}
