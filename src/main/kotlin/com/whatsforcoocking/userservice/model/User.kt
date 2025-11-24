package com.whatsforcoocking.userservice.model

import com.whatsforcoocking.userservice.extentions.isValidEmail
import jakarta.persistence.*
import java.time.Instant
import java.util.UUID

@Entity
@Table(
    name = "users",
    indexes = [Index(name = "idx_user_email", columnList = "email", unique = true)]
)
class User {

    @Id
    @GeneratedValue
    var id: UUID ?= null
        private set

    @Column(name="name", nullable = false)
    lateinit var name: String
        private set

    @Column(name="email", nullable = false, length = 255)
    lateinit var email: String
        private set

    @Column(name="created_at", nullable = false)
    var createdAt: Instant = Instant.now()
        private set


    companion object {
        fun create(name: String, email: String): User {
            require(name.isNotBlank()) { "Name cannot be blank" }
            require(email.isValidEmail()) { "Invalid email format" }

            return User().apply {
                this.name = name
                this.email = email
            }
        }
    }

}