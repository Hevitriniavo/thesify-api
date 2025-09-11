package com.fresh.coding.thesifyapi.exceptions

import java.time.Instant

data class AppError<T>(
    val timestamp: Instant = Instant.now(),
    val status: Int,
    val error: String,
    val message: T?,
    val path: String? = null
)