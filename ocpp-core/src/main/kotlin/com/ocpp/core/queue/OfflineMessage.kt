package com.ocpp.core.queue

import kotlinx.serialization.Serializable

/**
 * Data class representing an OCPP request queued for offline persistence.
 */
@Serializable
data class OfflineMessage(
    val messageId: String,
    val action: String,
    val payloadJson: String,
    val timestampEpochMillis: Long,
    val retryCount: Int = 0
)
