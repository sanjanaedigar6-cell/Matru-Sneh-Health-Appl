package com.example.matrusnehapp.components

import android.content.Context
import android.widget.Button
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.Theme

object AppButton {
    fun primary(context: Context, title: String, onClick: () -> Unit): Button {
        return Button(context).apply {
            text = title
            textSize = 17f
            isAllCaps = false
            setTextColor(android.graphics.Color.WHITE)
            background = Theme.rounded(AppColors.Rose, dp(context, 16))
            setOnClickListener { onClick() }
        }
    }

    fun secondary(context: Context, title: String, onClick: () -> Unit): Button {
        return Button(context).apply {
            text = title
            textSize = 16f
            isAllCaps = false
            setTextColor(AppColors.Rose)
            background = Theme.rounded(AppColors.PaleRose, dp(context, 16))
            setOnClickListener { onClick() }
        }
    }

    private fun dp(context: Context, value: Int): Int {
        return (value * context.resources.displayMetrics.density).toInt()
    }
}
