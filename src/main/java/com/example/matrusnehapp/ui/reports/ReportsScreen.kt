package com.example.matrusnehapp.ui.reports

import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType

object ReportsScreen {
    fun create(context: Context, repository: HealthRepository): LinearLayout {
        return screen(context).apply {
            title(context, "Reports", "Prototype health summary")
            addView(AppCard.create(context, "Kick count", "${repository.todayKickCount()} movements recorded today"))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Nutrition", "${repository.nutritionPercent()}% completed today", AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Next check-up", repository.nextCheckupLabel()))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Note", "In the final version this screen can export records for ASHA workers."))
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
