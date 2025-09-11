package com.fresh.coding.thesifyapi.utils

import com.fresh.coding.thesifyapi.configs.JwtProperties
import com.fresh.coding.thesifyapi.entities.Token
import com.fresh.coding.thesifyapi.entities.User
import com.fresh.coding.thesifyapi.repositories.TokenRepository
import com.fresh.coding.thesifyapi.repositories.UserRepository
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import jakarta.transaction.Transactional
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service
import java.util.*

@Service
class TokenService(
    jwtProperties: JwtProperties,
    private val tokenRepository: TokenRepository,
    private val userRepository: UserRepository
) {

    private val secretKey = Keys.hmacShaKeyFor(
        jwtProperties.key.toByteArray()
    )

    fun findUserDetailsByToken(token: String) =
        tokenRepository.findByValue(token)?.user

    @Transactional
    fun save(token: String, email: String) {
        val userEntity = userRepository.findByEmail(email)
            ?: throw UsernameNotFoundException("User not found")
        val entity = Token(value = token, user = userEntity)
        tokenRepository.save(entity)
    }

    @Transactional
    fun revokeToken(token: String) {
        tokenRepository.deleteByValue(token)
    }

    @Transactional
    fun revokeAllTokensForUser(user: User) {
        tokenRepository.deleteAllByUser(user)
    }

    fun generate(
        userDetails: UserDetails,
        expirationDate: Date,
        additionalClaims: Map<String, Any> = emptyMap()
    ): String =
        Jwts.builder()
            .claims()
            .subject(userDetails.username)
            .issuedAt(Date(System.currentTimeMillis()))
            .expiration(expirationDate)
            .add(additionalClaims)
            .and()
            .signWith(secretKey)
            .compact()

    fun isValid(token: String, userDetails: UserDetails): Boolean {
        val email = extractEmail(token)

        return userDetails.username == email && !isExpired(token)
    }

    fun extractEmail(token: String): String? =
        getAllClaims(token)
            .subject

    fun isExpired(token: String): Boolean =
        getAllClaims(token)
            .expiration
            .before(Date(System.currentTimeMillis()))

    private fun getAllClaims(token: String): Claims {
        val parser = Jwts.parser()
            .verifyWith(secretKey)
            .build()

        return parser
            .parseSignedClaims(token)
            .payload
    }
}