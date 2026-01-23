package com.ezpass.expressway.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.FragmentItemsBinding
import com.ezpass.expressway.ui.AddItemsActivity
import retrofit2.Call


data class ItemResponse(
    val name : String
)

class ItemsFragment : Fragment(R.layout.fragment_items) {

    private var _binding: FragmentItemsBinding? = null
    private val binding get() = _binding!!
    private var itemCall: Call<ItemResponse>? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentItemsBinding.bind(view)

        // Add Item button
        binding.btnAddItem.setOnClickListener {
            val intent = Intent(requireContext(), AddItemsActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        fetchItems()
    }

    private fun fetchItems() {

    }


    override fun onDestroyView() {
        super.onDestroyView()
        // Cancel API call if fragment is destroyed to avoid crashes
        itemCall?.cancel()
        _binding = null
    }
}
