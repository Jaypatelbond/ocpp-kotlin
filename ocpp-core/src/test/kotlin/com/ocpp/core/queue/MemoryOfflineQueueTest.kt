package com.ocpp.core.queue

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MemoryOfflineQueueTest {
    @Test
    fun testQueueEnqueueAndDequeue() = runBlocking {
        val queue = MemoryOfflineQueue()
        val message = OfflineMessage("1", "BootNotification", "{}", 1000L)
        
        queue.enqueue(message)
        assertEquals(1, queue.size())
        assertEquals(message, queue.peek())
        
        val dequeued = queue.dequeue()
        assertEquals(message, dequeued)
        assertEquals(0, queue.size())
    }

    @Test
    fun testQueueDuplicates() = runBlocking {
        val queue = MemoryOfflineQueue()
        val message = OfflineMessage("1", "BootNotification", "{}", 1000L)
        
        queue.enqueue(message)
        queue.enqueue(message) // Should ignore duplicate
        assertEquals(1, queue.size())
    }
}
