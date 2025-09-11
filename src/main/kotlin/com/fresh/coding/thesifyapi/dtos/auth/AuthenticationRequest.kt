package com.fresh.coding.thesifyapi.dtos.auth

data class AuthenticationRequest(
    val email: String,
    val password: String,
)