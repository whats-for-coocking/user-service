package com.whatsforcoocking.userservice.repository

import com.whatsforcoocking.userservice.model.OutboxEvent
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface OutboxRepository : JpaRepository<OutboxEvent, UUID> {

    fun findFirst100ByProcessedFalse(): List<OutboxEvent>
}