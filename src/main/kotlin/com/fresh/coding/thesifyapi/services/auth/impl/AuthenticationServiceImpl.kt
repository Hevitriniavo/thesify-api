package com.fresh.coding.thesifyapi.services.auth.impl

import com.fresh.coding.thesifyapi.configs.JwtProperties
import com.fresh.coding.thesifyapi.dtos.auth.AuthenticationRequest
import com.fresh.coding.thesifyapi.dtos.auth.AuthenticationResponse
import com.fresh.coding.thesifyapi.entities.User
import com.fresh.coding.thesifyapi.services.auth.AuthenticationService
import com.fresh.coding.thesifyapi.utils.CustomUserDetailsService
import com.fresh.coding.thesifyapi.utils.TokenService
import jakarta.transaction.Transactional
import org.springframework.http.HttpStatus
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.util.*


@Service
class AuthenticationServiceImpl(
    private val authManager: AuthenticationManager,
    private val userDetailsService: CustomUserDetailsService,
    private val tokenService: TokenService,
    private val jwtProperties: JwtProperties
) : AuthenticationService {

    override fun authentication(authenticationRequest: AuthenticationRequest): AuthenticationResponse {
        authManager.authenticate(
            UsernamePasswordAuthenticationToken(
                authenticationRequest.email,
                authenticationRequest.password
            )
        )

        val user = userDetailsService.loadUserByUsername(authenticationRequest.email)

        val accessToken = createAccessToken(user)
        val refreshToken = createRefreshToken(user)

        tokenService.save(refreshToken, user.username)

        return AuthenticationResponse(
            accessToken = accessToken,
            refreshToken = refreshToken
        )
    }

    override fun refreshAccessToken(refreshToken: String): String? {
        val extractedEmail = tokenService.extractEmail(refreshToken)

        return extractedEmail?.let { email ->
            val currentUserDetails = userDetailsService.loadUserByUsername(email)
            val refreshTokenUserDetails = tokenService.findUserDetailsByToken(refreshToken)

            if (!tokenService.isExpired(refreshToken) && refreshTokenUserDetails?.email == currentUserDetails.username)
                createAccessToken(currentUserDetails)
            else
                null
        }
    }

    @Transactional
    override fun logoutAllForCurrentUser(authHeader: String?) {
        val token = authHeader?.removePrefix("Bearer ")?.trim()
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authorization header missing")

        val email = tokenService.extractEmail(token)
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token")

        val user = userDetailsService.loadUserByUsername(email) as? User
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found")

        tokenService.revokeAllTokensForUser(user)
        clearSecurityContext()
    }

    override fun logout(authHeader: String?) {
        val accessToken = authHeader?.removePrefix("Bearer ")?.trim()
            ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authorization header missing")
        tokenService.revokeToken(accessToken)
        clearSecurityContext()
    }

    fun clearSecurityContext() {
        SecurityContextHolder.clearContext()
    }

    private fun createAccessToken(user: UserDetails) = tokenService.generate(
        userDetails = user,
        expirationDate = getAccessTokenExpiration()
    )

    private fun createRefreshToken(user: UserDetails) = tokenService.generate(
        userDetails = user,
        expirationDate = getRefreshTokenExpiration()
    )

    private fun getAccessTokenExpiration(): Date =
        Date(System.currentTimeMillis() + jwtProperties.accessTokenExpiration)

    private fun getRefreshTokenExpiration(): Date =
        Date(System.currentTimeMillis() + jwtProperties.refreshTokenExpiration)
}