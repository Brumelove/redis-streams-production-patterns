# Example 1: Basic Producer/Consumer

This example demonstrates the fundamentals of Redis Streams:
- Publishing messages to a stream
- Creating a consumer group
- Consuming messages with acknowledgment

## What You'll Learn

- How to publish messages to Redis Streams
- Setting up consumer groups
- Basic message processing and acknowledgment
- Blocking reads vs polling

## Running the Example

```bash
# Start Redis (if not already running)
docker-compose up -d redis

# Run the application
./gradlew :examples:01-basic-producer-consumer:bootRun
```

## Expected Output

```
=== Redis Streams Basic Example ===

Publishing 5 messages...
✅ Published message: uuid-1 (recordId: 1234-0)
✅ Published message: uuid-2 (recordId: 1235-0)
...

Consuming messages...
📨 Processing message: 1234-0
   Data: {id=uuid-1, payload=Message #0, timestamp=...}
✅ Acknowledged: 1234-0
...

=== Demo Complete ===
```

## Key Concepts

### Producer

```kotlin
val message = mapOf(
    "id" to messageId,
    "payload" to payload,
    "timestamp" to Instant.now().toString()
)

redisTemplate.opsForStream<String, Any>()
    .add(StreamRecords.newRecord()
        .ofStrings(message)
        .withStreamKey(STREAM_NAME)
    )
```

### Consumer Group

Consumer groups allow multiple consumers to process messages in parallel:
- Messages are distributed among consumers
- Each message is delivered to only one consumer in the group
- Acknowledgment is required to mark messages as processed

### Acknowledgment

```kotlin
redisTemplate.opsForStream<String, Any>()
    .acknowledge(STREAM_NAME, GROUP_NAME, messageId)
```

## Next Steps

Proceed to [Example 2: Reliable Consumer](../02-reliable-consumer) to learn about:
- Retry logic
- Dead letter queues
- Handling failures
