package com.ezpass.expressway.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.FragmentInvoiceBinding

class InvoiceFragment : Fragment(R.layout.fragment_invoice) {

    private var _binding: FragmentInvoiceBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentInvoiceBinding.bind(view)

        // TODO: setup RecyclerView, adapter, click add item
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
