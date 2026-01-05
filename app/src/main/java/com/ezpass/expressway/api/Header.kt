package com.ezpass.expressway.api

import com.ezpass.expressway.helper.Constants
import com.ezpass.expressway.helper.SharedPreferenceUtil
import java.util.TimeZone

class Header {

    companion object {
        private val defaultTimeZone = TimeZone.getDefault()
        private val rawOffset = defaultTimeZone.rawOffset
        private val hours = rawOffset / (1000 * 60 * 60)
        private val minutes = (rawOffset / (1000 * 60)) % 60
        private val gmtOffsetPatternType = when (minutes) {
            0 -> String.format("GMT%+d", hours)
            else -> String.format("GMT%+d:%02d", hours, minutes)
        }

        fun getHeader(): Map<String, String> {
            return mapOf(
                Constants.ApiKey.ContentType to Constants.ApiValue.ContentType,
                Constants.ApiKey.AppType to Constants.ApiValue.APP_TYPE,
                Constants.ApiKey.Accept to Constants.ApiValue.Accept,
                Constants.ApiKey.Timezone to gmtOffsetPatternType,
            )
        }

        fun getHeaderFromData(): Map<String, String> {
            return mapOf(
                Constants.ApiKey.ContentType to Constants.ApiValue.ContentTypeMultipart,
                Constants.ApiKey.Accept to Constants.ApiValue.AcceptAll,
                Constants.ApiKey.Auth to Constants.ApiKey.Bearer + " " + SharedPreferenceUtil().getFromSp(Constants.SharedPreferenceKey.token),)
        }

        fun getHeaderAuth(): Map<String, String> {
            return mapOf(
                Constants.ApiKey.ContentType to Constants.ApiValue.ContentType,
                Constants.ApiKey.Accept to Constants.ApiValue.Accept,
                Constants.ApiKey.Auth to Constants.ApiKey.Bearer + " " + SharedPreferenceUtil().getFromSp(Constants.SharedPreferenceKey.token),
                Constants.ApiKey.Timezone to gmtOffsetPatternType,
            )
        }

        fun getHeaderAuthOnly(): Map<String, String> {
            return mapOf(
                Constants.ApiKey.Auth to Constants.ApiKey.Bearer + " " + SharedPreferenceUtil().getFromSp(Constants.SharedPreferenceKey.token)
            )
        }

    }
}