package com.fresh.coding.thesifyapi.extensions

import com.fresh.coding.thesifyapi.dtos.users.UserRequest
import com.fresh.coding.thesifyapi.dtos.users.UserResponse
import com.fresh.coding.thesifyapi.entities.User


fun UserRequest.toEntity(): User {
    return User(
        username = this.username,
        password = this.password,
        email = this.email
    )
}

fun User.toResponse(): UserResponse {
    return UserResponse(
        id = this.id!!,
        username = this.username,
        email = this.email,
        createdAt = this.createdAt!!,
        updatedAt = this.updatedAt!!
    )
}

fun List<User>.toResponseList(): List<UserResponse> {
    return this.map { it.toResponse() }
}