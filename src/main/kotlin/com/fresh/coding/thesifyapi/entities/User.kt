package com.fresh.coding.thesifyapi.entities

import com.fresh.coding.thesifyapi.enums.Role
import jakarta.persistence.*

@Entity
@Table(name = "users")
data class User(
    @Column(nullable = false, unique = true)
    var username: String = "",

    @Column(nullable = false)
    var password: String = "",

    @Column(nullable = false, unique = true)
    var email: String = "",

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: Role = Role.STUDENT,

    @Column(nullable = true)
    var token: String? = null
) : BaseEntity()
