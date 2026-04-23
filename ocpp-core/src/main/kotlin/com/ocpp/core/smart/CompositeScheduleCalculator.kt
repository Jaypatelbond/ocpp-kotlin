package com.ocpp.core.smart

class CompositeScheduleCalculator {
    fun calculateCompositeLimit(
        profiles: List<ChargingProfile>,
        queryTimeEpochSeconds: Long,
        defaultLimit: Double = 32.0
    ): Double {
        val activeProfiles = profiles.filter { profile ->
            val startTime = profile.chargingSchedule.startScheduleTimeEpochSeconds ?: 0L
            val duration = profile.chargingSchedule.durationSeconds ?: Integer.MAX_VALUE
            queryTimeEpochSeconds >= startTime && queryTimeEpochSeconds < (startTime + duration)
        }

        if (activeProfiles.isEmpty()) return defaultLimit

        val sortedProfiles = activeProfiles.sortedWith(
            compareBy<ChargingProfile> {
                when (it.chargingProfilePurpose) {
                    "TxProfile" -> 0
                    "TxDefaultProfile" -> 1
                    "ChargePointMaxProfile" -> 2
                    else -> 3
                }
            }.thenByDescending { it.stackLevel }
        )

        val highestPriorityProfile = sortedProfiles.first()
        val schedule = highestPriorityProfile.chargingSchedule
        val startScheduleTime = schedule.startScheduleTimeEpochSeconds ?: 0L
        val secondsSinceStart = (queryTimeEpochSeconds - startScheduleTime).toInt()

        val activePeriod = schedule.chargingSchedulePeriod
            .sortedBy { it.startPeriod }
            .lastOrNull { it.startPeriod <= secondsSinceStart }

        return activePeriod?.limit ?: defaultLimit
    }
}
