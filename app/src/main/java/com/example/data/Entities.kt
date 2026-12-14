package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class LineScope(val labelTr: String) {
    SIM_1("SIM 1"),
    SIM_2("SIM 2"),
    UNSPECIFIED("Belirtilmedi")
}

enum class EventOutcome(val labelTr: String, val isWarningOrBlock: Boolean) {
    DEMO_SIMULATED("Prova tamamlandı (gerçek çağrı yok)", false),
    USER_CANCELLED("Kullanıcı iptal etti", false),
    MANUAL_CALL_LAUNCHED("Manuel arama ekranı açıldı", false),
    CONSENT_GRANTED("Açık onay verildi (prova)", false),
    CONSENT_REVOKED("Onay kaldırıldı", true),
    POLICY_DISABLED("Otomasyon tek dokunuşla kapatıldı", false),
    BLOCKED_FAIL_CLOSED("Fail-closed engellendi", true),
    EMERGENCY_EXCLUDED("Acil numara korundu", true),
    EPOCH_RESET("Oturum / sayaç sıfırlandı", true),
    DATA_CLEARED("Yerel veriler temizlendi", false)
}

@Entity(tableName = "trusted_contacts")
data class TrustedContactEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val displayName: String,
    val normalizedNumber: String,
    val displayFormatted: String,
    val numberMask: String,
    val lineScope: String = LineScope.SIM_1.name,
    val ownerConsentGranted: Boolean = false,
    val consentRevision: Int = 0,
    val consentUpdatedAt: Long? = null,
    val relationNote: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "guardian_events")
data class GuardianEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampMillis: Long = System.currentTimeMillis(),
    val contactLabel: String,
    val numberMask: String,
    val outcome: String,
    val detailTr: String,
    val isSyntheticDemo: Boolean = true
)
