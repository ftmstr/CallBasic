package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.EventOutcome
import com.example.data.GuardianEventEntity
import com.example.data.UserPreferences
import com.example.domain.GuardianPolicyConfig
import com.example.ui.DeviceHealthSnapshot
import com.example.ui.components.SeniorCard
import com.example.ui.components.SeniorOutlinedButton
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.components.StatusPill
import com.example.ui.components.formatTurkishTimestamp
import com.example.ui.theme.CallBasicThemeMode
import com.example.ui.theme.SafeGreenContainer
import com.example.ui.theme.SafeOnGreenContainer
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(
    preferences: UserPreferences,
    events: List<GuardianEventEntity>,
    deviceHealth: DeviceHealthSnapshot,
    onSetThemeMode: (CallBasicThemeMode) -> Unit,
    onSetFontScaleBoost: (Float) -> Unit,
    onSetReducedMotion: (Boolean) -> Unit,
    onSetWarningTone: (Boolean) -> Unit,
    onSetVibrate: (Boolean) -> Unit,
    onPreviewWarningCue: () -> Unit,
    onUpdatePolicyConfig: (GuardianPolicyConfig) -> Unit,
    onRefreshHealth: () -> Unit,
    onClearHistory: () -> Unit,
    onClearAllData: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showWipeDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Ayarlar, Sağlık & Gizlilik", style = MaterialTheme.typography.headlineLarge)

        // Appearance & Senior Mode Accessibility
        SeniorCard {
            Text("Görünüm ve Erişilebilirlik", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(10.dp))
            Text("Tema", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.height(6.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CallBasicThemeMode.entries.take(2).forEach { mode ->
                        FilterChip(
                            selected = preferences.themeMode == mode,
                            onClick = { onSetThemeMode(mode) },
                            label = { Text(mode.labelTr) }
                        )
                    }
                }
                FilterChip(
                    selected = preferences.themeMode == CallBasicThemeMode.HIGH_CONTRAST,
                    onClick = { onSetThemeMode(CallBasicThemeMode.HIGH_CONTRAST) },
                    label = { Text(CallBasicThemeMode.HIGH_CONTRAST.labelTr) }
                )
            }

            Spacer(Modifier.height(12.dp))
            Text("Yazı Boyutu Desteği", style = MaterialTheme.typography.labelMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(1.0f to "Normal", 1.15f to "Büyük", 1.3f to "Çok Büyük").forEach { (scale, label) ->
                    FilterChip(
                        selected = kotlin.math.abs(preferences.fontScaleBoost - scale) < 0.05f,
                        onClick = { onSetFontScaleBoost(scale) },
                        label = { Text(label) }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            ToggleRow(
                title = "Az Hareket",
                subtitle = "Ekran geçişlerini sadeleştir",
                checked = preferences.reducedMotion,
                onCheckedChange = onSetReducedMotion
            )
        }

        // Sound & Warning Cues (CB-UX-10)
        SeniorCard {
            Text("Uyarı Sesi ve Titreşim", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(6.dp))
            ToggleRow(
                title = "Yumuşak uyarı sesi",
                subtitle = "Genel zil sesini değiştirmez",
                checked = preferences.warningToneEnabled,
                onCheckedChange = onSetWarningTone
            )
            ToggleRow(
                title = "Titreşim uyarısı",
                subtitle = "Prova uyarısında kısa titreşim",
                checked = preferences.vibrateEnabled,
                onCheckedChange = onSetVibrate
            )
            Spacer(Modifier.height(10.dp))
            SeniorOutlinedButton(
                text = "Uyarı Sesini Dene",
                icon = Icons.Rounded.VolumeUp,
                onClick = onPreviewWarningCue
            )
        }

        // 3/300/5 Timing Proposal (CB-UX-09)
        SeniorCard {
            Text("Guardian Kural Önerileri (3/300/5)", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Text(
                "Arama eşiği: ${preferences.policyConfig.proposedMissThreshold} cevapsız çağrı",
                style = MaterialTheme.typography.bodyLarge
            )
            Slider(
                value = preferences.policyConfig.proposedMissThreshold.toFloat(),
                onValueChange = {
                    onUpdatePolicyConfig(preferences.policyConfig.copy(proposedMissThreshold = it.roundToInt().coerceIn(2, 5)))
                },
                valueRange = 2f..5f,
                steps = 2
            )
            Text(
                "Zaman penceresi: ${preferences.policyConfig.proposedWindowSeconds} saniye",
                style = MaterialTheme.typography.bodyLarge
            )
            Slider(
                value = preferences.policyConfig.proposedWindowSeconds.toFloat(),
                onValueChange = {
                    val snapped = ((it / 60f).roundToInt() * 60).coerceIn(60, 600)
                    onUpdatePolicyConfig(preferences.policyConfig.copy(proposedWindowSeconds = snapped))
                },
                valueRange = 60f..600f,
                steps = 8
            )
            Text(
                "Erişilebilir uyarı süresi: en az ${preferences.policyConfig.proposedWarningSeconds} saniye",
                style = MaterialTheme.typography.bodyLarge
            )
            Slider(
                value = preferences.policyConfig.proposedWarningSeconds.toFloat(),
                onValueChange = {
                    onUpdatePolicyConfig(preferences.policyConfig.copy(proposedWarningSeconds = it.roundToInt().coerceIn(5, 15)))
                },
                valueRange = 5f..15f,
                steps = 9
            )
        }

        // System Health & Zero-Cost Compliance (CB-UX-14, 15, 20)
        SeniorCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Sistem Sağlık & Cihaz", style = MaterialTheme.typography.titleLarge)
                StatusPill(
                    label = "Yerel",
                    icon = Icons.Rounded.HealthAndSafety,
                    containerColor = SafeGreenContainer,
                    contentColor = SafeOnGreenContainer
                )
            }
            Spacer(Modifier.height(10.dp))
            HealthRow("Cihaz", "${deviceHealth.manufacturer} ${deviceHealth.model}")
            HealthRow("Android", "${deviceHealth.androidVersion} (API ${deviceHealth.sdkInt})")
            HealthRow("Ses modu", deviceHealth.audioModeLabelTr)
            HealthRow("SIM / Hat bilgisi", deviceHealth.simHardwareStatusTr)
            HealthRow("INTERNET izni", if (deviceHealth.hasInternetPermission) "VAR" else "YOK (Çevrimdışı)")
            HealthRow("Call Log izni", if (deviceHealth.hasCallLogPermission) "VAR" else "YOK (Play uyumlu)")
            HealthRow("AccessibilityService", if (deviceHealth.hasAccessibilityBinding) "VAR" else "YOK (Güvenli)")
            HealthRow("Maliyet modeli", "0 TL Sunucu · 0 API · 0 Reklam")
            Spacer(Modifier.height(10.dp))
            SeniorOutlinedButton(
                text = "Durumu Yeniden Kontrol Et",
                icon = Icons.Rounded.Refresh,
                onClick = onRefreshHealth
            )
        }

        // Local Masked History (CB-UX-13)
        SeniorCard {
            Text("Yerel Olay Geçmişi (${events.size})", style = MaterialTheme.typography.titleLarge)
            Text(
                "Kişisel numaralar maskelenir; görüşme sesi veya içerik kaydedilmez.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            if (events.isEmpty()) {
                Text(
                    "Henüz kayıtlı olay yok.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                events.take(8).forEachIndexed { idx, ev ->
                    val outcomeLabel = runCatching { EventOutcome.valueOf(ev.outcome).labelTr }.getOrDefault(ev.outcome)
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        Text(
                            text = "${ev.contactLabel} (${ev.numberMask})",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(text = "$outcomeLabel · ${formatTurkishTimestamp(ev.timestampMillis)}", style = MaterialTheme.typography.bodySmall)
                        Text(
                            text = ev.detailTr,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (idx < minOf(events.size, 8) - 1) HorizontalDivider()
                }
                Spacer(Modifier.height(10.dp))
                SeniorOutlinedButton(text = "Sadece Geçmişi Temizle", onClick = onClearHistory)
            }
        }

        // Privacy Wipe & Help Center (CB-UX-17, 18, 20)
        SeniorCard {
            Text("Gizlilik ve Yardım", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(6.dp))
            Text(
                "• CallBasic hiçbir veriyi cihaz dışına göndermez.\n• Otomatik yedekleme (allowBackup) kapalıdır; geri yükleme izinleri kendiliğinden açmaz.\n• Tüm verilerinizi dilediğiniz an kalıcı olarak silebilirsiniz.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(12.dp))
            SeniorPrimaryButton(
                text = "Tüm Yerel Verileri Sil",
                icon = Icons.Rounded.DeleteForever,
                containerColor = MaterialTheme.colorScheme.error,
                onClick = { showWipeDialog = true },
                testTag = "settings_wipe_all_button"
            )
            Spacer(Modifier.height(12.dp))
            StatusPill(
                label = "CallBasic v1.0 · Zero-Cost & Play Creator Uyumlu",
                icon = Icons.Rounded.Shield,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Spacer(Modifier.height(12.dp))
    }

    if (showWipeDialog) {
        AlertDialog(
            onDismissRequest = { showWipeDialog = false },
            title = { Text("Tüm Yerel Verileri Sil", style = MaterialTheme.typography.headlineMedium) },
            text = {
                Text(
                    "Kayıtlı tüm güvenilir kişiler, olay geçmişi ve tercihler cihazınızdan kalıcı olarak silinecektir. Bu işlem geri alınamaz.",
                    style = MaterialTheme.typography.bodyLarge
                )
            },
            confirmButton = {
                SeniorPrimaryButton(
                    text = "Kalıcı Olarak Sil",
                    containerColor = MaterialTheme.colorScheme.error,
                    onClick = {
                        onClearAllData()
                        showWipeDialog = false
                    }
                )
            },
            dismissButton = {
                TextButton(onClick = { showWipeDialog = false }, modifier = Modifier.heightIn(min = 48.dp)) {
                    Text("Vazgeç", style = MaterialTheme.typography.labelLarge)
                }
            }
        )
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun HealthRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.45f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(0.55f)
        )
    }
}
