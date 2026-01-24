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
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.viewModel.LoginViewModel
import com.google.android.gms.common.api.HasApiKey

class LoginActivity : BaseActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        viewModel = LoginViewModel(this)
        initAction()
        obSever()
    }

    private fun obSever(){

        viewModel.loginData.observe(this){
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

    private fun loginViewModel(){
        val body = HashMap<String,Any>()
        body["phone"] = binding.etPhoneNumber.text.toString().trim()
        viewModel.login(body)
    }

    private fun initAction(){

        binding.btnLogin.setOnClickListener {
            val phone = binding.etPhoneNumber.text.toString().trim()
            if (phone.isNotEmpty()){
                loginViewModel()
            }else{
                MessageUtils.createRoundedAlertDialog(this, "Please input Phone number", "", getString(R.string.ok), true)
                    .show()
            }
        }

        binding.appBarLayout.backButton.setOnClickListener {
            finish()
        }

        binding.appBarLayout.title.visibility = View.GONE

    }

}