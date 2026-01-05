package com.ezpass.expressway.base

import android.content.Context
import androidx.lifecycle.ViewModel

open class BaseViewModel(context: Context): ViewModel() {
    var loadingDialog = LoadingDialog(context)
}