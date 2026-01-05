package com.ezpass.expressway.api.network

import android.app.Activity
import android.content.Intent
import android.os.NetworkOnMainThreadException
import android.util.Log
import android.view.LayoutInflater
import com.ezpass.expressway.R
import com.ezpass.expressway.api.model.ApiResWrapper
import com.ezpass.expressway.api.manager.ApiManager
import com.ezpass.expressway.base.BaseActivity
import com.ezpass.expressway.databinding.CustomDialogBinding
import com.ezpass.expressway.helper.Constant
import com.ezpass.expressway.helper.Constants
import com.ezpass.expressway.helper.SharedPreferenceUtil
import com.ezpass.expressway.ui.LoginActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException
import java.util.concurrent.TimeoutException

abstract class CallBackWrapper(e: Throwable, var codesToPass: ArrayList<Int>) {
    init {
        when (e) {
            is TimeoutException -> onCallbackWrapper(
                ApiManager.NetworkErrorStatus.ON_TIMEOUT,
                BaseActivity.mActivity[0].getString(R.string.we_sorry_your_connenion_time_out)
            )
            is IOException ->  onCallbackWrapper(
                ApiManager.NetworkErrorStatus.ON_UNKNOWN_ERROR,
                BaseActivity.mActivity[0].getString(R.string.please_try_again)
            )
            is NetworkOnMainThreadException -> onCallbackWrapper (
                ApiManager.NetworkErrorStatus.ON_UNKNOWN_ERROR,
                BaseActivity.mActivity[0].getString(R.string.please_try_again)
            )
            is HttpException -> {
                Log.d("Logger", "" + e.code())
                when (e.code()) {
                    504 -> onCallbackWrapper(
                        ApiManager.NetworkErrorStatus.ON_TIMEOUT,
                        BaseActivity.mActivity[0].getString(R.string.gateway_timeout)
                    )
                    500 -> onCallbackWrapper(
                        ApiManager.NetworkErrorStatus.SERVER_ERROR,
                        BaseActivity.mActivity[0].getString(R.string.server_error)
                    )
                    522 -> onCallbackWrapper(
                        ApiManager.NetworkErrorStatus.SERVER_ERROR,
                        BaseActivity.mActivity[0].getString(R.string.server_error)
                    )
                    else -> {
                        val responseBody = getModel(e.response()?.errorBody())
                        if (responseBody.message == "Unauthenticated.") {
                            popupSessionExpiredActivity(BaseActivity.mActivity[0], BaseActivity.mActivity[0].getString(R.string.title_session_expire))
                        } else {
                            if (responseBody.error_code == 1000) {
                                if (responseBody.message.isNullOrEmpty()) {
                                    onCallbackWrapper(ApiManager.NetworkErrorStatus.NO_BALANCE,  BaseActivity.mActivity[0].getString(R.string.We_are_encountering_a_technical_issue))
                                }
                                onCallbackWrapper(ApiManager.NetworkErrorStatus.NO_BALANCE, responseBody.message)
                            } else {
                                if (responseBody.message.isNullOrEmpty()) {
                                    onCallbackWrapper(ApiManager.NetworkErrorStatus.ON_ERROR,  BaseActivity.mActivity[0].getString(R.string.We_are_encountering_a_technical_issue))
                                }
                                onCallbackWrapper(ApiManager.NetworkErrorStatus.ON_ERROR,  responseBody.message)
                            }
                        }
                    }
                }
            }
            else -> {
                var responseBody = e.message.toString()
                if(responseBody.isNullOrEmpty()){
                    responseBody = BaseActivity.mActivity[0].getString(R.string.We_are_encountering_a_technical_issue)
                }
                onCallbackWrapper(ApiManager.NetworkErrorStatus.ON_ERROR, responseBody)
            }
        }
    }

    protected abstract fun onCallbackWrapper(status: ApiManager.NetworkErrorStatus, data: String)

    private fun getModel(responseBody: ResponseBody?): ApiResWrapper<String> {
        return try {
            val json: String? = responseBody?.string()
            val jsonObject = JSONObject(json!!)

            val message = if (jsonObject.has("message")) jsonObject.getString("message") else null
            val msg = if (jsonObject.has("msg")) jsonObject.getString("msg") else null
            val errorCode = if (jsonObject.has("error_code")) jsonObject.getInt("error_code") else 0

            return ApiResWrapper(errorCode,message ?: msg ?: "" ,message ?: msg ?: "",false,"", errorCode)
        } catch (e: Exception) {
            e.printStackTrace()
            ApiResWrapper(code = null, message =  "", msg = "",false,"",0)
        }
    }

    private fun popupSessionExpiredActivity(context: Activity, message: String) {
        val binding = CustomDialogBinding.inflate(LayoutInflater.from(context))
        binding.dialogTitle.text = message
        binding.dialogMessage.text = context.getString(R.string.session_expire)
        val dialog = MaterialAlertDialogBuilder(context, R.style.MaterialAlertDialog_rounded)
            .setView(binding.root)
            .setPositiveButton(context.getString(R.string.login)) { _, _ ->
                Constant.setUser(null)
                SharedPreferenceUtil().removeFromSp(Constants.SharedPreferenceKey.token)
                val intent = Intent(context, LoginActivity::class.java)
                intent.putExtra("isExpire","expire")
                context.startActivity(intent)
            }.create()
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        dialog.show()
    }
}