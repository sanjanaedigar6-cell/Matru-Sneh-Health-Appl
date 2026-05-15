package com.example.matrusnehapp.ui.kickcounter

import android.content.Context
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.example.matrusnehapp.components.AppButton
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType

object KickCounterScreen {
    private var lastTap = 0L

    fun create(context: Context, repository: HealthRepository): LinearLayout {
        return screen(context).apply {
            title(context, "Kick Counter", "Tap once for each baby movement")
            val counter = TextView(context).apply {
                text = repository.todayKickCount().toString()
                textSize = 68f
                typeface = AppType.Title
                setTextColor(AppColors.Rose)
                gravity = Gravity.CENTER
            }
            addView(counter, LinearLayout.LayoutParams(match, dp(context, 96)))
            addView(AppButton.primary(context, "Tap Baby Kick") {
                val now = System.currentTimeMillis()
                if (now - lastTap < 900) {
                    Toast.makeText(context, "Wait a moment to avoid double counting", Toast.LENGTH_SHORT).show()
                    return@primary
                }
                lastTap = now
                counter.text = repository.addKick(now).toString()
            }, LinearLayout.LayoutParams(match, dp(context, 104)))
            addView(AppCard.spacer(context, 14))
            addView(AppCard.create(context, "Last recorded movement", repository.lastKickLabel()))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Safety note", "If movements feel much lower than usual, rest on your left side and contact the nearest health centre.", AppColors.Warning))
            addView(AppCard.spacer(context, 12))
            addView(AppButton.secondary(context, "Reset today's count") {
                repository.resetKicks()
                counter.text = "0"
            }, LinearLayout.LayoutParams(match, dp(context, 54)))
        }
    }

    private fun LinearLayout.title(context: Context, main: String, sub: String) {
        addView(TextView(context).apply { text = main; textSize = 25f; typeface = AppType.Title; setTextColor(AppColors.Text) })
        addView(TextView(context).apply { text = sub; textSize = 14f; setTextColor(AppColors.Muted) })
        addView(AppCard.spacer(context, 16))
    }

    private fun screen(context: Context) = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(context, 16), dp(context, 16), dp(context, 16), dp(context, 18)) }
    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
    private val match = LinearLayout.LayoutParams.MATCH_PARENT
}
