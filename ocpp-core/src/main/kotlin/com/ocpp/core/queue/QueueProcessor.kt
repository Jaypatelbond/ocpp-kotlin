package com.ocpp.core.queue

import kotlinx.coroutines.delay
import java.io.IOException

/**
 * Handles automatic re-sending of queued messages when online.
 */
class QueueProcessor(
    private val queue: OfflineQueue,
    private val sender: suspend (OfflineMessage) -> Result<Unit>
) {
    suspend fun processQueue(): Int {
        var processedCount = 0
        while (queue.size() > 0) {
            val msg = queue.peek() ?: break
            val result = sender(msg)
            if (result.isSuccess) {
                queue.dequeue()
                processedCount++
            } else {
                val exception = result.exceptionOrNull()
                if (exception is IOException) {
                    // Stop queue processing on network drop
                    break
                } else {
                    queue.dequeue()
                    if (msg.retryCount < 3) {
                        queue.enqueue(msg.copy(retryCount = msg.retryCount + 1))
                    }
                }
            }
            delay(100)
        }
        return processedCount
    }
}
