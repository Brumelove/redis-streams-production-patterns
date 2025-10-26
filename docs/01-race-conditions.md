# Race Conditions in Distributed Systems

## The Pubsub + Streams Race Condition

One of the most subtle bugs in distributed message processing occurs when combining Redis pubsub with Redis Streams.

### The Pattern

```kotlin
// Producer
fun publishInvestigationResult(result: Result) {
    // Step 1: Add to stream
    redisTemplate.opsForStream().add(streamName, message)

    // Step 2: Notify via pubsub
    redisTemplate.convertAndSend(channel, "new-message")
}

// Consumer
override fun onMessage(message: Message, pattern: ByteArray?) {
    // Step 3: Read from stream
    val messages = readMessages(10, 5)
}
```

### The Problem

**Timeline of Events:**

```
T+0ms:  Producer adds message to stream
T+1ms:  Producer publishes pubsub notification
T+2ms:  Consumer receives pubsub
T+3ms:  Consumer calls readMessages()
T+4ms:  ⚠️ Stream replication hasn't completed
T+5ms:  readMessages() returns empty!
T+500ms: Stream message becomes visible
```

### Why It Happens

1. **Different Subsystems**: Pubsub and Streams are separate Redis features
2. **No Ordering Guarantee**: Pubsub messages can arrive before stream messages are visible
3. **Network Delays**: Especially in distributed Redis setups
4. **Replication Lag**: In clustered/replicated environments

### Real-World Impact

- **Intermittent failures**: Works in dev (local), fails in prod (distributed)
- **Lost messages**: Messages exist but aren't processed
- **Difficult debugging**: No errors, just missing processing
- **User frustration**: "Sometimes it works, sometimes it doesn't"

## Solutions

### Solution 1: Remove Pubsub (Recommended)

Use only Redis Streams with scheduled polling:

```kotlin
@Scheduled(fixedDelay = 5000)
fun pollMessages() {
    readMessages(10, 5000) // Block for 5 seconds
}
```

**Pros:**
- Guaranteed delivery
- Simpler architecture
- No race conditions

**Cons:**
- Higher latency (up to polling interval)
- Continuous polling (more resources)

### Solution 2: Hybrid Approach

Keep pubsub for low latency, add scheduled backup:

```kotlin
// Fast path: Pubsub trigger
override fun onMessage(message: Message, pattern: ByteArray?) {
    readMessages(10, 1) // Quick read
}

// Slow path: Backup poller
@Scheduled(fixedDelay = 30000)
fun backupPoll() {
    readMessages(100, 1) // Catch anything missed
}
```

**Pros:**
- Low latency for most messages
- Guaranteed eventual processing
- Best of both worlds

**Cons:**
- More complex
- Possible duplicate processing

### Solution 3: Retry on Empty

```kotlin
override fun onMessage(message: Message, pattern: ByteArray?) {
    repeat(3) { attempt ->
        if (readMessages(10, 2)) {
            return // Found messages
        }
        Thread.sleep(1000L * (attempt + 1)) // 1s, 2s, 3s
    }
}
```

**Pros:**
- Handles most timing issues
- Still responsive

**Cons:**
- Adds complexity
- Can still miss messages under heavy load

## Best Practices

1. **Don't mix notification mechanisms**: Choose pubsub OR streams, not both
2. **Use scheduled polling for reliability**: It's predictable and testable
3. **Add monitoring**: Track messages published vs consumed
4. **Test with delays**: Use Toxiproxy to simulate network issues
5. **Log extensively**: Make race conditions visible

## Testing for Race Conditions

```kotlin
@Test
fun `should handle pubsub arriving before stream message`() {
    // Simulate the race condition
    val latch = CountDownLatch(1)

    // Send pubsub immediately
    redisTemplate.convertAndSend(channel, "new-message")

    // Add stream message with delay
    thread {
        Thread.sleep(100)
        redisTemplate.opsForStream().add(streamName, message)
        latch.countDown()
    }

    // Consumer should eventually process
    await.atMost(5.seconds).until {
        messageWasProcessed(messageId)
    }
}
```

## Related Patterns

- [Message Ordering](02-message-ordering.md)
- [Idempotency](04-idempotency.md)
- [Monitoring](05-monitoring.md)
