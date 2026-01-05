package com.ezpass.expressway.viewModel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ezpass.expressway.api.manager.ApiImp
import com.ezpass.expressway.api.manager.ApiManager
import com.ezpass.expressway.api.network.CallBackWrapper
import com.ezpass.expressway.base.BaseViewModel
import com.google.gson.JsonElement
import rx.Subscription

class LoginViewModel(context: Context) : BaseViewModel(context) {

    private var loginDataSubscription: Subscription? = null

    private val loginLiveData: MutableLiveData<JsonElement> = MutableLiveData()
    val loginResultState: LiveData<JsonElement> get() = loginLiveData

    private val errorLiveData: MutableLiveData<String> = MutableLiveData()
    val errorResultState: LiveData<String> get() = errorLiveData

    fun login(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().login(body).subscribe({
            loginLiveData.value = it.data!!
            loadingDialog.hide()
        }, {
            object : CallBackWrapper(it, arrayListOf()) {
                override fun onCallbackWrapper(
                    status: ApiManager.NetworkErrorStatus,
                    data: String
                ) {
                    loadingDialog.hide()
                    errorLiveData.value = data
                }
            }
        })
    }

    fun fetchPlate() {
        loadingDialog.show()
        loginDataSubscription = ApiImp().fetchPlate().subscribe({
            loginLiveData.value = it.data!!
            loadingDialog.hide()
        }, {
            object : CallBackWrapper(it, arrayListOf()) {
                override fun onCallbackWrapper(
                    status: ApiManager.NetworkErrorStatus,
                    data: String
                ) {
                    loadingDialog.hide()
                    errorLiveData.value = data
                }
            }
        })
    }
}