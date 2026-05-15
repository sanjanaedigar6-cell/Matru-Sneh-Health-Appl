package com.example.matrusnehapp.ui.splash

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppButton
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.utils.Constants

object SplashScreen {
    fun create(context: Context, onContinue: () -> Unit): LinearLayout {
        return screen(context).apply {
            gravity = Gravity.CENTER
            addView(TextView(context).apply {
                text = Constants.APP_NAME
                textSize = 31f
                typeface = AppType.Title
                setTextColor(AppColors.Rose)
                gravity = Gravity.CENTER
            })
            addView(TextView(context).apply {
                text = "Offline pregnancy care support"
                textSize = 16f
                setTextColor(AppColors.Muted)
                gravity = Gravity.CENTER
            })
            addView(AppCard.spacer(context, 24))
            addView(AppButton.primary(context, "Start") { onContinue() }, LinearLayout.LayoutParams(match, dp(context, 56)))
        }
    }

    private fun screen(context: Context) = LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(context, 20), dp(context, 20), dp(context, 20), dp(context, 20))
    }

    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
    private val match = LinearLayout.LayoutParams.MATCH_PARENT
}
