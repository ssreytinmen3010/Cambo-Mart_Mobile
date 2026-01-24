package com.ezpass.expressway.helper

import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.ezpass.expressway.R
import com.ezpass.expressway.databinding.CustomDialogBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MessageUtils {
    companion object {
        fun createRoundedAlertDialog(
            context: Context,
            title: String? = null,
            message: String? = null,
            positiveText: String? = null,
            oneButton: Boolean = false,
            onClickListener: OnClickListener? = null
        ): Dialog {
            val binding = CustomDialogBinding.inflate(LayoutInflater.from(context))
            binding.apply {
                dialogTitle.apply {
                    visibility = if (title.isNullOrEmpty()) View.GONE else View.VISIBLE
                    text = title
                }
                dialogMessage.apply {
                    visibility = if (message.isNullOrEmpty()) View.GONE else View.VISIBLE
                    text = message
                }
            }

            val dialogBuilder = MaterialAlertDialogBuilder(context, R.style.MaterialAlertDialog_rounded)
                .setView(binding.root)
                .setCancelable(false)

            if (oneButton) {
                dialogBuilder.setPositiveButton(positiveText ?: context.getString(R.string.ok)) { dialogInterface, _ ->
                    onClickListener?.onConfirm(dialogInterface as Dialog)
                }
            } else {
                dialogBuilder
                    .setPositiveButton(positiveText ?: context.getString(R.string.ok)) { dialogInterface, _ ->
                        onClickListener?.onConfirm(dialogInterface as Dialog)
                    }
                    .setNegativeButton(context.getString(R.string.cancel)) { dialogInterface, _ ->
                        onClickListener?.onCancel(dialogInterface as Dialog)
                    }
            }

            val dialog = dialogBuilder.create()
            dialog.setOnShowListener {
                dialog.getButton(Dialog.BUTTON_POSITIVE)?.setTextColor(
                    context.getColor(R.color.red_btn)
                )
                dialog.getButton(Dialog.BUTTON_NEGATIVE)?.setTextColor(
                    context.getColor(R.color.black)
                )
            }
            return dialog
        }

        interface OnClickListener {
            fun onCancel(alertDialog: Dialog)
            fun onConfirm(alertDialog: Dialog)
        }
    }
}