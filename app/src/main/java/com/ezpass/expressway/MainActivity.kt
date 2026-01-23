package com.ezpass.expressway

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityMainBinding
import com.ezpass.expressway.fragment.CustomersFragment
import com.ezpass.expressway.fragment.InvoiceFragment
import com.ezpass.expressway.fragment.ItemsFragment
import com.ezpass.expressway.fragment.SettingFragment

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        if (savedInstanceState == null) {
            openFragment(ItemsFragment())
        }

        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {

                R.id.nav_items -> openFragment(ItemsFragment())

                R.id.nav_customers -> openFragment(CustomersFragment())

                R.id.nav_invoices -> openFragment(InvoiceFragment())

                R.id.nav_settings -> openFragment(SettingFragment())

                else -> false
            }
            true
        }
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
