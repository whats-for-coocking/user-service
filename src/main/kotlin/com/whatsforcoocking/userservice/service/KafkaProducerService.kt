package com.whatsforcoocking.userservice.service

import com.whatsforcoocking.userservice.model.OutboxEvent
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class KafkaProducerService(
            private val kafkaTemplate: KafkaTemplate<String, Any>
) {
    private val logger = LoggerFactory.getLogger(KafkaProducerService::class.java)

    @Value("\${spring.kafka.topics.users-topic}")
    private lateinit var userCreatedTopic: String

    fun sendUserCreatedEvent(event: OutboxEvent){
        try {
            kafkaTemplate.send(userCreatedTopic, event.id.toString(), event.payload)
        } catch (ex: Exception){
            logger.error("Error sending Kafka message: ${ex.message}")
        }
    }

}