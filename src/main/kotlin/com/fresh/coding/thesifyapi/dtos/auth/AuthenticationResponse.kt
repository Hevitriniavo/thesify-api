package com.fresh.coding.thesifyapi.dtos.auth

data class AuthenticationResponse(
    val accessToken: String,
    val refreshToken: String,
)