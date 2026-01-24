package com.ezpass.expressway.api

import com.ezpass.expressway.api.model.ApiResWrapper
import com.ezpass.expressway.api.model.CustomerModel
import com.ezpass.expressway.api.model.GetItemsModel
import com.ezpass.expressway.api.model.LoginReponeModel
import com.ezpass.expressway.api.model.RegisterModel
import com.google.gson.JsonElement
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import rx.Observable

interface ServiceAPI {

    @POST("api/login")
    fun login(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<LoginReponeModel>


    @POST("/api/register")
    fun register(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<RegisterModel>

    @POST("api/verify-otp")
    fun verifyOtp(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<LoginReponeModel>


    @POST("api/items")
    fun addItem(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<JsonElement>

    @Multipart
    @POST("api/items")
    fun addItemMultipart(
        @HeaderMap headers: Map<String, String>,
        @Part("item_name") itemName: RequestBody,
        @Part("item_code") itemCode: RequestBody,
        @Part("note") note: RequestBody,
        @Part image: MultipartBody.Part
    ): Observable<ApiResWrapper<JsonElement>>


    @GET("api/items")
    fun getItem(
        @HeaderMap headers: Map<String, String>,
    ): Observable<GetItemsModel>


    @POST("api/customers")
    fun addCustomers(
        @HeaderMap headers: Map<String, String>,
        @Body body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>


    @GET("api/customers")
    fun getCustomers(
        @HeaderMap headers: Map<String, String>,
    ): Observable<CustomerModel>

}