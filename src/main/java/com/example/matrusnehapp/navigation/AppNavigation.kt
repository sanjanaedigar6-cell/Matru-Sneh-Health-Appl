package com.example.matrusnehapp.navigation

import android.content.Context
import android.widget.LinearLayout
import com.example.matrusnehapp.data.repository.HealthRepository
import com.example.matrusnehapp.ui.danger.DangerSignsScreen
import com.example.matrusnehapp.ui.home.HomeScreen
import com.example.matrusnehapp.ui.kickcounter.KickCounterScreen
import com.example.matrusnehapp.ui.nutrition.NutritionScreen
import com.example.matrusnehapp.ui.onboarding.OnboardingScreen
import com.example.matrusnehapp.ui.profile.ProfileScreen
import com.example.matrusnehapp.ui.reminders.ReminderScreen
import com.example.matrusnehapp.ui.reports.ReportsScreen
import com.example.matrusnehapp.ui.splash.SplashScreen

class AppNavigation(
    private val context: Context,
    private val container: LinearLayout,
    private val repository: HealthRepository,
    private val refreshNav: (Routes) -> Unit
) {
    var currentRoute: Routes = Routes.Home
        private set

    fun navigate(route: Routes) {
        currentRoute = route
        refreshNav(route)
        container.removeAllViews()
        val view = when (route) {
            Routes.Splash -> SplashScreen.create(context) { navigate(Routes.Onboarding) }
            Routes.Onboarding -> OnboardingScreen.create(context) { navigate(Routes.Home) }
            Routes.Home -> HomeScreen.create(context, repository) { navigate(it) }
            Routes.KickCounter -> KickCounterScreen.create(context, repository)
            Routes.Nutrition -> NutritionScreen.create(context, repository) { navigate(Routes.Nutrition) }
            Routes.Reminders -> ReminderScreen.create(context, repository) { navigate(Routes.Reminders) }
            Routes.DangerSigns -> DangerSignsScreen.create(context, repository)
            Routes.Reports -> ReportsScreen.create(context, repository)
            Routes.Profile -> ProfileScreen.create(context, repository)
        }
        container.addView(view)
    }
}
