package com.ezpass.expressway.api.manager

import com.ezpass.expressway.MyApplication
import com.ezpass.expressway.api.Header
import com.ezpass.expressway.api.model.ApiResWrapper
import com.google.gson.JsonElement
import rx.Observable
import rx.android.schedulers.AndroidSchedulers
import rx.schedulers.Schedulers

class ApiImp : ApiManager() {

    // API CALL
    fun login(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.login(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun register(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.register(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun verifyOtp(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.verifyOtp(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun addItem(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.addItem(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun getItem(): Observable<ApiResWrapper<JsonElement>> =
        mAllService.getItem(Header.getHeaderAuth())
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())


    fun addCustomers(body : HashMap<String,Any>): Observable<ApiResWrapper<JsonElement>> =
        mAllService.addCustomers(Header.getHeaderAuth(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun getCustomers(): Observable<ApiResWrapper<JsonElement>> =
        mAllService.getCustomers(Header.getHeaderAuth())
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

}