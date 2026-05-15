package com.example.matrusnehapp.ui.profile

import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType

object ProfileScreen {
    fun create(context: Context, repository: HealthRepository): LinearLayout {
        return screen(context).apply {
            title(context, "Profile", "Mother and pregnancy details")
            addView(AppCard.create(context, "Pregnancy week", "Week ${repository.pregnancyWeek()}"))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Primary users", "Pregnant women, rural mothers, ASHA workers, and healthcare workers.", AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Offline mode", "Prototype data is stored locally on the phone."))
        }
    }

    private fun LinearLayout.title(context: Context, main: String, sub: String) {
        addView(TextView(context).apply { text = main; textSize = 25f; typeface = AppType.Title; setTextColor(AppColors.Text) })
        addView(TextView(context).apply { text = sub; textSize = 14f; setTextColor(AppColors.Muted) })
        addView(AppCard.spacer(context, 16))
    }

    private fun screen(context: Context) = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(context, 16), dp(context, 16), dp(context, 16), dp(context, 18)) }
    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
}
