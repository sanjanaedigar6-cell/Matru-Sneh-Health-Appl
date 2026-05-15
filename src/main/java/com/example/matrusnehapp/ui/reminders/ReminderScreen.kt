package com.example.matrusnehapp.ui.reminders

import android.app.DatePickerDialog
import android.content.Context
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.example.matrusnehapp.components.AppButton
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.worker.ReminderWorker
import java.util.Calendar

object ReminderScreen {
    fun create(context: Context, repository: HealthRepository, refresh: () -> Unit): LinearLayout {
        return screen(context).apply {
            title(context, "Check-up Reminder", "Save the next scan or vaccination visit")
            addView(AppCard.create(context, "Next appointment", repository.nextCheckupLabel()))
            addView(AppCard.spacer(context, 12))
            addView(AppButton.primary(context, "Choose date") {
                pickDate(context, repository, refresh)
            }, LinearLayout.LayoutParams(match, dp(context, 56)))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Countdown", repository.countdownText(), AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Notification", "A local reminder is scheduled when a future date is saved."))
        }
    }

    private fun pickDate(context: Context, repository: HealthRepository, refresh: () -> Unit) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            context,
            { _, year, month, day ->
                calendar.set(year, month, day, 9, 0, 0)
                repository.saveCheckupDate(calendar.timeInMillis)
                ReminderWorker.schedule(context, calendar.timeInMillis)
                Toast.makeText(context, "Reminder saved", Toast.LENGTH_SHORT).show()
                refresh()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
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
