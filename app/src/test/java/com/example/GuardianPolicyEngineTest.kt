package com.example

import com.example.domain.FailClosedReason
import com.example.domain.GuardianDecision
import com.example.domain.GuardianEvaluationInput
import com.example.domain.GuardianPolicyConfig
import com.example.domain.GuardianPolicyEngine
import com.example.domain.PhoneNumberNormalizer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GuardianPolicyEngineTest {

    private val config = GuardianPolicyConfig(
        proposedMissThreshold = 3,
        proposedWindowSeconds = 300,
        proposedWarningSeconds = 5
    )

    @Test
    fun normalizer_formatsTurkishMobileAndMasksPii() {
        val res = PhoneNumberNormalizer.normalize("0532 123 45 67")
        assertTrue(res.isValidForTrustedList)
        assertFalse(res.isEmergencyOrShort)
        assertEquals("+905321234567", res.normalizedKey)
        assertEquals("+90 5** *** 45 67", res.masked)
    }

    @Test
    fun normalizer_excludesEmergencyNumbersFromTrustedList() {
        val res = PhoneNumberNormalizer.normalize("112")
        assertTrue(res.isEmergencyOrShort)
        assertTrue(res.isValidForDial)
        assertFalse(res.isValidForTrustedList)
    }

    @Test
    fun engine_blocksWhenMasterDisabled() {
        val decision = GuardianPolicyEngine.evaluate(
            config = config,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = false,
                contactSelected = true,
                isEmergencyNumber = false,
                isValidNumber = true,
                ownerConsentGranted = true,
                lineMatchesScope = true,
                sessionEpochValid = true,
                missTimestampsElapsedMs = listOf(1000L, 2000L, 3000L),
                nowElapsedMs = 4000L
            )
        )
        assertTrue(decision is GuardianDecision.Blocked)
        assertEquals(FailClosedReason.MASTER_DISABLED, (decision as GuardianDecision.Blocked).reason)
    }

    @Test
    fun engine_usesHalfOpenMonotonicWindow() {
        // Oldest miss at 0, now at 300_000 -> delta == windowMillis -> EXPIRED (half-open [0, 300_000))
        val expired = GuardianPolicyEngine.evaluate(
            config = config,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = true,
                contactSelected = true,
                isEmergencyNumber = false,
                isValidNumber = true,
                ownerConsentGranted = true,
                lineMatchesScope = true,
                sessionEpochValid = true,
                missTimestampsElapsedMs = listOf(0L, 100_000L, 200_000L),
                nowElapsedMs = 300_000L
            )
        )
        assertTrue(expired is GuardianDecision.Blocked)
        assertEquals(FailClosedReason.BELOW_THRESHOLD, (expired as GuardianDecision.Blocked).reason)
        assertEquals(2, expired.activeQualifyingMisses)
    }

    @Test
    fun engine_requiresWarningCompletionWithinWindow() {
        val warningPhase = GuardianPolicyEngine.evaluate(
            config = config,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = true,
                contactSelected = true,
                isEmergencyNumber = false,
                isValidNumber = true,
                ownerConsentGranted = true,
                lineMatchesScope = true,
                sessionEpochValid = true,
                missTimestampsElapsedMs = listOf(10_000L, 20_000L, 30_000L),
                nowElapsedMs = 31_000L,
                warningReadyElapsedMs = null
            )
        )
        assertTrue(warningPhase is GuardianDecision.WarningPhaseReady)

        val tooEarly = GuardianPolicyEngine.evaluate(
            config = config,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = true,
                contactSelected = true,
                isEmergencyNumber = false,
                isValidNumber = true,
                ownerConsentGranted = true,
                lineMatchesScope = true,
                sessionEpochValid = true,
                missTimestampsElapsedMs = listOf(10_000L, 20_000L, 30_000L),
                nowElapsedMs = 35_000L,
                warningReadyElapsedMs = 31_000L // only 4s elapsed < 5s
            )
        )
        assertTrue(tooEarly is GuardianDecision.Blocked)
        assertEquals(FailClosedReason.WARNING_NOT_READY, (tooEarly as GuardianDecision.Blocked).reason)

        val ready = GuardianPolicyEngine.evaluate(
            config = config,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = true,
                contactSelected = true,
                isEmergencyNumber = false,
                isValidNumber = true,
                ownerConsentGranted = true,
                lineMatchesScope = true,
                sessionEpochValid = true,
                missTimestampsElapsedMs = listOf(10_000L, 20_000L, 30_000L),
                nowElapsedMs = 36_000L,
                warningReadyElapsedMs = 31_000L // 5s elapsed
            )
        )
        assertTrue(ready is GuardianDecision.RehearsalCandidateReady)
    }
}
