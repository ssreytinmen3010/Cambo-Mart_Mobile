package com.ezpass.expressway.api

import com.ezpass.expressway.api.model.ApiResWrapper
import com.google.gson.JsonElement
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.POST
import retrofit2.http.QueryMap
import rx.Observable

interface ServiceAPI {

    @POST("api/auth/login")
    fun login(
        @HeaderMap headers: Map<String, String>,
        @QueryMap body : HashMap<String, Any>
    ): Observable<ApiResWrapper<JsonElement>>

    @GET("api/parking/fetch_plate_number_types")
    fun fetchPlate(
        @HeaderMap headers: Map<String, String>,
    ): Observable<ApiResWrapper<JsonElement>>

}