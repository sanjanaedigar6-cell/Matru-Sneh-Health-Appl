package com.example.matrusnehapp

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import com.example.matrusnehapp.components.TopBar
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.navigation.AppNavigation
import com.example.matrusnehapp.navigation.Routes
import com.example.matrusnehapp.theme.AppColors
import com.example.matrusnehapp.theme.Theme
import com.example.matrusnehapp.utils.Constants

class MainActivity : android.app.Activity() {
    private lateinit var navigation: AppNavigation
    private lateinit var navBar: LinearLayout

    private val bottomRoutes = listOf(
        Routes.Home,
        Routes.KickCounter,
        Routes.Nutrition,
        Routes.Reminders,
        Routes.DangerSigns,
        Routes.Reports,
        Routes.Profile
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()
        requestNotificationPermission()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(AppColors.Cream)
        }
        root.addView(TopBar.create(this))

        val scrollView = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scrollView.addView(content)
        root.addView(scrollView, LinearLayout.LayoutParams(match, 0, 1f))

        val navScroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            setBackgroundColor(Color.WHITE)
        }
        navBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        navScroll.addView(navBar)
        root.addView(navScroll, LinearLayout.LayoutParams(match, dp(72)))
        setContentView(root)

        navigation = AppNavigation(this, content, HealthRepository(this)) { selected ->
            renderBottomNavigation(selected)
        }
        navigation.navigate(Routes.Home)
    }

    private fun renderBottomNavigation(selected: Routes) {
        navBar.removeAllViews()
        bottomRoutes.forEach { route ->
            val active = route == selected
            navBar.addView(Button(this).apply {
                text = route.label
                textSize = 12f
                isAllCaps = false
                minHeight = 0
                minWidth = 0
                setPadding(dp(8), 0, dp(8), 0)
                setTextColor(if (active) Color.WHITE else AppColors.Muted)
                background = Theme.rounded(if (active) AppColors.Rose else AppColors.PaleRose, dp(18))
                setOnClickListener { navigation.navigate(route) }
            }, LinearLayout.LayoutParams(dp(94), dp(48)).apply { setMargins(dp(4), 0, dp(4), 0) })
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(Constants.NOTIFICATION_CHANNEL_ID, "Check-up reminders", NotificationManager.IMPORTANCE_HIGH)
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 40)
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private companion object {
        val match = LinearLayout.LayoutParams.MATCH_PARENT
    }
}
