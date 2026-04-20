package com.ocpp.core.smart

import kotlinx.serialization.Serializable

@Serializable
data class ChargingSchedulePeriod(
    val startPeriod: Int,
    val limit: Double,
    val numberPhases: Int? = 3
)

@Serializable
data class ChargingSchedule(
    val durationSeconds: Int?,
    val startScheduleTimeEpochSeconds: Long?,
    val chargingRateUnit: String,
    val chargingSchedulePeriod: List<ChargingSchedulePeriod>
)

@Serializable
data class ChargingProfile(
    val profileId: Int,
    val stackLevel: Int,
    val chargingProfilePurpose: String,
    val chargingSchedule: ChargingSchedule
)
