package com.ezpass.expressway.ui

import android.os.Bundle
import com.ezpass.expressway.R
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityAddCustomerBinding
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.viewModel.LoginViewModel

class AddCustomersActivity : BaseActivity() {
    private lateinit var binding: ActivityAddCustomerBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        viewModel = LoginViewModel(this)
        initAction()
        obSever()
    }


    private fun addCustomersViewModel(){
        val body = HashMap<String, Any>()
        body["name"] = binding.etName.text.toString().trim()
        body["phone"] = binding.etPhone.text.toString().trim()
        body["alternative_phone"] = binding.etAltPhone.text.toString().trim()
        body["address"] = binding.etAddress.text.toString().trim()
        body["note"] = binding.etNote.text.toString().trim()
        viewModel.addCustomers(body)
    }


    private fun initAction(){
        binding.btnSave.setOnClickListener {
            addCustomersViewModel()
        }
    }

    private fun obSever(){

        viewModel.liveData.observe(this){
            finish()
        }

        viewModel.errorResultState.observe(this) {
            if (it.isNotEmpty()) {
                MessageUtils.createRoundedAlertDialog(this, it, "", getString(R.string.ok), true)
                    .show()
            }
        }

    }

}