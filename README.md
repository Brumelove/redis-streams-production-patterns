# Redis Streams Production Patterns

> Companion repository for the Medium article:
> ["The Hidden Complexity of Distributed Message Processing"](link-to-article)

A comprehensive guide to building reliable, production-ready message processing
systems with Redis Streams, based on real-world experience from a loan processing
platform handling thousands of messages per day.

## 🎯 What You'll Learn

- How to avoid the pubsub + streams race condition
- Implementing reliable message processing with retries and DLQ
- Building idempotent consumers
- Monitoring and observability patterns
- Testing distributed systems
- Production-ready patterns and anti-patterns

## 🚀 Quick Start

```bash
# Start Redis and monitoring stack
docker-compose up -d

# Run the basic example
cd examples/01-basic-producer-consumer
./gradlew run

# Access Grafana dashboards
open http://localhost:3000 (admin/admin)
```

## 📚 Examples

Each example builds on the previous one, demonstrating key patterns:

1. **Basic Producer/Consumer** - Simple Redis Streams usage
2. **Reliable Consumer** - Retry logic and DLQ handling
3. **Idempotent Processing** - Handling duplicates safely
4. **Pubsub Hybrid** - The race condition and how to fix it
5. **Investigation Workflow** - Real-world loan processing scenario

## 🧪 Testing

```bash
# Run integration tests
./gradlew integrationTest

# Run chaos engineering tests
./gradlew chaosTest

# Run load tests
cd testing/load-tests/k6
k6 run load-test.js
```

## 📊 Monitoring

Pre-configured Grafana dashboards for:
- Stream throughput and latency
- Consumer lag tracking
- DLQ monitoring
- Error rate analysis

## 🏗️ Architecture

![Architecture Diagram](docs/diagrams/message-flow.png)

## 📖 Documentation

- [Race Conditions in Distributed Systems](docs/01-race-conditions.md)
- [Message Ordering Guarantees](docs/02-message-ordering.md)
- [DLQ Strategies](docs/03-dlq-strategies.md)
- [Idempotency Patterns](docs/04-idempotency.md)
- [Monitoring & Observability](docs/05-monitoring.md)

## 🛠️ Tech Stack

- Kotlin 1.9+
- Spring Boot 3.2
- Redis 7.2
- Prometheus & Grafana
- Testcontainers
- K6 (load testing)

## 🤝 Contributing

Contributions welcome! Please read [CONTRIBUTING.md](CONTRIBUTING.md)

## 📄 License

MIT License - see [LICENSE](LICENSE)

## 🔗 Related Articles

- [Original Medium Article](link)
- [Redis Streams Documentation](https://redis.io/docs/data-types/streams/)
- [Event-Driven Architecture Patterns](...)

## 💡 Acknowledgments

Based on production experience from a microservices-based loan processing platform.
Special thanks to the teams who helped refine these patterns.

---

⭐ Star this repo if you found it helpful!
