package com.ezpass.expressway.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ezpass.expressway.R
import com.ezpass.expressway.api.model.CustomerModel
import com.ezpass.expressway.databinding.FragmentCustomersBinding
import com.ezpass.expressway.fragment.adpter.CustomerAdapter
import com.ezpass.expressway.fragment.adpter.ItemAdapter
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.ui.AddCustomersActivity
import com.ezpass.expressway.viewModel.LoginViewModel


class CustomersFragment : Fragment(R.layout.fragment_customers) {
    private lateinit var viewModel: LoginViewModel

    private var _binding: FragmentCustomersBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCustomersBinding.bind(view)

        viewModel = LoginViewModel(requireContext())

        // Add Customer button
        binding.btnAddItem.setOnClickListener {
            val intent = Intent(requireContext(), AddCustomersActivity::class.java)
            startActivity(intent)
        }

        obSever()


    }

    override fun onResume() {
        super.onResume()
        fetchCustomers()
    }

    private fun fetchCustomers() {
        viewModel.getCustomers()
    }

    private fun obSever(){

        viewModel.customerLiveData.observe(requireActivity()){
            if(it != null){
                Log.d("DATA_LOG", it.toString())
                val adapter = CustomerAdapter(it.data) { item ->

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
