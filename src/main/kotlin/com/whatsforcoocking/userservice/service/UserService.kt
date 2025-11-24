package com.whatsforcoocking.userservice.service

import com.whatsforcoocking.userservice.extentions.isValidEmail
import com.whatsforcoocking.userservice.extentions.toResponse
import com.whatsforcoocking.userservice.model.User
import com.whatsforcoocking.userservice.repository.UserRepository
import com.whatsforcoocking.userservice.rest.dto.CreateUserRequest
import com.whatsforcoocking.userservice.rest.dto.UserResponse
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserService (
    private val userRepository: UserRepository,
    private val outboxService: OutboxService
) {

    @Transactional
    fun createUser(userRequest: CreateUserRequest) : UserResponse{
        validUser(userRequest)
        val user = User.create(name = userRequest.name, email = userRequest.email)
        val savedUser = userRepository.save(user)
        outboxService.saveEvent("create", mapOf(
            "id" to user.id,
            "name" to user.name,
            "email" to user.email,
            "createdAt" to user.createdAt))

        return savedUser.toResponse()
    }

    fun validUser(user: CreateUserRequest){
        require(user.name.isNotBlank())
        require(user.email.isValidEmail())

        if (userRepository.existsByEmail(user.email))
            throw IllegalArgumentException("User with email ${user.email} already exists")
    }

    fun getUserById(id: UUID) : UserResponse{
        val user = userRepository.findById(id)
            .orElseThrow { NoSuchElementException("User with id $id not found") }

        return user.toResponse()
    }

    fun getUserByEmail(email: String) : UserResponse{
        val user = userRepository.findByEmail(email)
            ?: throw NoSuchElementException("User with email $email not found")

        return user.toResponse()
    }
}