package com.example.matrusnehapp.ui.danger

import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.theme.Theme

object DangerSignsScreen {
    fun create(context: Context, repository: HealthRepository): LinearLayout {
        return screen(context).apply {
            title(context, "Danger Sign Alert", "Immediate action for serious symptoms")
            listOf("Severe headache", "Swelling", "Heavy bleeding", "Blurred vision", "Reduced baby movement").forEach { symptom ->
                addView(Button(context).apply {
                    text = symptom
                    textSize = 17f
                    isAllCaps = false
                    setTextColor(Color.WHITE)
                    background = Theme.rounded(AppColors.Danger, dp(context, 14))
                    setOnClickListener {
                        repository.saveDangerSign(symptom)
                        AlertDialog.Builder(context)
                            .setTitle("Red alert: $symptom")
                            .setMessage("Contact an ASHA worker, doctor, or nearest hospital immediately. Keep the mother's health card ready.")
                            .setPositiveButton("I understand", null)
                            .show()
                    }
                }, LinearLayout.LayoutParams(match, dp(context, 58)).apply { setMargins(0, 0, 0, dp(context, 10)) })
            }
            addView(AppCard.create(context, "Emergency guidance", "Do not wait if any danger sign appears. Call family support and visit the nearest health centre immediately.", AppColors.Warning))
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
