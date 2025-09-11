package com.fresh.coding.thesifyapi.entities

import jakarta.persistence.*

@Entity
@Table(
    name = "tokens",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["value"])
    ]
)
data class Token(
    @Column(nullable = false, unique = true)
    var value: String = "",

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User
) : BaseEntity()
