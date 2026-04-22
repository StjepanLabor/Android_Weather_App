package com.example.weather.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weather.R
import com.example.weather.adapter.ItemAdapter
import com.example.weather.databinding.FragmentItemsBinding
import com.example.weather.framework.fetchItems
import com.example.weather.model.Item


class ItemsFragment : Fragment() {

private lateinit var binding: FragmentItemsBinding
private lateinit var items:MutableList<Item>





    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentItemsBinding.inflate(
                inflater,
            container,
            false

                )

        items=requireContext().fetchItems()
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvItems.apply{

            layoutManager= LinearLayoutManager(requireContext())
            adapter= ItemAdapter(requireContext(), items)
        }
    }

}