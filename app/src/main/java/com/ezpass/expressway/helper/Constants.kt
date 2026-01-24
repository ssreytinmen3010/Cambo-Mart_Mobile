package com.ezpass.expressway.helper

import com.ezpass.expressway.BuildConfig

interface Constants {

    interface AppKey {
        companion object {
            const val APP_ID = "wx2236b8917aaa4418"
        }
    }

    interface ApiKey {
        companion object {
            const val ContentType = "Content-Type"
            const val Accept = "Accept"
            const val AcceptLanguage = "Accept-Language"
            const val Bearer = "Bearer"
            const val Auth = "Authorization"
            const val Timezone = "Timezone"
            const val Lang = "lang"
            const val AppType = "AppType"
            const val LANGUAGE = "language"
        }
    }

    interface ApiValue {
        companion object {
            const val APP_TYPE = "parking_customer"
            const val ContentType = "application/json"
            const val Accept = "application/json"
            const val AcceptAll = "*/*"
            const val ContentTypeMultipart = "multipart/form-data"
        }
    }

    interface SharedPreferenceKey {
        companion object {
            const val token = "token"
            const val isShowBoarding = "isShowBoarding"
            const val deviceToken = "device_token"
            const val USER_KEY = "USER_KEY"

        }
    }

    interface KEY {
        companion object {
            const val WECHAT = "WECHAT"
            const val ALIPAY = "ALIPAY"
            const val VISA = "VISA"
            const val MASTER = "MASTER"
            const val USD = "USD"
            const val KHR = "KHR"
            const val alipayID = "com.eg.android.AlipayGphone"
            const val wechatID = "com.tencent.mm"
            const val action_transfer = "transfer"
            const val KYCStatusNew = "NEW"
            const val KYCStatusWaiting = "WAITING"
            const val KYCStatusAPPROVE = "APPROVE"
            const val KYCStatusREFUSED = "REFUSED"
            const val TransferDeposit = "transfer_deposit"
            const val PAYMENT_SUCCESS = "COMPLETED"
        }
    }


    interface URL {
        companion object{
            const val BASE_URL = BuildConfig.BASE_URL
        }
    }

}