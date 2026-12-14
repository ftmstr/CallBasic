package com.example.data

import com.example.domain.GuardianPolicyConfig

object GuardianPolicyDisplay {
    fun formatSummary(config: GuardianPolicyConfig): String {
        return "${config.proposedMissThreshold} / ${config.proposedWindowSeconds}sn / ${config.proposedWarningSeconds}sn"
    }
}
