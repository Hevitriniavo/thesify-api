package com.fresh.coding.thesifyapi.repositories

import com.fresh.coding.thesifyapi.entities.Token
import com.fresh.coding.thesifyapi.entities.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TokenRepository : JpaRepository<Token, Long> {
    fun findByValue(value: String): Token?
    fun deleteByValue(value: String)
    fun deleteAllByUser(user: User)
}