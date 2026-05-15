package com.example.matrusnehapp.theme

import android.graphics.drawable.GradientDrawable
import android.view.View

object Theme {
    fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }
    }

    fun elevate(view: View) {
        view.elevation = 2f
    }
}
