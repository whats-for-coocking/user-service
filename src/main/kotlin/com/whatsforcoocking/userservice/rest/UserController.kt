package com.whatsforcoocking.userservice.rest

import com.whatsforcoocking.userservice.rest.dto.CreateUserRequest
import com.whatsforcoocking.userservice.rest.dto.UserResponse
import com.whatsforcoocking.userservice.service.UserService
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.lang.RuntimeException
import java.util.UUID

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val userService: UserService
) {

    private val log = LoggerFactory.getLogger(javaClass)

    @Value("\${secrets.internal-secret-key}")
    lateinit var internalSecret: String

    @PostMapping
    fun createUser(@RequestBody @Valid request: CreateUserRequest,
                   @RequestHeader("X-Internal-Secret") secret: String): ResponseEntity<UserResponse>{
        log.info("Creating user with email: {}", request.email)
        validateInternalSecret(secret)
        val user = userService.createUser(request)
        log.info("User created successfully with id: {}", user.id)
        return ResponseEntity.status(HttpStatus.CREATED).body(user)
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: UUID,
                @RequestHeader("X-Internal-Secret") secret: String): ResponseEntity<UserResponse>{
        log.info("Get user : {}", id.toString())
        validateInternalSecret(secret)
        val user = userService.getUserById(id)
        return ResponseEntity.ok(user)
    }

    private fun validateInternalSecret(secret: String){
        if (secret != internalSecret)
            throw RuntimeException("Invalid internal secret")
    }
}