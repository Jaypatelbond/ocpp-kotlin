package com.ocpp.core.queue

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Thread-safe in-memory implementation of the OfflineQueue.
 */
class MemoryOfflineQueue : OfflineQueue {
    private val queue = mutableListOf<OfflineMessage>()
    private val mutex = Mutex()

    override suspend fun enqueue(message: OfflineMessage) = mutex.withLock {
        if (queue.none { it.messageId == message.messageId }) {
            queue.add(message)
        }
    }

    override suspend fun dequeue(): OfflineMessage? = mutex.withLock {
        if (queue.isNotEmpty()) queue.removeAt(0) else null
    }

    override suspend fun peek(): OfflineMessage? = mutex.withLock {
        queue.firstOrNull()
    }

    override suspend fun size(): Int = mutex.withLock {
        queue.size
    }

    override suspend fun clear() = mutex.withLock {
        queue.clear()
    }

    override suspend fun remove(messageId: String): Boolean = mutex.withLock {
        queue.removeIf { it.messageId == messageId }
    }
}
