package com.ezpass.expressway.helper

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

fun prepareImagePart(
    context: Context,
    uri: Uri
): MultipartBody.Part {

    val inputStream = context.contentResolver.openInputStream(uri)!!
    val file = File(context.cacheDir, "item_${System.currentTimeMillis()}.jpg")

    file.outputStream().use {
        inputStream.copyTo(it)
    }

    val requestFile =
        file.asRequestBody("image/*".toMediaType())

    return MultipartBody.Part.createFormData(
        "image",
        file.name,
        requestFile
    )
}
