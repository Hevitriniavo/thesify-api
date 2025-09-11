package com.fresh.coding.thesifyapi.dtos.users

import java.time.Instant

data class UserResponse(
    var id: Long,
    var username: String,
    var email: String,
    var createdAt: Instant,
    var updatedAt: Instant
)