package com.example.matrusnehapp.ui.onboarding

import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppButton
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType

object OnboardingScreen {
    fun create(context: Context, onDone: () -> Unit): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(context, 16), dp(context, 16), dp(context, 16), dp(context, 16))
            addView(TextView(context).apply {
                text = "Simple care tools for mothers"
                textSize = 25f
                typeface = AppType.Title
                setTextColor(AppColors.Text)
            })
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Track", "Count baby kicks and nutrition habits every day."))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Remember", "Save check-up dates and get local reminders.", AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Act fast", "Danger signs show urgent guidance immediately.", AppColors.Warning))
            addView(AppCard.spacer(context, 18))
            addView(AppButton.primary(context, "Continue") { onDone() }, LinearLayout.LayoutParams(match, dp(context, 56)))
        }
    }

    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
    private val match = LinearLayout.LayoutParams.MATCH_PARENT
}
