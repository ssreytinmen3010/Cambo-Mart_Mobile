package com.ezpass.expressway.ui
import android.os.Bundle
import com.ezpass.expressway.R
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.ActivityAddItemBinding
import com.ezpass.expressway.helper.MessageUtils
import com.ezpass.expressway.viewModel.LoginViewModel

class AddItemsActivity : BaseActivity() {
    private lateinit var viewModel: LoginViewModel

    private lateinit var binding: ActivityAddItemBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarColor(R.color.white)
        viewModel = LoginViewModel(this)
        obSever()
        initAction()
    }


    private fun initAction(){
        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val code = binding.etCode.text.toString().trim()
            val note = binding.etNote.text.toString().trim()
            if (name.isNotEmpty() || code.isNotEmpty() || note.isNotEmpty()){
                addItemViewModel()
            }
        }
    }

    private fun addItemViewModel(){
        val body = HashMap<String, Any>()
        body["item_name"] = binding.etName.text.toString().trim()
        body["item_code"] = binding.etCode.text.toString().trim()
        body["note"] = binding.etNote.text.toString().trim()
//        body["image_id"] = "1"
        viewModel.addItem(body)
    }

    private fun obSever(){

        viewModel.loginData.observe(this){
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