package com.whatsforcoocking.userservice.service


import com.fasterxml.jackson.core.JsonParseException
import com.fasterxml.jackson.databind.ObjectMapper
import com.whatsforcoocking.userservice.model.OutboxEvent
import com.whatsforcoocking.userservice.repository.OutboxRepository
import org.springframework.stereotype.Service
import java.lang.RuntimeException
import java.time.LocalDateTime
import java.util.*

@Service
class OutboxService (private val outboxRepository: OutboxRepository,
                     private val objectMapper: ObjectMapper) {

    fun saveEvent(eventType: String, payload: Any){
        val event = OutboxEvent(null, eventType, serializePayload(payload), LocalDateTime.now(), false)
        outboxRepository.save(event)
    }

    private fun serializePayload(payload: Any): String =
        try {
            objectMapper.writeValueAsString(payload)
        } catch (e: JsonParseException){
            throw RuntimeException(
                "Failed to serialize payload for event: ${payload::class.simpleName}",
                e
            )
        }
}