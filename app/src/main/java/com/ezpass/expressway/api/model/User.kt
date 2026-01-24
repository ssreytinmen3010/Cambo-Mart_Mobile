package com.ezpass.expressway.api.model

import com.google.gson.annotations.SerializedName

data class UserModel (

    @SerializedName("id"         ) var id        : Int?    = null,
    @SerializedName("phone"      ) var phone     : String? = null,
    @SerializedName("created_at" ) var createdAt : String? = null,
    @SerializedName("updated_at" ) var updatedAt : String? = null

)

data class LoginReponeModel (

    @SerializedName("status"  ) var status  : Boolean? = null,
    @SerializedName("message" ) var message : String?  = null,
    @SerializedName("user"    ) var user    : UserModel?    = UserModel(),
    @SerializedName("token"   ) var token   : String?  = null

)


data class RegisterModel (

    @SerializedName("status"       ) var status     : Boolean? = null,
    @SerializedName("message"      ) var message    : String?  = null,
    @SerializedName("phone"        ) var phone      : String?  = null,
    @SerializedName("otp_for_demo" ) var otpForDemo : Int?     = null

)