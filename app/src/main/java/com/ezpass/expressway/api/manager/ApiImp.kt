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
        mAllService.login(Header.getHeader(),body)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())

    fun fetchPlate(): Observable<ApiResWrapper<JsonElement>> =
        mAllService.fetchPlate(Header.getHeader())
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
}