package com.example.dailytips

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Tip(
    val day: Int,
    @StringRes val title: Int,
    @StringRes val shortDescription: Int,
    @StringRes val longDescription: Int,
    @DrawableRes val image: Int,
)
