package com.learn.androidhistoryechoes.model

import kotlinx.serialization.Serializable

@Serializable
data class Data(
    val date: String,
    val day: Int,
    val desc: String,
    val id: String,
    val month: Int,
    val monthday: String,
    val title: String,
    val year: Int
)