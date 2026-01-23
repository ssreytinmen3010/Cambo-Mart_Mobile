package com.ezpass.expressway.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.FragmentSettingBinding
class SettingFragment : Fragment(R.layout.fragment_setting) {

    private var _binding: FragmentSettingBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSettingBinding.bind(view)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Logout button
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

