package com.example.data

import com.example.domain.GuardianPolicyConfig
import com.example.ui.theme.CallBasicThemeMode
import kotlinx.coroutines.flow.Flow

class CallBasicRepository(
    private val dao: CallBasicDao,
    private val settings: SettingsDataStore
) {
    val contacts: Flow<List<TrustedContactEntity>> = dao.observeContacts()
    val events: Flow<List<GuardianEventEntity>> = dao.observeEvents()
    val preferences: Flow<UserPreferences> = settings.preferencesFlow

    suspend fun addContact(contact: TrustedContactEntity): Long = dao.insertContact(contact)

    suspend fun updateContact(contact: TrustedContactEntity) = dao.updateContact(contact)

    suspend fun deleteContact(contact: TrustedContactEntity) = dao.deleteContact(contact)

    suspend fun logEvent(
        contactLabel: String,
        numberMask: String,
        outcome: EventOutcome,
        detailTr: String,
        isSyntheticDemo: Boolean = true
    ) {
        dao.insertEvent(
            GuardianEventEntity(
                contactLabel = contactLabel,
                numberMask = numberMask,
                outcome = outcome.name,
                detailTr = detailTr,
                isSyntheticDemo = isSyntheticDemo
            )
        )
    }

    suspend fun setThemeMode(mode: CallBasicThemeMode) = settings.setThemeMode(mode)
    suspend fun setFontScaleBoost(scale: Float) = settings.setFontScaleBoost(scale)
    suspend fun setReducedMotion(enabled: Boolean) = settings.setReducedMotion(enabled)
    suspend fun setWarningTone(enabled: Boolean) = settings.setWarningTone(enabled)
    suspend fun setVibrate(enabled: Boolean) = settings.setVibrate(enabled)
    suspend fun setPolicyConfig(config: GuardianPolicyConfig) = settings.setPolicyConfig(config)

    suspend fun clearHistoryOnly() {
        dao.deleteAllEvents()
        logEvent(
            contactLabel = "Sistem",
            numberMask = "****",
            outcome = EventOutcome.DATA_CLEARED,
            detailTr = "Yerel olay geçmişi kullanıcı tarafından silindi.",
            isSyntheticDemo = false
        )
    }

    suspend fun clearAllLocalData() {
        dao.deleteAllContacts()
        dao.deleteAllEvents()
        settings.clearAll()
    }
}
