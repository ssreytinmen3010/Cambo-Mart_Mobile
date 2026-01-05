package com.ezpass.expressway

import android.os.Bundle
import android.widget.Toast
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityMainBinding
import com.ezpass.expressway.helper.initImage
import com.ezpass.expressway.viewModel.LoginViewModel

class MainActivity : BaseActivity(){

    private lateinit var viewModel: LoginViewModel
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = LoginViewModel(this)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        init()
        observe()
    }


    private fun observe() {
        viewModel.loginResultState.observe(this) {
            Toast.makeText(this, it.toString(), Toast.LENGTH_SHORT).show()
        }
        viewModel.errorResultState.observe(this) {
            Toast.makeText(this, it.toString(), Toast.LENGTH_SHORT).show()
        }
        binding.image.initImage("https://plus.unsplash.com/premium_photo-1664474619075-644dd191935f?fm=jpg&q=60&w=3000&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8aW1hZ2V8ZW58MHx8MHx8fDA%3D")

    }
    private fun init() {
        viewModel.fetchPlate()
    }
}