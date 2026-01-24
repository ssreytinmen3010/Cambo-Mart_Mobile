package com.ezpass.expressway.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ezpass.expressway.MainActivity
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.FragmentItemsBinding
import com.ezpass.expressway.fragment.adpter.ItemAdapter
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.ui.AddItemsActivity
import com.ezpass.expressway.viewModel.LoginViewModel
import retrofit2.Call

class ItemsFragment : Fragment(R.layout.fragment_items) {

    private var _binding: FragmentItemsBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: LoginViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentItemsBinding.bind(view)

        viewModel = LoginViewModel(requireContext())
        // Add Item button
        binding.btnAddItem.setOnClickListener {
            val intent = Intent(requireContext(), AddItemsActivity::class.java)
            startActivity(intent)
        }

        obSever()
    }

    override fun onResume() {
        super.onResume()
        fetchItems()
    }

    private fun fetchItems() {
        viewModel.getItem()
    }

    private fun obSever(){

        viewModel.getItemsLiveData.observe(requireActivity()){
            if(it != null){
                val adapter = ItemAdapter(it.items) { item ->

                }
                binding.rvItems.layoutManager = LinearLayoutManager(requireContext())
                binding.rvItems.adapter = adapter

            }
        }

        viewModel.errorResultState.observe(requireActivity()) {
            if (it.isNotEmpty()) {
                MessageUtils.createRoundedAlertDialog(requireActivity(), it, "", getString(R.string.ok), true)
                    .show()
            }
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
