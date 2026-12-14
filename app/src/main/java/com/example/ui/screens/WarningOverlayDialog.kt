package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.RehearsalWarningPhase
import com.example.ui.components.SeniorOutlinedButton
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.theme.SafeGreen

/**
 * CB-UX-11 Senior Accessible Warning Screen (Safe Rehearsal Overlay).
 * Keeps Cancel, Manual Answer, and Reject STRICTLY SEPARATE with >=64dp critical targets.
 * Avoids live-region spam on countdown ticks (per CB-SRC-178).
 */
@Composable
fun WarningOverlayDialog(
    phase: RehearsalWarningPhase,
    contactLabel: String,
    numberMask: String,
    progressFraction: Float,
    remainingSeconds: Int,
    onCancelAutomation: () -> Unit,
    onManualAnswerDemo: () -> Unit,
    onManualRejectDemo: () -> Unit,
    onDismissFinished: () -> Unit
) {
    Dialog(
        onDismissRequest = {
            if (phase == RehearsalWarningPhase.ACTIVE_WARNING) onCancelAutomation() else onDismissFinished()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ) {
                    Text(
                        text = "GÜVENLİ PROVA — GERÇEK ÇAĞRI YOK",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Icon(
                    imageVector = if (phase == RehearsalWarningPhase.ACTIVE_WARNING) {
                        Icons.Rounded.NotificationsActive
                    } else {
                        Icons.Rounded.CheckCircle
                    },
                    contentDescription = null,
                    tint = if (phase == RehearsalWarningPhase.ACTIVE_WARNING) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        SafeGreen
                    },
                    modifier = Modifier.size(56.dp)
                )

                Text(
                    text = when (phase) {
                        RehearsalWarningPhase.ACTIVE_WARNING -> "Otomatik Cevaplama Uyarısı"
                        RehearsalWarningPhase.COMPLETED_DEMO -> "Prova Tamamlandı"
                        RehearsalWarningPhase.CANCELLED -> "Otomatik Cevaplama İptal Edildi"
                        RehearsalWarningPhase.MANUAL_ANSWERED_DEMO -> "Manuel Cevaplama Seçildi"
                        RehearsalWarningPhase.REJECTED_DEMO -> "Çağrı Reddedildi (Prova)"
                        RehearsalWarningPhase.IDLE -> ""
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                )

                Text(
                    text = "$contactLabel ($numberMask)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (phase == RehearsalWarningPhase.ACTIVE_WARNING) {
                    // Countdown shown visually; NOT announced every tick for TalkBack comfort
                    Text(
                        text = "Erişilebilir iptal süresi: $remainingSeconds saniye kaldı",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Spacer(Modifier.height(4.dp))

                    // Primary 64dp Cancel Button (distinct from Reject!)
                    SeniorPrimaryButton(
                        text = "Otomatik Cevaplamayı İptal Et",
                        icon = Icons.Rounded.Cancel,
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                        criticalHeight = true,
                        onClick = onCancelAutomation,
                        testTag = "warning_cancel_automation_button"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SeniorOutlinedButton(
                            text = "Manuel Cevapla",
                            icon = Icons.Rounded.Call,
                            contentColor = SafeGreen,
                            borderColor = SafeGreen,
                            criticalHeight = true,
                            onClick = onManualAnswerDemo,
                            modifier = Modifier.weight(1f),
                            testTag = "warning_manual_answer_button"
                        )
                        SeniorOutlinedButton(
                            text = "Reddet",
                            icon = Icons.Rounded.CallEnd,
                            contentColor = MaterialTheme.colorScheme.error,
                            borderColor = MaterialTheme.colorScheme.error,
                            criticalHeight = true,
                            onClick = onManualRejectDemo,
                            modifier = Modifier.weight(1f),
                            testTag = "warning_reject_button"
                        )
                    }
                } else {
                    Text(
                        text = when (phase) {
                            RehearsalWarningPhase.COMPLETED_DEMO ->
                                "Uyarı süresi eksiksiz tamamlandı. Bu güvenli prova sürümünde hiçbir gerçek arama cevaplanmaz."
                            RehearsalWarningPhase.CANCELLED ->
                                "Otomatik cevaplama durduruldu. Normal manuel telefon görüşmesi korunur; zorla kapatma yapılmaz."
                            RehearsalWarningPhase.MANUAL_ANSWERED_DEMO ->
                                "Manuel cevaplama öncelikli olarak çalıştı ve otomasyon iptal edildi."
                            RehearsalWarningPhase.REJECTED_DEMO ->
                                "Reddetme eylemi iptalden ayrı kaydedildi."
                            else -> ""
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                    SeniorPrimaryButton(
                        text = "Provayı Kapat",
                        criticalHeight = true,
                        onClick = onDismissFinished,
                        testTag = "warning_done_close_button"
                    )
                }
            }
        }
    }
}
