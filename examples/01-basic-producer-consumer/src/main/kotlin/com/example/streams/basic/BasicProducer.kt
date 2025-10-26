package com.example.streams.basic

import org.springframework.data.redis.connection.stream.StreamRecords
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Component
import java.time.Instant
import java.util.UUID

@Component
class BasicProducer(
    private val redisTemplate: RedisTemplate<String, String>
) {
    companion object {
        const val STREAM_NAME = "demo:basic"
    }

    fun publishMessage(payload: String): String {
        val messageId = UUID.randomUUID().toString()

        val message = mapOf(
            "id" to messageId,
            "payload" to payload,
            "timestamp" to Instant.now().toString()
        )

        val recordId = redisTemplate.opsForStream<String, Any>()
            .add(StreamRecords.newRecord()
                .ofStrings(message)
                .withStreamKey(STREAM_NAME)
            )

        println("✅ Published message: $messageId (recordId: $recordId)")
        return messageId
    }

    fun publishBatch(count: Int) {
        repeat(count) { i ->
            publishMessage("Message #$i")
            Thread.sleep(100) // Simulate realistic load
        }
    }
}
