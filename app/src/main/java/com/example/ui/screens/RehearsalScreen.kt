package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhoneMissed
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.TrustedContactEntity
import com.example.domain.GuardianDecision
import com.example.domain.GuardianPolicyConfig
import com.example.ui.RehearsalUiState
import com.example.ui.RehearsalWarningPhase
import com.example.ui.components.InfoBanner
import com.example.ui.components.SeniorCard
import com.example.ui.components.SeniorOutlinedButton
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.components.StatusPill
import com.example.ui.theme.SafeGreenContainer
import com.example.ui.theme.SafeOnGreenContainer

@Composable
fun RehearsalScreen(
    masterEnabled: Boolean,
    contacts: List<TrustedContactEntity>,
    policyConfig: GuardianPolicyConfig,
    rehearsal: RehearsalUiState,
    decision: GuardianDecision,
    onRequestEnable: () -> Unit,
    onDisableImmediately: () -> Unit,
    onSelectContact: (Long?) -> Unit,
    onUseSyntheticDemo: () -> Unit,
    onToggleLineMismatch: (Boolean) -> Unit,
    onSimulateMissedCall: () -> Unit,
    onSimulateRebootReset: () -> Unit,
    onSimulateEmergencyAttempt: () -> Unit,
    onResetRehearsal: () -> Unit,
    onCancelActiveWarning: () -> Unit,
    onManualAnswerDemo: () -> Unit,
    onManualRejectDemo: () -> Unit,
    onDismissWarningDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeContact = contacts.firstOrNull { it.id == rehearsal.selectedContactId }
    val activeLabel = when {
        rehearsal.useSyntheticDemoContact -> "Sentetik Demo Kişi"
        activeContact != null -> activeContact.displayName
        else -> "Seçilmedi"
    }
    val activeMask = when {
        rehearsal.useSyntheticDemoContact -> "+90 5** *** 00 00"
        activeContact != null -> activeContact.numberMask
        else -> "****"
    }

    val activeMissCount = when (decision) {
        is GuardianDecision.Blocked -> decision.activeQualifyingMisses
        is GuardianDecision.WarningPhaseReady -> decision.activeQualifyingMisses
        is GuardianDecision.RehearsalCandidateReady -> decision.activeQualifyingMisses
    }
    val remainingWindowSec = when (decision) {
        is GuardianDecision.Blocked -> decision.remainingWindowSeconds
        is GuardianDecision.WarningPhaseReady -> decision.remainingWindowSeconds
        is GuardianDecision.RehearsalCandidateReady -> decision.remainingWindowSeconds
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Uyarı Provası (3/300/5)",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Gerçek arama yapmadan CallBasic Guardian kurallarını ve erişilebilir iptal ekranını deneyin.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (!masterEnabled) {
            InfoBanner(
                text = "Prova Modu şu an KAPALI. Simülasyonu başlatmak için açık onay vermeniz gerekir.",
                isWarning = true
            )
            SeniorPrimaryButton(
                text = "Açık Onay ile Prova Modunu Aç",
                icon = Icons.Rounded.Shield,
                criticalHeight = true,
                onClick = onRequestEnable,
                testTag = "rehearsal_enable_button"
            )
        } else {
            SeniorOutlinedButton(
                text = "Prova Modunu Tek Dokunuşla Kapat",
                contentColor = MaterialTheme.colorScheme.error,
                borderColor = MaterialTheme.colorScheme.error,
                onClick = onDisableImmediately,
                testTag = "rehearsal_disable_button"
            )
        }

        // Contact Selector Card
        SeniorCard {
            Text("1. Prova Kişisini Seçin", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = rehearsal.useSyntheticDemoContact,
                    onClick = onUseSyntheticDemo,
                    label = { Text("Sentetik Demo Kişi") }
                )
            }
            if (contacts.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                contacts.forEach { c ->
                    FilterChip(
                        selected = !rehearsal.useSyntheticDemoContact && rehearsal.selectedContactId == c.id,
                        onClick = { onSelectContact(c.id) },
                        label = {
                            Text("${c.displayName} (${if (c.ownerConsentGranted) "Onaylı" else "Onay Yok"})")
                        }
                    )
                }
            }
        }

        // Monotonic Counter Progress Card
        SeniorCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("2. Monotonik Sayaç", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                StatusPill(
                    label = "$activeMissCount / ${policyConfig.proposedMissThreshold}",
                    icon = Icons.Rounded.NotificationsActive,
                    containerColor = if (activeMissCount >= policyConfig.proposedMissThreshold) SafeGreenContainer else MaterialTheme.colorScheme.primaryContainer,
                    contentColor = if (activeMissCount >= policyConfig.proposedMissThreshold) SafeOnGreenContainer else MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = {
                    (activeMissCount.toFloat() / policyConfig.proposedMissThreshold.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(999.dp))
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (remainingWindowSec > 0) {
                    "Kalan zaman penceresi: $remainingWindowSec sn / ${policyConfig.proposedWindowSeconds} sn"
                } else {
                    "Aktif pencere boş (${policyConfig.proposedWindowSeconds} sn yarı açık pencere)"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(14.dp))
            SeniorPrimaryButton(
                text = "Cevapsız Çağrı Simüle Et (+1)",
                icon = Icons.Rounded.PhoneMissed,
                criticalHeight = true,
                onClick = onSimulateMissedCall,
                testTag = "rehearsal_sim_miss_button"
            )
        }

        // Fail-Closed Edge Case Tests
        SeniorCard {
            Text("3. Fail-Closed Güvenlik Testleri", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Belirsiz Hat / SIM simüle et", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "Açıksa Guardian fail-closed engeller.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = rehearsal.simulateLineMismatch,
                    onCheckedChange = onToggleLineMismatch
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SeniorOutlinedButton(
                    text = "Yeniden Başlatma",
                    icon = Icons.Rounded.RestartAlt,
                    onClick = onSimulateRebootReset,
                    modifier = Modifier.weight(1f),
                    testTag = "rehearsal_sim_reboot_button"
                )
                SeniorOutlinedButton(
                    text = "112 Testi",
                    icon = Icons.Rounded.Warning,
                    contentColor = MaterialTheme.colorScheme.error,
                    borderColor = MaterialTheme.colorScheme.error,
                    onClick = onSimulateEmergencyAttempt,
                    modifier = Modifier.weight(1f),
                    testTag = "rehearsal_sim_emergency_button"
                )
            }
            Spacer(Modifier.height(10.dp))
            SeniorOutlinedButton(
                text = "Provayı Sıfırla",
                icon = Icons.Rounded.Refresh,
                onClick = onResetRehearsal,
                testTag = "rehearsal_reset_button"
            )
        }

        rehearsal.lastFeedbackTr?.let { msg ->
            InfoBanner(text = msg, isWarning = decision is GuardianDecision.Blocked)
        }

        Spacer(Modifier.height(8.dp))
    }

    if (rehearsal.warningPhase != RehearsalWarningPhase.IDLE) {
        WarningOverlayDialog(
            phase = rehearsal.warningPhase,
            contactLabel = activeLabel,
            numberMask = activeMask,
            progressFraction = rehearsal.warningProgressFraction,
            remainingSeconds = rehearsal.warningRemainingSeconds,
            onCancelAutomation = onCancelActiveWarning,
            onManualAnswerDemo = onManualAnswerDemo,
            onManualRejectDemo = onManualRejectDemo,
            onDismissFinished = onDismissWarningDialog
        )
    }
}
