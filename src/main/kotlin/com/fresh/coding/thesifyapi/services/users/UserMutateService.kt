package com.fresh.coding.thesifyapi.services.users

import com.fresh.coding.thesifyapi.dtos.users.UserRequest
import com.fresh.coding.thesifyapi.dtos.users.UserResponse

interface UserMutateService {

    fun create(userRequest: UserRequest): UserResponse
}
