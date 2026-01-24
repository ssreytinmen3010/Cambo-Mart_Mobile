package com.ezpass.expressway.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ezpass.expressway.MainActivity
import com.ezpass.expressway.R
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityLoginBinding
import com.ezpass.expressway.databinding.ActivityRegisterBinding
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.viewModel.LoginViewModel
import com.google.gson.Gson

class RegisterActivity : BaseActivity() {

    private lateinit var viewModel: LoginViewModel

    private lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel = LoginViewModel(this)
        statusBarColor(R.color.white)
        initAction()
        obSever()
    }

    private fun obSever(){

        viewModel.registerLiveData.observe(this){
            if(it != null){
                val gson = Gson()
                val dataString = gson.toJson(it)
                val intent = Intent(this@RegisterActivity, OtpActivity::class.java)
                intent.putExtra("DATA", dataString)
                startActivity(intent)
            }
        }

        viewModel.errorResultState.observe(this) {
            if (it.isNotEmpty()) {
                MessageUtils.createRoundedAlertDialog(this, it, "", getString(R.string.ok), true)
                    .show()
            }
        }

    }

    private fun registerViewModel(){
        val body = HashMap<String,Any>()
        body["phone"] = binding.etPhoneNumber.text.toString().trim()
        viewModel.register(body)
    }

    private fun initAction(){

        binding.tvLogin.setOnClickListener {
            val intent = Intent(this@RegisterActivity, LoginActivity::class.java)
            startActivity(intent)
        }

        binding.btnSignUp.setOnClickListener {
            val phone = binding.etPhoneNumber.text.toString().trim()
            if (phone.isNotEmpty()){
                registerViewModel()
            }else{
                MessageUtils.createRoundedAlertDialog(this, "Please input Phone number", "", getString(R.string.ok), true)
                    .show()
            }
        }

    }
}