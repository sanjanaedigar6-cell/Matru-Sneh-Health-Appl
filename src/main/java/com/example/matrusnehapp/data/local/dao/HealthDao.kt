package com.example.matrusnehapp.data.local.dao

import android.content.SharedPreferences
import com.example.matrusnehapp.data.local.entity.DangerSign
import com.example.matrusnehapp.data.local.entity.NutritionLog
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HealthDao(private val prefs: SharedPreferences) {
    private val dayKey = SimpleDateFormat("yyyyMMdd", Locale.US)

    fun pregnancyWeek(): Int = prefs.getInt("pregnancy_week", 24)

    fun savePregnancyWeek(week: Int) {
        prefs.edit().putInt("pregnancy_week", week.coerceIn(1, 42)).apply()
    }

    fun todayKickCount(): Int = prefs.getInt(todayKey("kicks"), 0)

    fun addKick(now: Long): Int {
        val updated = todayKickCount() + 1
        prefs.edit().putInt(todayKey("kicks"), updated).putLong("last_kick", now).apply()
        return updated
    }

    fun resetKicks() {
        prefs.edit().putInt(todayKey("kicks"), 0).remove("last_kick").apply()
    }

    fun lastKickTime(): Long = prefs.getLong("last_kick", 0)

    fun saveCheckupDate(dateMillis: Long) {
        prefs.edit().putLong("checkup_date", dateMillis).apply()
    }

    fun checkupDate(): Long = prefs.getLong("checkup_date", 0)

    fun nutritionLog(): NutritionLog {
        return NutritionLog(
            ragi = prefs.getBoolean(todayKey("food_Ragi"), false),
            greens = prefs.getBoolean(todayKey("food_Greens"), false),
            pulses = prefs.getBoolean(todayKey("food_Pulses"), false),
            milk = prefs.getBoolean(todayKey("food_Milk"), false),
            fruits = prefs.getBoolean(todayKey("food_Fruits"), false)
        )
    }

    fun setFood(name: String, checked: Boolean) {
        prefs.edit().putBoolean(todayKey("food_$name"), checked).apply()
    }

    fun saveDangerSign(symptom: String): DangerSign {
        val sign = DangerSign(symptom, System.currentTimeMillis())
        prefs.edit().putString("last_danger", sign.symptom).putLong("last_danger_time", sign.timestamp).apply()
        return sign
    }

    private fun todayKey(prefix: String): String = "${prefix}_${dayKey.format(Date())}"
}
