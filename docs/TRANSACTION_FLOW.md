# OCPP Transaction Flows and Queuing

This guide describes how transactions (Authorize -> Boot -> Start -> Stop) behave during connectivity drops.

## Offline Buffer Behavior

1. When WebSocket connectivity is interrupted, calling `send()` does not crash.
2. The transport layer buffers messages locally in the queue.
3. Once connection state transitions back to `Connected`, a background task drains the queue.
