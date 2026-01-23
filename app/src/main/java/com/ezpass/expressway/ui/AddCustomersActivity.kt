package com.ezpass.expressway.ui

import android.os.Bundle
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityAddCustomerBinding

class AddCustomersActivity : BaseActivity() {
    private lateinit var binding: ActivityAddCustomerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}