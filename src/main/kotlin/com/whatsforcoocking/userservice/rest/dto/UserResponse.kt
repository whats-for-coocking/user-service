package com.whatsforcoocking.userservice.rest.dto

import java.util.UUID

data class UserResponse (

    val id: UUID,
    val name: String,
    val email: String
)