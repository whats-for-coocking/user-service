package com.whatsforcoocking.userservice.repository

import com.whatsforcoocking.userservice.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UserRepository : JpaRepository<User, UUID> {

    fun findByEmail(email: String) : User?
    fun existsByEmail(email: String) : Boolean
}