package com.example.slideshowlist
import androidx.annotation.DrawableRes

data class SlideItem(
    @DrawableRes val imageRes: Int,
    val title: String,
    val description: String
)
