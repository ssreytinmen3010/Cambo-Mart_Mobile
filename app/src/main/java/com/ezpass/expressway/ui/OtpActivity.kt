package com.ezpass.expressway.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import com.ezpass.expressway.MainActivity
import com.ezpass.expressway.R
import com.ezpass.expressway.api.model.RegisterModel
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityOtpBinding
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.helper.showToast
import com.ezpass.expressway.viewModel.LoginViewModel
import com.google.gson.Gson

class OtpActivity : BaseActivity() {
    private lateinit var binding: ActivityOtpBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpBinding.inflate(layoutInflater)
        viewModel = LoginViewModel(this)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        initPinCode()
        obSever()
        val data = intent.getStringExtra("DATA")
        val user = Gson().fromJson(data, RegisterModel::class.java)
        binding.tokenMessageTv.setOnClickListener {
            showToast(user.otpForDemo.toString())
        }
    }

    private fun viewModelVerify(){
        val data = intent.getStringExtra("DATA")
        val user = Gson().fromJson(data, RegisterModel::class.java)
        val body = HashMap<String, Any>()
        body["phone"] = user.phone.toString()
        body["otp"] = binding.pinCode.text.toString().trim()
        viewModel.verifyOtp(body)
    }

    private fun obSever(){

        viewModel.otpLiveData.observe(this){
            if(it != null){
                Log.d("GOD_DATA", it.toString())
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        viewModel.errorResultState.observe(this) {
            if (it.isNotEmpty()) {
                MessageUtils.createRoundedAlertDialog(this, it, "", getString(R.string.ok), true)
                    .show()
            }
        }

    }

    private fun initPinCode(){
        binding.btnVerify.isEnabled = false
        binding.pinCode.addTextChangedListener{
            if (it.toString().length == 6){
                binding.btnVerify.isEnabled = true
                viewModelVerify()
            }
        }
    }

}