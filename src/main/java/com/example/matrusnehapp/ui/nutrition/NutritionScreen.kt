package com.example.matrusnehapp.ui.nutrition

import android.content.Context
import android.content.res.ColorStateList
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType

object NutritionScreen {
    private val foods = listOf(
        Food("Ragi", "\u0cb0\u0cbe\u0c97\u0cbf"),
        Food("Greens", "\u0cb8\u0cca\u0caa\u0ccd\u0caa\u0cc1"),
        Food("Pulses", "\u0cac\u0cc7\u0cb3\u0cc6"),
        Food("Milk", "\u0cb9\u0cbe\u0cb2\u0cc1"),
        Food("Fruits", "\u0cb9\u0ca3\u0ccd\u0ca3\u0cc1")
    )

    fun create(context: Context, repository: HealthRepository, refresh: () -> Unit): LinearLayout {
        val log = repository.nutritionLog()
        val checked = mapOf("Ragi" to log.ragi, "Greens" to log.greens, "Pulses" to log.pulses, "Milk" to log.milk, "Fruits" to log.fruits)
        return screen(context).apply {
            title(context, "Nutrition Tracker", "Daily checklist for simple food habits")
            foods.forEach { food ->
                addView(CheckBox(context).apply {
                    text = "${food.english}  |  ${food.kannada}"
                    textSize = 18f
                    isChecked = checked[food.english] == true
                    buttonTintList = ColorStateList.valueOf(AppColors.Rose)
                    setPadding(dp(context, 10), dp(context, 10), dp(context, 10), dp(context, 10))
                    setOnCheckedChangeListener { _, value ->
                        repository.setFood(food.english, value)
                        refresh()
                    }
                })
            }
            addView(ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal).apply {
                max = 100
                progress = repository.nutritionPercent()
                progressTintList = ColorStateList.valueOf(AppColors.Rose)
                progressBackgroundTintList = ColorStateList.valueOf(AppColors.PaleRose)
            }, LinearLayout.LayoutParams(match, dp(context, 34)))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Today's progress", "${repository.nutritionPercent()}% complete", AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Nutrition advice", "Try to complete all five foods daily when available locally."))
        }
    }

    private fun LinearLayout.title(context: Context, main: String, sub: String) {
        addView(TextView(context).apply { text = main; textSize = 25f; typeface = AppType.Title; setTextColor(AppColors.Text) })
        addView(TextView(context).apply { text = sub; textSize = 14f; setTextColor(AppColors.Muted) })
        addView(AppCard.spacer(context, 16))
    }

    private fun screen(context: Context) = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(context, 16), dp(context, 16), dp(context, 16), dp(context, 18)) }
    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
    private data class Food(val english: String, val kannada: String)
    private val match = LinearLayout.LayoutParams.MATCH_PARENT
}
