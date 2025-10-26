rootProject.name = "redis-streams-production-patterns"

include("common")
include("examples:01-basic-producer-consumer")
include("examples:02-reliable-consumer")
include("examples:03-idempotent-processing")
include("examples:04-pubsub-hybrid")
include("examples:05-investigation-workflow")
include("testing:integration-tests")
include("testing:chaos-engineering")
