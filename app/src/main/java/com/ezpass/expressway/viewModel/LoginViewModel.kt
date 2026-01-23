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

    private val _liveData: MutableLiveData<JsonElement> = MutableLiveData()
    val liveData: LiveData<JsonElement> get() = _liveData

    private val errorLiveData: MutableLiveData<String> = MutableLiveData()
    val errorResultState: LiveData<String> get() = errorLiveData

    fun login(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().login(body).subscribe({
            _liveData.value = it.data!!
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


    fun register(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().register(body).subscribe({
            _liveData.value = it.data!!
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


    fun verifyOtp(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().verifyOtp(body).subscribe({
            _liveData.value = it.data!!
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


    fun addItem(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().addItem(body).subscribe({
            _liveData.value = it.data!!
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


    fun getItem() {
        loadingDialog.show()
        loginDataSubscription = ApiImp().getItem().subscribe({
            _liveData.value = it.data!!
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


    fun addCustomers(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().addCustomers(body).subscribe({
            _liveData.value = it.data!!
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

    fun getCustomers() {
        loadingDialog.show()
        loginDataSubscription = ApiImp().getCustomers().subscribe({
            _liveData.value = it.data!!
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