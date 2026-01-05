package com.ezpass.expressway.helper

import android.content.Context
import android.content.res.ColorStateList
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.ezpass.expressway.R

fun Context.showToast(text: CharSequence, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, text, duration).show()
}

fun Context.textSt(msg : Int)  = this.getString(msg)

fun Context.textColor(color: Int) : Int = ContextCompat.getColor(this, color)

fun View.backgroundTint(color : Int) {
    this.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(this.context, color))
}

fun ImageView.initImage(value : String?) {
    Glide.with(this).load(value ?: R.drawable.no_image)
        .placeholder(R.drawable.no_image)
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .into(this)
}

fun ImageView.initImage(value : String?, placeholder : Int) {
    Glide.with(this).load(value ?: R.drawable.no_image)
        .placeholder(placeholder)
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .into(this)
}