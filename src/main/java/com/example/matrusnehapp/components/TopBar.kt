package com.example.matrusnehapp.components

import android.content.Context
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.theme.Theme
import com.example.matrusnehapp.utils.Constants

object TopBar {
    fun create(context: Context): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(context, 20), dp(context, 18), dp(context, 20), dp(context, 14))
            background = Theme.rounded(AppColors.Rose, 0)
            addView(TextView(context).apply {
                text = Constants.APP_NAME
                textSize = 27f
                typeface = AppType.Title
                setTextColor(Color.WHITE)
            })
            addView(TextView(context).apply {
                text = "Pocket pregnancy guide | \u0c97\u0cb0\u0ccd\u0cad\u0cbf\u0ca3\u0cbf \u0c86\u0cb0\u0cc8\u0c95\u0cc6"
                textSize = 14f
                setTextColor(Color.parseColor("#FFE9F1"))
            })
        }
    }

    private fun dp(context: Context, value: Int): Int {
        return (value * context.resources.displayMetrics.density).toInt()
    }
}
