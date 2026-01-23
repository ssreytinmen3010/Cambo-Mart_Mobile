package com.ezpass.expressway.ui

import android.os.Bundle
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityAddItemBinding

class AddItemsActivity : BaseActivity() {
    private lateinit var binding: ActivityAddItemBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}