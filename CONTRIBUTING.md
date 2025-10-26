# Contributing to Redis Streams Production Patterns

Thanks for your interest! Here's how you can contribute:

## Ways to Contribute

1. **Share your production patterns** - Add new examples
2. **Improve documentation** - Fix typos, add clarity
3. **Report bugs** - Open issues with reproducible examples
4. **Add tests** - Especially chaos engineering scenarios
5. **Enhance monitoring** - New dashboards or metrics

## Development Setup

```bash
git clone https://github.com/yourusername/redis-streams-production-patterns
cd redis-streams-production-patterns
docker-compose up -d
./gradlew build
```

## Pull Request Process

1. Fork the repo
2. Create a feature branch (`git checkout -b feature/amazing-pattern`)
3. Write tests for your changes
4. Ensure all tests pass (`./gradlew test`)
5. Update documentation
6. Submit PR with clear description

## Code Style

- Kotlin style guide: [kotlinlang.org/docs/coding-conventions.html](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable names
- Add comments for complex logic
- Include example usage in README

## Adding New Examples

Each example should:
- Be self-contained
- Include a README.md explaining the pattern
- Have unit and integration tests
- Be runnable with `./gradlew :examples:XX-name:bootRun`

## Questions?

Open an issue or discussion on GitHub.
