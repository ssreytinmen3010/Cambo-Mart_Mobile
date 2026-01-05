package com.ezpass.expressway.api.model

import java.io.Serializable

data class ApiResWrapper<T>(
    val code: Int? = null,
    val message: String = "",
    val msg: String = "",
    val success: Boolean = false,
    val data: T? = null,
    val error_code : Int = 0
) : Serializable