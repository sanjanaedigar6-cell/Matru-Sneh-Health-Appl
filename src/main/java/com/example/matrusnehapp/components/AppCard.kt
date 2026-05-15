package com.example.matrusnehapp.components

import android.content.Context
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.theme.Theme

object AppCard {
    fun create(context: Context, title: String, body: String, color: Int = AppColors.Surface): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(context, 16), dp(context, 14), dp(context, 16), dp(context, 14))
            background = Theme.rounded(color, dp(context, 16))
            Theme.elevate(this)
            addView(TextView(context).apply {
                text = title
                textSize = 17f
                typeface = AppType.Title
                setTextColor(AppColors.Text)
            })
            addView(TextView(context).apply {
                text = body
                textSize = 15f
                setTextColor(AppColors.Muted)
                setLineSpacing(dp(context, 2).toFloat(), 1f)
            })
        }
    }

    fun spacer(context: Context, height: Int): View {
        return View(context).apply {
            layoutParams = LinearLayout.LayoutParams(1, dp(context, height))
        }
    }

    private fun dp(context: Context, value: Int): Int {
        return (value * context.resources.displayMetrics.density).toInt()
    }
}
