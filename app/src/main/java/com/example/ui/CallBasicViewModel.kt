package com.example.ui

import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioManager
import android.os.Build
import android.os.SystemClock
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CallBasicDatabase
import com.example.data.CallBasicRepository
import com.example.data.EventOutcome
import com.example.data.GuardianEventEntity
import com.example.data.LineScope
import com.example.data.SettingsDataStore
import com.example.data.TrustedContactEntity
import com.example.data.UserPreferences
import com.example.domain.FailClosedReason
import com.example.domain.GuardianDecision
import com.example.domain.GuardianEvaluationInput
import com.example.domain.GuardianPolicyConfig
import com.example.domain.GuardianPolicyEngine
import com.example.domain.PhoneNumberNormalizer
import com.example.domain.WarningAlertPlayer
import com.example.ui.theme.CallBasicThemeMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DeviceHealthSnapshot(
    val manufacturer: String,
    val model: String,
    val androidVersion: String,
    val sdkInt: Int,
    val audioModeLabelTr: String,
    val hasInternetPermission: Boolean,
    val hasCallLogPermission: Boolean,
    val hasAccessibilityBinding: Boolean,
    val simHardwareStatusTr: String
)

enum class RehearsalWarningPhase {
    IDLE,
    ACTIVE_WARNING,
    COMPLETED_DEMO,
    CANCELLED,
    MANUAL_ANSWERED_DEMO,
    REJECTED_DEMO
}

data class RehearsalUiState(
    val selectedContactId: Long? = null,
    val useSyntheticDemoContact: Boolean = false,
    val simulateLineMismatch: Boolean = false,
    val sessionEpochValid: Boolean = true,
    val missTimestampsElapsedMs: List<Long> = emptyList(),
    val warningStartElapsedMs: Long? = null,
    val warningPhase: RehearsalWarningPhase = RehearsalWarningPhase.IDLE,
    val warningProgressFraction: Float = 0f,
    val warningRemainingSeconds: Int = 0,
    val nowElapsedMs: Long = SystemClock.elapsedRealtime(),
    val lastFeedbackTr: String? = null
)

class CallBasicViewModel(application: Application) : AndroidViewModel(application) {

    private val database = CallBasicDatabase.getInstance(application)
    private val settingsDataStore = SettingsDataStore(application)
    private val repository = CallBasicRepository(database.callBasicDao(), settingsDataStore)
    private val alertPlayer = WarningAlertPlayer(application)

    val contacts: StateFlow<List<TrustedContactEntity>> = repository.contacts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val events: StateFlow<List<GuardianEventEntity>> = repository.events
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val preferences: StateFlow<UserPreferences> = repository.preferences
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    // Master automation/rehearsal switch: ALWAYS starts OFF (false) on launch (fail-closed)
    private val _masterRehearsalEnabled = MutableStateFlow(false)
    val masterRehearsalEnabled: StateFlow<Boolean> = _masterRehearsalEnabled.asStateFlow()

    private val _showConsentDialog = MutableStateFlow(false)
    val showConsentDialog: StateFlow<Boolean> = _showConsentDialog.asStateFlow()

    private val _dialerInput = MutableStateFlow("")
    val dialerInput: StateFlow<String> = _dialerInput.asStateFlow()

    private val _rehearsal = MutableStateFlow(RehearsalUiState())
    val rehearsal: StateFlow<RehearsalUiState> = _rehearsal.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _deviceHealth = MutableStateFlow(readDeviceHealth(application))
    val deviceHealth: StateFlow<DeviceHealthSnapshot> = _deviceHealth.asStateFlow()

    private var tickerJob: Job? = null

    init {
        startMonotonicTicker()
    }

    private fun startMonotonicTicker() {
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (true) {
                val now = SystemClock.elapsedRealtime()
                val cfg = preferences.value.policyConfig
                val cur = _rehearsal.value

                if (cur.warningPhase == RehearsalWarningPhase.ACTIVE_WARNING && cur.warningStartElapsedMs != null) {
                    val elapsed = (now - cur.warningStartElapsedMs).coerceAtLeast(0L)
                    val total = cfg.warningMillis.coerceAtLeast(1000L)
                    val fraction = (elapsed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
                    val remaining = ((total - elapsed + 999L) / 1000L).toInt().coerceAtLeast(0)

                    if (elapsed >= total) {
                        // Re-verify monotonic window before finalizing rehearsal outcome
                        val decision = evaluateCurrentDecision(now)
                        if (decision is GuardianDecision.RehearsalCandidateReady) {
                            alertPlayer.stop()
                            _rehearsal.update {
                                it.copy(
                                    nowElapsedMs = now,
                                    warningPhase = RehearsalWarningPhase.COMPLETED_DEMO,
                                    warningProgressFraction = 1f,
                                    warningRemainingSeconds = 0,
                                    lastFeedbackTr = "Prova tamamlandı: Gerçek çağrı açılmadı ve otomatik yanıt verilmedi."
                                )
                            }
                            logActiveContactEvent(
                                EventOutcome.DEMO_SIMULATED,
                                "3/300/5 prova koşulları sağlandı (${cfg.proposedMissThreshold}/${cfg.proposedWindowSeconds}sn/${cfg.proposedWarningSeconds}sn); gerçek çağrı yok."
                            )
                        } else {
                            val blockedReason = (decision as? GuardianDecision.Blocked)?.reason?.titleTr ?: "Güvenlik koşulu sağlanamadı"
                            alertPlayer.stop()
                            _rehearsal.update {
                                it.copy(
                                    nowElapsedMs = now,
                                    warningPhase = RehearsalWarningPhase.IDLE,
                                    warningStartElapsedMs = null,
                                    warningProgressFraction = 0f,
                                    warningRemainingSeconds = 0,
                                    lastFeedbackTr = "Fail-closed durduruldu: $blockedReason"
                                )
                            }
                            logActiveContactEvent(EventOutcome.BLOCKED_FAIL_CLOSED, "Uyarı bitişinde engellendi: $blockedReason")
                        }
                    } else {
                        _rehearsal.update {
                            it.copy(
                                nowElapsedMs = now,
                                warningProgressFraction = fraction,
                                warningRemainingSeconds = remaining
                            )
                        }
                    }
                } else if (cur.missTimestampsElapsedMs.isNotEmpty()) {
                    _rehearsal.update { it.copy(nowElapsedMs = now) }
                }
                delay(250L)
            }
        }
    }

    fun evaluateCurrentDecision(nowElapsedMs: Long = SystemClock.elapsedRealtime()): GuardianDecision {
        val state = _rehearsal.value
        val cfg = preferences.value.policyConfig
        val selectedContact = contacts.value.firstOrNull { it.id == state.selectedContactId }

        val contactSelected = state.useSyntheticDemoContact || selectedContact != null
        val isEmergency = selectedContact?.let { PhoneNumberNormalizer.isEmergencyNumber(it.normalizedNumber) } ?: false
        val isValid = state.useSyntheticDemoContact || (selectedContact != null && selectedContact.normalizedNumber.isNotEmpty())
        val consentGranted = state.useSyntheticDemoContact || (selectedContact?.ownerConsentGranted == true)

        return GuardianPolicyEngine.evaluate(
            config = cfg,
            input = GuardianEvaluationInput(
                masterRehearsalEnabled = _masterRehearsalEnabled.value,
                contactSelected = contactSelected,
                isEmergencyNumber = isEmergency,
                isValidNumber = isValid,
                ownerConsentGranted = consentGranted,
                lineMatchesScope = !state.simulateLineMismatch,
                sessionEpochValid = state.sessionEpochValid,
                missTimestampsElapsedMs = state.missTimestampsElapsedMs,
                nowElapsedMs = nowElapsedMs,
                warningReadyElapsedMs = state.warningStartElapsedMs
            )
        )
    }

    // --- Master Safety Controls (CB-UX-03 & CB-UX-19) ---

    fun requestEnableRehearsal() {
        _showConsentDialog.value = true
    }

    fun dismissConsentDialog() {
        _showConsentDialog.value = false
    }

    fun confirmExplicitConsentAndEnable() {
        _showConsentDialog.value = false
        _masterRehearsalEnabled.value = true
        _rehearsal.update { it.copy(sessionEpochValid = true, lastFeedbackTr = "Prova modu açık onayla etkinleştirildi. Gerçek çağrılara müdahale edilmez.") }
        viewModelScope.launch {
            repository.logEvent(
                contactLabel = "Cihaz Sahibi",
                numberMask = "****",
                outcome = EventOutcome.CONSENT_GRANTED,
                detailTr = "Açık onay kutuları işaretlenerek yalnız Prova Modu açıldı.",
                isSyntheticDemo = false
            )
        }
        showMessage("Prova modu etkinleştirildi (gerçek çağrı otomasyonu kapalıdır).")
    }

    /** Instant single-tap disable — ZERO confirmation barrier (CB-UX-19). */
    fun disableMasterImmediately() {
        alertPlayer.stop()
        _masterRehearsalEnabled.value = false
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.IDLE,
                warningStartElapsedMs = null,
                warningProgressFraction = 0f,
                warningRemainingSeconds = 0,
                missTimestampsElapsedMs = emptyList(),
                lastFeedbackTr = "Tek dokunuşla kapatıldı. Yalnızca normal manuel telefon aktiftir."
            )
        }
        viewModelScope.launch {
            repository.logEvent(
                contactLabel = "Sistem",
                numberMask = "****",
                outcome = EventOutcome.POLICY_DISABLED,
                detailTr = "Otomasyon tek dokunuşla kapatıldı; geçici sayaç temizlendi.",
                isSyntheticDemo = false
            )
        }
        showMessage("Otomatik cevaplama kapatıldı.")
    }

    // --- Dialer Controls (CB-UX-22) ---

    fun appendDialDigit(digit: String) {
        if (_dialerInput.value.length < 18) {
            _dialerInput.value += digit
        }
    }

    fun deleteLastDialDigit() {
        if (_dialerInput.value.isNotEmpty()) {
            _dialerInput.value = _dialerInput.value.dropLast(1)
        }
    }

    fun clearDialInput() {
        _dialerInput.value = ""
    }

    fun setDialInput(raw: String) {
        _dialerInput.value = PhoneNumberNormalizer.sanitizeDialable(raw).take(18)
    }

    fun logManualDialLaunched(numberRaw: String, contactName: String?) {
        val norm = PhoneNumberNormalizer.normalize(numberRaw)
        viewModelScope.launch {
            repository.logEvent(
                contactLabel = contactName ?: "Manuel Arama",
                numberMask = norm.masked.ifEmpty { "****" },
                outcome = if (norm.isEmergencyOrShort) EventOutcome.EMERGENCY_EXCLUDED else EventOutcome.MANUAL_CALL_LAUNCHED,
                detailTr = if (norm.isEmergencyOrShort) {
                    "Acil numara sistem telefon yoluna yönlendirildi (otomasyon dışı)."
                } else {
                    "Zero-permission ACTION_DIAL ile sistem arama ekranı açıldı."
                },
                isSyntheticDemo = false
            )
        }
    }

    // --- Trusted Contacts CRUD (CB-UX-06, 07, 08) ---

    fun saveTrustedContact(
        existingId: Long? = null,
        displayName: String,
        rawNumber: String,
        lineScope: LineScope,
        relationNote: String,
        consentGranted: Boolean,
        onError: (String) -> Unit,
        onSuccess: () -> Unit
    ) {
        val trimmedName = displayName.trim()
        if (trimmedName.isEmpty()) {
            onError("Lütfen kişi adını yazın.")
            return
        }
        val norm = PhoneNumberNormalizer.normalize(rawNumber)
        if (!norm.isValidForTrustedList) {
            onError(norm.errorMessageTr ?: "Geçersiz telefon numarası.")
            if (norm.isEmergencyOrShort) {
                viewModelScope.launch {
                    repository.logEvent(
                        contactLabel = trimmedName,
                        numberMask = norm.masked,
                        outcome = EventOutcome.EMERGENCY_EXCLUDED,
                        detailTr = "Acil/kısa numara güvenilir listeye eklenmeye çalışıldı ve engellendi.",
                        isSyntheticDemo = false
                    )
                }
            }
            return
        }

        viewModelScope.launch {
            val now = System.currentTimeMillis()
            if (existingId != null && existingId > 0L) {
                val prev = contacts.value.firstOrNull { it.id == existingId }
                val updated = TrustedContactEntity(
                    id = existingId,
                    displayName = trimmedName,
                    normalizedNumber = norm.normalizedKey,
                    displayFormatted = norm.displayFormatted,
                    numberMask = norm.masked,
                    lineScope = lineScope.name,
                    ownerConsentGranted = consentGranted,
                    consentRevision = (prev?.consentRevision ?: 0) + if (prev?.ownerConsentGranted != consentGranted) 1 else 0,
                    consentUpdatedAt = if (consentGranted) now else prev?.consentUpdatedAt,
                    relationNote = relationNote.trim(),
                    createdAt = prev?.createdAt ?: now
                )
                repository.updateContact(updated)
                showMessage("$trimmedName güncellendi.")
            } else {
                val created = TrustedContactEntity(
                    displayName = trimmedName,
                    normalizedNumber = norm.normalizedKey,
                    displayFormatted = norm.displayFormatted,
                    numberMask = norm.masked,
                    lineScope = lineScope.name,
                    ownerConsentGranted = consentGranted,
                    consentRevision = if (consentGranted) 1 else 0,
                    consentUpdatedAt = if (consentGranted) now else null,
                    relationNote = relationNote.trim(),
                    createdAt = now
                )
                val newId = repository.addContact(created)
                if (_rehearsal.value.selectedContactId == null) {
                    _rehearsal.update { it.copy(selectedContactId = newId, useSyntheticDemoContact = false) }
                }
                showMessage("$trimmedName güvenilir listeye eklendi.")
            }
            onSuccess()
        }
    }

    fun revokeContactConsent(contact: TrustedContactEntity) {
        viewModelScope.launch {
            repository.updateContact(
                contact.copy(
                    ownerConsentGranted = false,
                    consentRevision = contact.consentRevision + 1,
                    consentUpdatedAt = System.currentTimeMillis()
                )
            )
            repository.logEvent(
                contactLabel = contact.displayName,
                numberMask = contact.numberMask,
                outcome = EventOutcome.CONSENT_REVOKED,
                detailTr = "Kişi izni kaldırıldı; revizyon artırıldı.",
                isSyntheticDemo = false
            )
            if (_rehearsal.value.selectedContactId == contact.id) {
                alertPlayer.stop()
                _rehearsal.update {
                    it.copy(
                        warningPhase = RehearsalWarningPhase.IDLE,
                        warningStartElapsedMs = null,
                        missTimestampsElapsedMs = emptyList(),
                        lastFeedbackTr = "İzin kaldırıldığı için geçici sayaç temizlendi."
                    )
                }
            }
            showMessage("${contact.displayName} için izin kaldırıldı.")
        }
    }

    fun grantContactConsent(contact: TrustedContactEntity) {
        viewModelScope.launch {
            repository.updateContact(
                contact.copy(
                    ownerConsentGranted = true,
                    consentRevision = contact.consentRevision + 1,
                    consentUpdatedAt = System.currentTimeMillis()
                )
            )
            showMessage("${contact.displayName} için prova onayı verildi.")
        }
    }

    fun deleteContact(contact: TrustedContactEntity) {
        viewModelScope.launch {
            repository.deleteContact(contact)
            if (_rehearsal.value.selectedContactId == contact.id) {
                _rehearsal.update {
                    it.copy(
                        selectedContactId = null,
                        missTimestampsElapsedMs = emptyList(),
                        warningPhase = RehearsalWarningPhase.IDLE,
                        warningStartElapsedMs = null
                    )
                }
            }
            showMessage("${contact.displayName} listeden silindi.")
        }
    }

    // --- Rehearsal Simulator Controls (CB-UX-11, CB-UX-16) ---

    fun selectRehearsalContact(contactId: Long?) {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                selectedContactId = contactId,
                useSyntheticDemoContact = false,
                missTimestampsElapsedMs = emptyList(),
                warningStartElapsedMs = null,
                warningPhase = RehearsalWarningPhase.IDLE,
                lastFeedbackTr = null
            )
        }
    }

    fun toggleSyntheticDemoContact() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                selectedContactId = null,
                useSyntheticDemoContact = true,
                missTimestampsElapsedMs = emptyList(),
                warningStartElapsedMs = null,
                warningPhase = RehearsalWarningPhase.IDLE,
                lastFeedbackTr = "Sentetik demo kişi seçildi (gerçek kişisel numara kullanılmaz)."
            )
        }
    }

    fun setSimulateLineMismatch(mismatch: Boolean) {
        _rehearsal.update { it.copy(simulateLineMismatch = mismatch) }
        if (mismatch) {
            alertPlayer.stop()
            _rehearsal.update {
                it.copy(
                    warningPhase = RehearsalWarningPhase.IDLE,
                    warningStartElapsedMs = null,
                    lastFeedbackTr = "Belirsiz hat / SIM simüle edildi → Fail-Closed devrede."
                )
            }
        }
    }

    fun simulateMissedCall() {
        val now = SystemClock.elapsedRealtime()
        val cfg = preferences.value.policyConfig
        val state = _rehearsal.value

        if (!_masterRehearsalEnabled.value) {
            _rehearsal.update { it.copy(lastFeedbackTr = FailClosedReason.MASTER_DISABLED.detailTr) }
            showMessage("Önce açık onayla Prova Modu'nu etkinleştirin.")
            return
        }

        val freshMisses = state.missTimestampsElapsedMs.filter { (now - it) in 0L until cfg.windowMillis } + now
        _rehearsal.update {
            it.copy(
                sessionEpochValid = true,
                missTimestampsElapsedMs = freshMisses,
                nowElapsedMs = now,
                warningPhase = RehearsalWarningPhase.IDLE,
                warningStartElapsedMs = null
            )
        }

        val decision = evaluateCurrentDecision(now)
        when (decision) {
            is GuardianDecision.WarningPhaseReady -> {
                _rehearsal.update {
                    it.copy(
                        warningPhase = RehearsalWarningPhase.ACTIVE_WARNING,
                        warningStartElapsedMs = now,
                        warningProgressFraction = 0f,
                        warningRemainingSeconds = cfg.proposedWarningSeconds,
                        lastFeedbackTr = "Eşik doldu (${decision.activeQualifyingMisses}/${cfg.proposedMissThreshold}) → Uyarı ve erişilebilir iptal başladı."
                    )
                }
                alertPlayer.playWarningCue(
                    playTone = preferences.value.warningToneEnabled,
                    vibrate = preferences.value.vibrateEnabled
                )
            }
            is GuardianDecision.Blocked -> {
                _rehearsal.update {
                    it.copy(
                        lastFeedbackTr = "${decision.reason.titleTr}: ${decision.reason.detailTr}"
                    )
                }
                if (decision.reason != FailClosedReason.BELOW_THRESHOLD) {
                    logActiveContactEvent(EventOutcome.BLOCKED_FAIL_CLOSED, decision.reason.titleTr)
                }
            }
            is GuardianDecision.RehearsalCandidateReady -> Unit
        }
    }

    fun simulateRebootEpochReset() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                sessionEpochValid = false,
                missTimestampsElapsedMs = emptyList(),
                warningPhase = RehearsalWarningPhase.IDLE,
                warningStartElapsedMs = null,
                warningProgressFraction = 0f,
                warningRemainingSeconds = 0,
                lastFeedbackTr = "Yeniden başlatma simüle edildi: Geçici sayaç tamamen sıfırlandı."
            )
        }
        logActiveContactEvent(EventOutcome.EPOCH_RESET, "Yeniden başlatma / epoch değişimi sonrası geçici sayaç temizlendi.")
    }

    fun simulateEmergencyTestAttempt() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.IDLE,
                warningStartElapsedMs = null,
                lastFeedbackTr = "112 acil numarası koruma altındadır: Otomasyon kesinlikle devreye girmez."
            )
        }
        viewModelScope.launch {
            repository.logEvent(
                contactLabel = "Acil Test (Sentetik)",
                numberMask = "112",
                outcome = EventOutcome.EMERGENCY_EXCLUDED,
                detailTr = "Acil numara testi arama yapmadan engellendi.",
                isSyntheticDemo = true
            )
        }
    }

    fun cancelActiveWarning() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.CANCELLED,
                warningStartElapsedMs = null,
                missTimestampsElapsedMs = emptyList(),
                warningProgressFraction = 0f,
                warningRemainingSeconds = 0,
                lastFeedbackTr = "Otomatik cevaplama iptal edildi. Normal arama korundu."
            )
        }
        logActiveContactEvent(EventOutcome.USER_CANCELLED, "Kullanıcı uyarı sırasında iptal etti; zorla bağlantı kesilmedi.")
    }

    fun manualAnswerDemo() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.MANUAL_ANSWERED_DEMO,
                warningStartElapsedMs = null,
                missTimestampsElapsedMs = emptyList(),
                lastFeedbackTr = "Manuel cevaplama provası seçildi (gerçek çağrı yok)."
            )
        }
        logActiveContactEvent(EventOutcome.DEMO_SIMULATED, "Kullanıcı uyarı sırasında manuel cevaplamayı seçti.")
    }

    fun manualRejectDemo() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.REJECTED_DEMO,
                warningStartElapsedMs = null,
                missTimestampsElapsedMs = emptyList(),
                lastFeedbackTr = "Reddetme provası seçildi (iptalden ayrı eylem)."
            )
        }
        logActiveContactEvent(EventOutcome.USER_CANCELLED, "Kullanıcı çağrıyı reddetme provasını seçti (iptalden ayrı).")
    }

    fun dismissRehearsalDialog() {
        alertPlayer.stop()
        _rehearsal.update {
            it.copy(
                warningPhase = RehearsalWarningPhase.IDLE,
                warningStartElapsedMs = null
            )
        }
    }

    fun resetRehearsal() {
        alertPlayer.stop()
        _rehearsal.update {
            RehearsalUiState(
                selectedContactId = it.selectedContactId,
                useSyntheticDemoContact = it.useSyntheticDemoContact
            )
        }
    }

    private fun logActiveContactEvent(outcome: EventOutcome, detailTr: String) {
        val state = _rehearsal.value
        val c = contacts.value.firstOrNull { it.id == state.selectedContactId }
        val label = when {
            state.useSyntheticDemoContact -> "Sentetik Demo Kişi"
            c != null -> c.displayName
            else -> "Prova"
        }
        val mask = when {
            state.useSyntheticDemoContact -> "+90 5** *** 00 00"
            c != null -> c.numberMask
            else -> "****"
        }
        viewModelScope.launch {
            repository.logEvent(label, mask, outcome, detailTr, isSyntheticDemo = true)
        }
    }

    // --- Settings & Privacy (CB-UX-09, 10, 14, 18) ---

    fun setThemeMode(mode: CallBasicThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setFontScaleBoost(scale: Float) {
        viewModelScope.launch { repository.setFontScaleBoost(scale) }
    }

    fun setReducedMotion(enabled: Boolean) {
        viewModelScope.launch { repository.setReducedMotion(enabled) }
    }

    fun setWarningTone(enabled: Boolean) {
        viewModelScope.launch { repository.setWarningTone(enabled) }
    }

    fun setVibrate(enabled: Boolean) {
        viewModelScope.launch { repository.setVibrate(enabled) }
    }

    fun previewWarningCue() {
        alertPlayer.playWarningCue(
            playTone = preferences.value.warningToneEnabled,
            vibrate = preferences.value.vibrateEnabled
        )
        showMessage("Uyarı sesi/titreşim provası çalındı (genel zil sesi değiştirilmedi).")
    }

    fun updatePolicyConfig(config: GuardianPolicyConfig) {
        viewModelScope.launch { repository.setPolicyConfig(config) }
    }

    fun refreshDeviceHealth() {
        _deviceHealth.value = readDeviceHealth(getApplication())
        showMessage("Cihaz sağlık durumu yenilendi.")
    }

    fun clearHistoryOnly() {
        viewModelScope.launch {
            repository.clearHistoryOnly()
            showMessage("Yerel olay geçmişi temizlendi.")
        }
    }

    fun clearAllLocalData() {
        alertPlayer.stop()
        _masterRehearsalEnabled.value = false
        _rehearsal.value = RehearsalUiState()
        viewModelScope.launch {
            repository.clearAllLocalData()
            showMessage("Tüm yerel kayıtlar ve tercihler silindi.")
        }
    }

    fun showMessage(msg: String) {
        _snackbarMessage.value = msg
    }

    fun clearMessage() {
        _snackbarMessage.value = null
    }

    override fun onCleared() {
        super.onCleared()
        tickerJob?.cancel()
        alertPlayer.stop()
    }

    private fun readDeviceHealth(context: Context): DeviceHealthSnapshot {
        val pm = context.packageManager
        val pkg = context.packageName
        val hasInternet = pm.checkPermission(android.Manifest.permission.INTERNET, pkg) == PackageManager.PERMISSION_GRANTED
        val hasCallLog = pm.checkPermission(android.Manifest.permission.READ_CALL_LOG, pkg) == PackageManager.PERMISSION_GRANTED
        val hasAccessibility = pm.checkPermission(android.Manifest.permission.BIND_ACCESSIBILITY_SERVICE, pkg) == PackageManager.PERMISSION_GRANTED

        val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
        val audioMode = when (audioManager?.mode) {
            AudioManager.MODE_NORMAL -> "Normal"
            AudioManager.MODE_RINGTONE -> "Zil çalıyor"
            AudioManager.MODE_IN_CALL -> "Görüşmede"
            AudioManager.MODE_IN_COMMUNICATION -> "İletişim"
            else -> "Bilinmiyor"
        }

        return DeviceHealthSnapshot(
            manufacturer = Build.MANUFACTURER.replaceFirstChar { it.uppercase() },
            model = Build.MODEL,
            androidVersion = Build.VERSION.RELEASE ?: "?",
            sdkInt = Build.VERSION.SDK_INT,
            audioModeLabelTr = audioMode,
            hasInternetPermission = hasInternet,
            hasCallLogPermission = hasCallLog,
            hasAccessibilityBinding = hasAccessibility,
            simHardwareStatusTr = "Bilinmiyor (İzin istenmedi — sıfır izin ilkesi)"
        )
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CallBasicViewModel(application) as T
        }
    }
}
