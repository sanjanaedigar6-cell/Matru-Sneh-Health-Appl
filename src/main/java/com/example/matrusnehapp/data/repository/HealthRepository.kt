package com.example.matrusnehapp.data.repository

import android.content.Context
import com.example.matrusnehapp.data.local.AppDatabase
import com.example.matrusnehapp.data.local.entity.GenAiTip
import com.example.matrusnehapp.data.local.entity.NutritionLog
import com.example.matrusnehapp.utils.Constants
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HealthRepository(context: Context) {
    private val dao = AppDatabase.getInstance(context).healthDao
    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

    fun pregnancyWeek(): Int = dao.pregnancyWeek()
    fun savePregnancyWeek(week: Int) = dao.savePregnancyWeek(week)
    fun todayKickCount(): Int = dao.todayKickCount()
    fun addKick(now: Long): Int = dao.addKick(now)
    fun resetKicks() = dao.resetKicks()
    fun lastKickLabel(): String = dao.lastKickTime().takeIf { it > 0 }?.let { timeFormat.format(Date(it)) } ?: "No kick recorded today"
    fun checkupDate(): Long = dao.checkupDate()
    fun saveCheckupDate(dateMillis: Long) = dao.saveCheckupDate(dateMillis)
    fun nextCheckupLabel(): String = checkupDate().takeIf { it > 0 }?.let { dateFormat.format(Date(it)) } ?: "Not set"
    fun nutritionLog(): NutritionLog = dao.nutritionLog()
    fun setFood(name: String, checked: Boolean) = dao.setFood(name, checked)
    fun saveDangerSign(symptom: String) = dao.saveDangerSign(symptom)

    fun nutritionPercent(): Int {
        val log = nutritionLog()
        val complete = listOf(log.ragi, log.greens, log.pulses, log.milk, log.fruits).count { it }
        return complete * 100 / 5
    }

    fun countdownText(): String {
        val date = checkupDate()
        if (date == 0L) return "Choose a date to start the countdown"
        val days = ((date - System.currentTimeMillis()) / Constants.DAY_MILLIS).toInt()
        return when {
            days < 0 -> "Appointment date has passed"
            days == 0 -> "Appointment is today"
            days == 1 -> "1 day remaining"
            else -> "$days days remaining"
        }
    }

    fun weeklyTip(): GenAiTip {
        val week = pregnancyWeek()
        return when {
            week < 13 -> GenAiTip(
                week,
                "Eat small frequent meals, drink safe water, and attend the early pregnancy check-up.",
                "\u0caa\u0ccd\u0cb0\u0ca4\u0cbf \u0ca6\u0cbf\u0ca8 \u0caa\u0ccc\u0cb7\u0ccd\u0c9f\u0cbf\u0c95 \u0c86\u0cb9\u0cbe\u0cb0 \u0cb8\u0cc7\u0cb5\u0cbf\u0cb8\u0cbf."
            )
            week < 28 -> GenAiTip(
                week,
                "Track baby movement, eat iron-rich foods, and take prescribed tablets.",
                "\u0cb8\u0cbe\u0c95\u0cb7\u0ccd\u0c9f\u0cc1 \u0ca8\u0cc0\u0cb0\u0cc1 \u0c95\u0cc1\u0ca1\u0cbf\u0caf\u0cbf\u0cb0\u0cbf \u0cae\u0ca4\u0ccd\u0ca4\u0cc1 \u0ca4\u0caa\u0cbe\u0cb8\u0ca3\u0cc6\u0c97\u0cc6 \u0cb9\u0ccb\u0c97\u0cbf."
            )
            else -> GenAiTip(
                week,
                "Keep the hospital bag ready, watch danger signs, and count baby movements every day.",
                "\u0cae\u0c97\u0cc1\u0cb5\u0cbf\u0ca8 \u0c9a\u0cb2\u0ca8\u0cc6 \u0c95\u0ca1\u0cbf\u0cae\u0cc6\u0caf\u0cbe\u0ca6\u0cb0\u0cc6 \u0ca4\u0c95\u0ccd\u0cb7\u0ca3 \u0c86\u0cb0\u0ccb\u0c97\u0ccd\u0caf \u0c95\u0cc7\u0c82\u0ca6\u0ccd\u0cb0\u0c95\u0ccd\u0c95\u0cc6 \u0cb9\u0ccb\u0c97\u0cbf."
            )
        }
    }
}
