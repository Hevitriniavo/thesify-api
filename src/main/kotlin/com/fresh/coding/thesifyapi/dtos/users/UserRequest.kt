package com.fresh.coding.thesifyapi.dtos.users

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class UserRequest(
    @field:NotBlank(message = "Username must not be blank")
    @field:Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    var username: String,

    @field:NotBlank(message = "Password must not be blank")
    @field:Size(min = 6, max = 100, message = "Password must be between 6 and 100 characters")
    var password: String,

    @field:NotBlank(message = "Email must not be blank")
    @field:Email(message = "Email should be valid")
    var email: String
)
