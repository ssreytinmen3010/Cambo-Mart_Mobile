package com.ezpass.expressway.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.FragmentCustomersBinding
import com.ezpass.expressway.ui.AddCustomersActivity
import retrofit2.Call

data class CustomersModel(
    val name : String
)

class CustomersFragment : Fragment(R.layout.fragment_customers) {

    private var _binding: FragmentCustomersBinding? = null
    private val binding get() = _binding!!
    private var customerCall: Call<CustomersModel>? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCustomersBinding.bind(view)

        // Add Customer button
        binding.btnAddItem.setOnClickListener {
            val intent = Intent(requireContext(), AddCustomersActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

    }


    override fun onDestroyView() {
        super.onDestroyView()
        // Cancel API call if view is destroyed to prevent crashes
        customerCall?.cancel()
        _binding = null
    }
}
