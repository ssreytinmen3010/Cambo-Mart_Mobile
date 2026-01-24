package com.ezpass.expressway.viewModel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ezpass.expressway.MyApplication.Companion.context
import com.ezpass.expressway.api.manager.ApiImp
import com.ezpass.expressway.api.manager.ApiManager
import com.ezpass.expressway.api.model.CustomerModel
import com.ezpass.expressway.api.model.GetItemsModel
import com.ezpass.expressway.api.model.LoginReponeModel
import com.ezpass.expressway.api.model.RegisterModel
import com.ezpass.expressway.api.network.CallBackWrapper
import com.ezpass.expressway.base.BaseViewModel
import com.ezpass.expressway.helper.Constants
import com.ezpass.expressway.helper.SharedPreferenceUtil
import com.google.gson.JsonElement
import com.squareup.moshi.Json
import okhttp3.MultipartBody
import okhttp3.RequestBody
import rx.Subscription

class LoginViewModel(context: Context) : BaseViewModel(context) {

    private var loginDataSubscription: Subscription? = null

    private val _liveData: MutableLiveData<JsonElement> = MutableLiveData()
    val liveData: LiveData<JsonElement> get() = _liveData

    private val _customerLiveData: MutableLiveData<CustomerModel> = MutableLiveData()
    val customerLiveData: LiveData<CustomerModel> get() = _customerLiveData
    private val _getItemsLiveData: MutableLiveData<GetItemsModel> = MutableLiveData()
    val getItemsLiveData: LiveData<GetItemsModel> get() = _getItemsLiveData
    private val _loginData: MutableLiveData<LoginReponeModel> = MutableLiveData()
    val loginData: LiveData<LoginReponeModel> get() = _loginData

    private val _otpLiveData: MutableLiveData<LoginReponeModel> = MutableLiveData()
    val otpLiveData: LiveData<LoginReponeModel> get() = _otpLiveData

    private val _registerLiveData: MutableLiveData<RegisterModel> = MutableLiveData()
    val registerLiveData: LiveData<RegisterModel> get() = _registerLiveData

    private val errorLiveData: MutableLiveData<String> = MutableLiveData()
    val errorResultState: LiveData<String> get() = errorLiveData

    fun login(body: HashMap<String, Any>) {
        loadingDialog.show()
        loginDataSubscription = ApiImp().login(body).subscribe({
            _loginData.value = it
            SharedPreferenceUtil().addToSp(Constants.SharedPreferenceKey.token, it.token.toString())
            SharedPreferenceUtil().saveUserSharePreference(context, it.user!!)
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
            _registerLiveData.value = it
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
            _otpLiveData.value = it
            SharedPreferenceUtil().addToSp(Constants.SharedPreferenceKey.token, it.token.toString())
            SharedPreferenceUtil().saveUserSharePreference(context, it.user!!)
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
            _liveData.value = it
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


    fun addItem(
        itemName: RequestBody,
        itemCode: RequestBody,
        note: RequestBody,
        image: MultipartBody.Part
    ) {
        loadingDialog.show()

        loginDataSubscription =
            ApiImp().addItemMultipart(
                itemName,
                itemCode,
                note,
                image
            ).subscribe({

                _liveData.value = it.data!!
                loadingDialog.hide()

            }, { throwable ->

                loadingDialog.hide()

                object : CallBackWrapper(throwable, arrayListOf()) {
                    override fun onCallbackWrapper(
                        status: ApiManager.NetworkErrorStatus,
                        data: String
                    ) {
                        errorLiveData.value = data
                    }
                }
            })
    }




    fun getItem() {
        loadingDialog.show()
        loginDataSubscription = ApiImp().getItem().subscribe({
            _getItemsLiveData.value = it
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
            _customerLiveData.value = it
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