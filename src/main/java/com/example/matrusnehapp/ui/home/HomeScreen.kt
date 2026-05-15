package com.example.matrusnehapp.ui.home

import android.content.Context
import android.text.InputType
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import com.example.matrusnehapp.components.AppButton
import com.example.matrusnehapp.components.AppCard
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.navigation.Routes
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.AppType
import com.example.matrusnehapp.theme.Theme

object HomeScreen {
    fun create(context: Context, repository: HealthRepository, navigate: (Routes) -> Unit): LinearLayout {
        val week = repository.pregnancyWeek()
        return screen(context).apply {
            title(context, "Dashboard", "Daily pregnancy health summary")
            metricGrid(context, repository)
            weekEditor(context, repository, week, navigate)
            val tip = repository.weeklyTip()
            addView(AppCard.create(context, "Week ${tip.week} baby growth tip", tip.english))
            addView(AppCard.spacer(context, 12))
            addView(AppCard.create(context, "Kannada guidance", tip.kannada, AppColors.Mint))
            addView(AppCard.spacer(context, 12))
            addView(AppButton.secondary(context, "View full reports") { navigate(Routes.Reports) }, LinearLayout.LayoutParams(match, dp(context, 54)))
        }
    }

    private fun LinearLayout.metricGrid(context: Context, repository: HealthRepository) {
        addMetricRow(
            context,
            Metric("Pregnancy week", "Week ${repository.pregnancyWeek()}"),
            Metric("Today's kicks", repository.todayKickCount().toString())
        )
        addMetricRow(
            context,
            Metric("Next check-up", repository.nextCheckupLabel()),
            Metric("Nutrition", "${repository.nutritionPercent()}%")
        )
    }

    private fun LinearLayout.addMetricRow(context: Context, first: Metric, second: Metric) {
        val row = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
        row.addView(metricCard(context, first), LinearLayout.LayoutParams(0, wrap, 1f).apply { setMargins(0, 0, dp(context, 7), 0) })
        row.addView(metricCard(context, second), LinearLayout.LayoutParams(0, wrap, 1f).apply { setMargins(dp(context, 7), 0, 0, 0) })
        addView(row)
        addView(AppCard.spacer(context, 14))
    }

    private fun metricCard(context: Context, metric: Metric): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(context, 14), dp(context, 12), dp(context, 14), dp(context, 12))
            background = Theme.rounded(AppColors.Surface, dp(context, 16))
            addView(TextView(context).apply {
                text = metric.title
                textSize = 13f
                setTextColor(AppColors.Muted)
            })
            addView(TextView(context).apply {
                text = metric.value
                textSize = 20f
                typeface = AppType.Title
                setTextColor(AppColors.Text)
            })
        }
    }

    private fun LinearLayout.weekEditor(context: Context, repository: HealthRepository, week: Int, navigate: (Routes) -> Unit) {
        val row = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
        val input = EditText(context).apply {
            setText(week.toString())
            hint = "Week"
            inputType = InputType.TYPE_CLASS_NUMBER
            textSize = 18f
            background = Theme.rounded(android.graphics.Color.WHITE, dp(context, 12))
            setPadding(dp(context, 14), 0, dp(context, 14), 0)
        }
        row.addView(input, LinearLayout.LayoutParams(0, dp(context, 54), 1f))
        row.addView(AppButton.primary(context, "Save") {
            repository.savePregnancyWeek(input.text.toString().toIntOrNull() ?: week)
            navigate(Routes.Home)
        }, LinearLayout.LayoutParams(dp(context, 104), dp(context, 54)).apply { setMargins(dp(context, 10), 0, 0, 0) })
        addView(row)
        addView(AppCard.spacer(context, 14))
    }

    private fun LinearLayout.title(context: Context, main: String, sub: String) {
        addView(TextView(context).apply {
            text = main
            textSize = 25f
            typeface = AppType.Title
            setTextColor(AppColors.Text)
        })
        addView(TextView(context).apply {
            text = sub
            textSize = 14f
            setTextColor(AppColors.Muted)
        })
        addView(AppCard.spacer(context, 16))
    }

    private fun screen(context: Context) = LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(context, 16), dp(context, 16), dp(context, 16), dp(context, 18))
    }

    private data class Metric(val title: String, val value: String)
    private fun dp(context: Context, value: Int) = (value * context.resources.displayMetrics.density).toInt()
    private val match = LinearLayout.LayoutParams.MATCH_PARENT
    private val wrap = LinearLayout.LayoutParams.WRAP_CONTENT
}
