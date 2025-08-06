package com.learn.androidhistoryechoes.model

import kotlinx.serialization.Serializable

@Serializable
data class HistoryEchos(
    val code: Int,
    val `data`: List<Data>,
    val message: String,
    val request_id: String,
    val success: Boolean,
    val time: Int,
    val usage: Int
)