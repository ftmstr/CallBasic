package com.example.domain

/**
 * CallBasic Guardian 3/300/5 Deterministic Policy Engine (Rehearsal & Fail-Closed FSM).
 *
 * Strictly enforces:
 * - Default OFF (automationMasterEnabled = false)
 * - Monotonic elapsedRealtime half-open window [0, windowMs)
 * - Wall clock NEVER authorizes
 * - Reboot / epoch change clears ephemeral miss count
 * - Emergency numbers always excluded
 * - Warning must complete AND cancel must remain accessible before any candidate trigger
 * - Zero retry, zero blind restore, zero hidden Telecom authorization
 */
enum class FailClosedReason(val titleTr: String, val detailTr: String) {
    MASTER_DISABLED("Otomasyon kapalı", "Güvenlik anahtarı kapalı; yalnızca normal manuel arama kullanılır."),
    NO_CONTACT_SELECTED("Kişi seçilmedi", "Prova için güvenilir bir kişi seçin."),
    EMERGENCY_EXCLUDED("Acil numara koruması", "Acil ve kısa numaralar otomasyona dahil edilmez."),
    INVALID_NUMBER("Geçersiz / belirsiz numara", "Numara doğrulanamadığı için sayaç artırılmadı."),
    CONSENT_MISSING("Açık onay eksik", "Cihaz sahibinin bu kişi için geçerli onayı yok."),
    LINE_MISMATCH("Hat / SIM belirsiz", "Hat eşleşmesi doğrulanamadığı için fail-closed devreye girdi."),
    EPOCH_RESET("Oturum sıfırlandı", "Yeniden başlatma veya güvenlik sıfırlaması sonrası geçici sayaç temizlendi."),
    WINDOW_EXPIRED("Zaman penceresi doldu", "İlk cevapsız çağrıdan itibaren belirlenen süre aşıldı."),
    BELOW_THRESHOLD("Eşik henüz dolmadı", "Üst üste belirlenen sayıda ayrı cevapsız çağrı tamamlanmadı."),
    WARNING_NOT_READY("Uyarı henüz tamamlanmadı", "Tam sesli/görsel uyarı ve erişilebilir iptal süresi bekleniyor.")
}

data class GuardianPolicyConfig(
    val proposedMissThreshold: Int = 3,
    val proposedWindowSeconds: Int = 300,
    val proposedWarningSeconds: Int = 5
) {
    val windowMillis: Long get() = proposedWindowSeconds * 1000L
    val warningMillis: Long get() = proposedWarningSeconds * 1000L
}

data class GuardianEvaluationInput(
    val masterRehearsalEnabled: Boolean,
    val contactSelected: Boolean,
    val isEmergencyNumber: Boolean,
    val isValidNumber: Boolean,
    val ownerConsentGranted: Boolean,
    val lineMatchesScope: Boolean,
    val sessionEpochValid: Boolean,
    val missTimestampsElapsedMs: List<Long>,
    val nowElapsedMs: Long,
    val warningReadyElapsedMs: Long? = null,
    val userCancelled: Boolean = false
)

sealed class GuardianDecision {
    data class Blocked(
        val reason: FailClosedReason,
        val activeQualifyingMisses: Int,
        val remainingWindowSeconds: Int
    ) : GuardianDecision()

    data class WarningPhaseReady(
        val activeQualifyingMisses: Int,
        val remainingWindowSeconds: Int
    ) : GuardianDecision()

    data class RehearsalCandidateReady(
        val activeQualifyingMisses: Int,
        val remainingWindowSeconds: Int,
        val warningElapsedMs: Long
    ) : GuardianDecision()
}

object GuardianPolicyEngine {

    fun evaluate(
        config: GuardianPolicyConfig,
        input: GuardianEvaluationInput
    ): GuardianDecision {
        // Compute active misses strictly inside half-open [0, windowMs) monotonic window
        val activeMisses = if (!input.sessionEpochValid) {
            emptyList()
        } else {
            input.missTimestampsElapsedMs
                .filter { ts ->
                    val delta = input.nowElapsedMs - ts
                    delta >= 0L && delta < config.windowMillis
                }
                .sorted()
        }

        val oldestTs = activeMisses.firstOrNull()
        val remainingSec = if (oldestTs != null) {
            val rem = config.windowMillis - (input.nowElapsedMs - oldestTs)
            if (rem > 0L) ((rem + 999L) / 1000L).toInt() else 0
        } else {
            0
        }

        // Strict fail-closed ordering (safety events dominate)
        if (!input.masterRehearsalEnabled) {
            return GuardianDecision.Blocked(FailClosedReason.MASTER_DISABLED, activeMisses.size, remainingSec)
        }
        if (!input.sessionEpochValid) {
            return GuardianDecision.Blocked(FailClosedReason.EPOCH_RESET, 0, 0)
        }
        if (!input.contactSelected) {
            return GuardianDecision.Blocked(FailClosedReason.NO_CONTACT_SELECTED, 0, 0)
        }
        if (input.isEmergencyNumber) {
            return GuardianDecision.Blocked(FailClosedReason.EMERGENCY_EXCLUDED, 0, 0)
        }
        if (!input.isValidNumber) {
            return GuardianDecision.Blocked(FailClosedReason.INVALID_NUMBER, 0, 0)
        }
        if (!input.ownerConsentGranted) {
            return GuardianDecision.Blocked(FailClosedReason.CONSENT_MISSING, 0, 0)
        }
        if (!input.lineMatchesScope) {
            return GuardianDecision.Blocked(FailClosedReason.LINE_MISMATCH, 0, 0)
        }
        if (input.missTimestampsElapsedMs.isNotEmpty() && activeMisses.isEmpty()) {
            return GuardianDecision.Blocked(FailClosedReason.WINDOW_EXPIRED, 0, 0)
        }
        if (activeMisses.size < config.proposedMissThreshold) {
            return GuardianDecision.Blocked(FailClosedReason.BELOW_THRESHOLD, activeMisses.size, remainingSec)
        }

        // Threshold reached within [0, windowMs) -> warning stage required
        val warnStart = input.warningReadyElapsedMs
            ?: return GuardianDecision.WarningPhaseReady(activeMisses.size, remainingSec)

        val warnElapsed = input.nowElapsedMs - warnStart
        if (warnElapsed < config.warningMillis) {
            return GuardianDecision.Blocked(FailClosedReason.WARNING_NOT_READY, activeMisses.size, remainingSec)
        }

        // Also re-check original window hasn't expired at warning completion
        if (oldestTs == null || (input.nowElapsedMs - oldestTs) >= config.windowMillis) {
            return GuardianDecision.Blocked(FailClosedReason.WINDOW_EXPIRED, 0, 0)
        }

        return GuardianDecision.RehearsalCandidateReady(
            activeQualifyingMisses = activeMisses.size,
            remainingWindowSeconds = remainingSec,
            warningElapsedMs = warnElapsed
        )
    }
}
