package com.ezpass.expressway.api

import com.ezpass.expressway.api.model.ApiResWrapper
import com.google.gson.JsonElement
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.POST
import retrofit2.http.QueryMap
import rx.Observable

interface ServiceAPI {

    @POST("api/login'")
    fun login(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>


    @POST("/api/register")
    fun register(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>

    @POST("api/verify-otp'")
    fun verifyOtp(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>


    @POST("api/items")
    fun addItem(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>


    @GET("api/items")
    fun getItem(
        @HeaderMap headers: Map<String, String>,
    ): Observable<ApiResWrapper<JsonElement>>


    @POST("api/customers")
    fun addCustomers(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>


    @GET("api/customers")
    fun getCustomers(
        @HeaderMap headers: Map<String, String>,
    ): Observable<ApiResWrapper<JsonElement>>

}