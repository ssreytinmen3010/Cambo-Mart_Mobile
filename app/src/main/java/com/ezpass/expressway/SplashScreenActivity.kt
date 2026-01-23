package com.ezpass.expressway

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivitySplashScreenBinding
import com.ezpass.expressway.helper.IsLogin
import com.ezpass.expressway.ui.LoginActivity
import com.ezpass.expressway.ui.RegisterActivity

@SuppressLint("CustomSplashScreen")
class SplashScreenActivity : BaseActivity() {
    private lateinit var binding: ActivitySplashScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        initAction()
    }

    private fun initAction() {
        if (IsLogin().isLoggedIn) {
            val intent = Intent(this@SplashScreenActivity, MainActivity::class.java)
            startActivity(intent)
            finishAffinity()
        } else {
            val handler = Handler()
            handler.postDelayed({
                val intent = Intent(this@SplashScreenActivity, RegisterActivity::class.java)
                startActivity(intent)
                finishAffinity()
            }, 2000)
        }
    }

}