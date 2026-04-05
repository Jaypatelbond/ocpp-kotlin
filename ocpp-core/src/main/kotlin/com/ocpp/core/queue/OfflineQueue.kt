package com.ocpp.core.queue

/**
 * Interface representing a FIFO queue for buffering messages when offline.
 */
interface OfflineQueue {
    suspend fun enqueue(message: OfflineMessage)
    suspend fun dequeue(): OfflineMessage?
    suspend fun peek(): OfflineMessage?
    suspend fun size(): Int
    suspend fun clear()
    suspend fun remove(messageId: String): Boolean
}
