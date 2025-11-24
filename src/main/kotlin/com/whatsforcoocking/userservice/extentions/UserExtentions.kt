package com.whatsforcoocking.userservice.extentions

import com.whatsforcoocking.userservice.model.User
import com.whatsforcoocking.userservice.rest.dto.UserResponse

fun User.toResponse() = UserResponse(
    id = requireNotNull(id) { "User must have ID" },
    name = name,
    email = email
)