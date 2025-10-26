package com.example.streams.basic

import org.springframework.data.redis.connection.stream.*
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Component
import java.time.Duration

@Component
class BasicConsumer(
    private val redisTemplate: RedisTemplate<String, String>
) {
    companion object {
        const val STREAM_NAME = "demo:basic"
        const val GROUP_NAME = "basic-group"
        const val CONSUMER_NAME = "consumer-1"
    }

    fun consumeMessages(batchSize: Long = 10, blockDuration: Duration = Duration.ofSeconds(5)) {
        createConsumerGroupIfNotExists()

        val messages = redisTemplate.opsForStream<String, Any>()
            .read(
                Consumer.from(GROUP_NAME, CONSUMER_NAME),
                StreamReadOptions.empty()
                    .count(batchSize)
                    .block(blockDuration),
                StreamOffset.create(STREAM_NAME, ReadOffset.lastConsumed())
            )

        if (messages.isNullOrEmpty()) {
            println("No messages to process")
            return
        }

        messages.forEach { processMessage(it) }
    }

    private fun processMessage(record: MapRecord<String, Any, Any>) {
        val messageId = record.id.value
        val data = record.value

        println("📨 Processing message: $messageId")
        println("   Data: $data")

        // Simulate processing
        Thread.sleep(50)

        // Acknowledge the message
        redisTemplate.opsForStream<String, Any>()
            .acknowledge(STREAM_NAME, GROUP_NAME, messageId)

        println("✅ Acknowledged: $messageId")
    }

    private fun createConsumerGroupIfNotExists() {
        try {
            redisTemplate.opsForStream<String, Any>()
                .createGroup(STREAM_NAME, ReadOffset.from("0"), GROUP_NAME)
            println("Created consumer group: $GROUP_NAME")
        } catch (e: Exception) {
            // Group already exists
        }
    }
}
