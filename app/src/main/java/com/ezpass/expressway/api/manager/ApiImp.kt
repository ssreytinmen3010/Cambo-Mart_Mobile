package com.ezpass.expressway.api.manager

import com.ezpass.expressway.MyApplication
import com.ezpass.expressway.api.Header
import com.ezpass.expressway.api.model.ApiResWrapper
import com.ezpass.expressway.api.model.CustomerModel
import com.ezpass.expressway.api.model.GetItemsModel
import com.ezpass.expressway.api.model.LoginReponeModel
import com.ezpass.expressway.api.model.RegisterModel
import com.google.gson.JsonElement
import okhttp3.MultipartBody
import okhttp3.RequestBody
import rx.Observable
import rx.android.schedulers.AndroidSchedulers
import rx.schedulers.Schedulers

class ApiImp : ApiManager() {

    // API CALL
    fun login(body : HashMap<String,Any>): Observable<LoginReponeModel> =
        mAllService.login(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun register(body : HashMap<String,Any>): Observable<RegisterModel> =
        mAllService.register(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun verifyOtp(body : HashMap<String,Any>): Observable<LoginReponeModel> =
        mAllService.verifyOtp(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun addItem(body : HashMap<String,Any>): Observable<JsonElement> =
        mAllService.addItem(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun addItemMultipart(
        itemName: RequestBody,
        itemCode: RequestBody,
        note: RequestBody,
        image: MultipartBody.Part
    ): Observable<ApiResWrapper<JsonElement>> =
        mAllService.addItemMultipart(
            Header.getHeaderAuth(),
            itemName,
            itemCode,
            note,
            image
        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())



    fun getItem(): Observable<GetItemsModel> =
        mAllService.getItem(Header.getHeaderAuth())
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun addCustomers(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.addCustomers(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun getCustomers(): Observable<CustomerModel> =
        mAllService.getCustomers(Header.getHeaderAuth())
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

}