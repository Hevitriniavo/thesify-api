package com.fresh.coding.thesifyapi.services.users.impl

import com.fresh.coding.thesifyapi.dtos.users.UserRequest
import com.fresh.coding.thesifyapi.dtos.users.UserResponse
import com.fresh.coding.thesifyapi.exceptions.UserAlreadyExistsException
import com.fresh.coding.thesifyapi.extensions.toEntity
import com.fresh.coding.thesifyapi.extensions.toResponse
import com.fresh.coding.thesifyapi.repositories.UserRepository
import com.fresh.coding.thesifyapi.services.users.UserMutateService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserMutateServiceImpl(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : UserMutateService {

    @Transactional
    override fun create(userRequest: UserRequest): UserResponse {
        if (userRepository.existsByUsername(userRequest.username)) {
            throw UserAlreadyExistsException("Username '${userRequest.username}' already exists")
        }

        if (userRepository.existsByEmail(userRequest.email)) {
            throw UserAlreadyExistsException("Email '${userRequest.email}' already exists")
        }

        val encodedPassword = passwordEncoder.encode(userRequest.password)
        val userEntity = userRequest.toEntity()
        val savedUser = userRepository.save(userEntity.copy(password = encodedPassword))

        return savedUser.toResponse()
    }

}
