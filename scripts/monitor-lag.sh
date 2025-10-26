#!/bin/bash

# Monitor consumer lag in real-time

STREAM_NAME="${1:-demo:reliable}"
GROUP_NAME="${2:-demo-group}"

echo "Monitoring consumer lag for $STREAM_NAME ($GROUP_NAME)"
echo "Press Ctrl+C to stop"
echo ""

while true; do
    LAG=$(redis-cli XPENDING $STREAM_NAME $GROUP_NAME | head -n 1)
    TIMESTAMP=$(date '+%Y-%m-%d %H:%M:%S')

    echo "[$TIMESTAMP] Pending messages: $LAG"

    sleep 5
done
