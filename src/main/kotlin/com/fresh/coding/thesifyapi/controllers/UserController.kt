package com.fresh.coding.thesifyapi.controllers

import com.fresh.coding.thesifyapi.dtos.users.UserRequest
import com.fresh.coding.thesifyapi.dtos.users.UserResponse
import com.fresh.coding.thesifyapi.services.users.UserMutateService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userMutateService: UserMutateService
) {
    @PostMapping
    fun create(@Valid @RequestBody userRequest: UserRequest): UserResponse =
        userMutateService.create(userRequest)

}
