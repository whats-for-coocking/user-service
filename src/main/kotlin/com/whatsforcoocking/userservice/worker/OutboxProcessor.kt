package com.whatsforcoocking.userservice.worker

import com.whatsforcoocking.userservice.repository.OutboxRepository
import com.whatsforcoocking.userservice.service.KafkaProducerService
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class OutboxProcessor(
    private val kafkaProducerService: KafkaProducerService,
    private val outboxRepository: OutboxRepository
) {

   private val logger = LoggerFactory.getLogger(OutboxProcessor::class.java)

    @Scheduled(fixedDelay = 30000)
    fun process(){
        val events = outboxRepository.findFirst100ByProcessedFalse()

        if (events.isEmpty()) return

        for (event in events) {
            try {
                kafkaProducerService.sendUserCreatedEvent(event)
                event.processed = true
                outboxRepository.save(event)
            } catch (e: Exception) {
                logger.error("Failed to process outbox event: {}", event.id, e)
            }
        }
        logger.info("[OutboxProcessor] processed {} events", events.size)
    }
}