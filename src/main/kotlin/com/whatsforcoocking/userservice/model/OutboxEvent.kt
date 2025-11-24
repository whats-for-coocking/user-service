package com.whatsforcoocking.userservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "outbox_events")
data class OutboxEvent (

    @Id
    @GeneratedValue
    var id: UUID ?= null,

    @Column(name = "event_type", nullable = false)
    var eventType: String,

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    var payload: Any? = null,

    @Column(name = "created_at", nullable = false)
    var  createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "processed")
    var processed: Boolean = false
){
    constructor() : this(null, "", "", LocalDateTime.now(), false)
}
