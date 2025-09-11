package com.fresh.coding.thesifyapi.services.auth

import com.fresh.coding.thesifyapi.dtos.auth.AuthenticationRequest
import com.fresh.coding.thesifyapi.dtos.auth.AuthenticationResponse

interface AuthenticationService {
    fun authentication(authenticationRequest: AuthenticationRequest): AuthenticationResponse
    fun refreshAccessToken(refreshToken: String): String?
    fun logout(authHeader: String?)
    fun logoutAllForCurrentUser(authHeader: String?)
}