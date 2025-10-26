package com.example.streams.basic

import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class BasicApplication {

    @Bean
    fun demo(producer: BasicProducer, consumer: BasicConsumer) = CommandLineRunner {
        println("=== Redis Streams Basic Example ===\n")

        // Publish some messages
        println("Publishing 5 messages...")
        producer.publishBatch(5)

        println("\nConsuming messages...")
        consumer.consumeMessages()

        println("\n=== Demo Complete ===")
    }
}

fun main(args: Array<String>) {
    runApplication<BasicApplication>(*args)
}
