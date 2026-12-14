package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Dialpad
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.GuardianPolicyDisplay
import com.example.domain.GuardianPolicyConfig
import com.example.ui.components.OfflineZeroCostBadge
import com.example.ui.components.SeniorCard
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.components.StatusPill
import com.example.ui.theme.SafeGreen
import com.example.ui.theme.SafeGreenContainer
import com.example.ui.theme.SafeOnGreenContainer

@Composable
fun HomeScreen(
    masterRehearsalEnabled: Boolean,
    contactsCount: Int,
    consentedContactsCount: Int,
    recentEventsCount: Int,
    policyConfig: GuardianPolicyConfig,
    onDisableImmediately: () -> Unit,
    onRequestEnable: () -> Unit,
    onNavigateDialer: () -> Unit,
    onNavigateContacts: () -> Unit,
    onNavigateRehearsal: () -> Unit,
    onNavigateSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner with calm abstract shield artwork (ZERO human imagery)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 168.dp),
            shape = RoundedCornerShape(26.dp),
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 2.dp
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = R.drawable.img_guardian_shield_1797235649963),
                    contentDescription = stringResource(id = R.string.cd_app_shield_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xE8063837),
                                    Color(0xB80B5D5B),
                                    Color(0x330B5D5B)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OfflineZeroCostBadge()
                    Text(
                        text = "CallBasic",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color(0xFFFAF8F3)
                    )
                    Text(
                        text = "Güvenli, sade ve tamamen cihazınızda çalışan telefon yardımcısı.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFFE6F2F1)
                    )
                }
            }
        }

        // Primary Live Safety Status Card + 1-Tap Disable (CB-UX-05 & CB-UX-19)
        SeniorCard(
            containerColor = if (masterRehearsalEnabled) {
                SafeGreenContainer
            } else {
                MaterialTheme.colorScheme.surface
            },
            borderColor = if (masterRehearsalEnabled) {
                SafeGreen
            } else {
                MaterialTheme.colorScheme.outline
            }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (masterRehearsalEnabled) {
                            "Prova Modu: AÇIK"
                        } else {
                            "Otomasyon: KAPALI"
                        },
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (masterRehearsalEnabled) {
                            SafeOnGreenContainer
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (masterRehearsalEnabled) {
                            "Yalnızca güvenli simülasyon açıktır; gerçek çağrılar manuel yönetilir."
                        } else {
                            "Varsayılan güvenli durum. Normal manuel telefon kullanımı aktiftir."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (masterRehearsalEnabled) {
                            SafeOnGreenContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
                Spacer(Modifier.size(12.dp))
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            if (masterRehearsalEnabled) SafeGreen else MaterialTheme.colorScheme.surfaceVariant
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (masterRehearsalEnabled) Icons.Rounded.VerifiedUser else Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = if (masterRehearsalEnabled) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            if (masterRehearsalEnabled) {
                SeniorPrimaryButton(
                    text = "Tek Dokunuşla Kapat",
                    icon = Icons.Rounded.PowerSettingsNew,
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                    criticalHeight = true,
                    onClick = onDisableImmediately,
                    testTag = "home_disable_button"
                )
            } else {
                SeniorPrimaryButton(
                    text = "Açık Onay ile Prova Modunu Aç",
                    icon = Icons.Rounded.Shield,
                    criticalHeight = true,
                    onClick = onRequestEnable,
                    testTag = "home_enable_button"
                )
            }
        }

        // Quick 2x2 Senior Mode Actions
        Text(
            text = "Hızlı İşlemler",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = 4.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionTile(
                title = "Telefon",
                subtitle = "Büyük tuş takımı",
                icon = Icons.Rounded.Dialpad,
                onClick = onNavigateDialer,
                modifier = Modifier.weight(1f),
                testTag = "home_tile_dialer"
            )
            QuickActionTile(
                title = "Kişiler",
                subtitle = "$consentedContactsCount onaylı / $contactsCount kayıt",
                icon = Icons.Rounded.People,
                onClick = onNavigateContacts,
                modifier = Modifier.weight(1f),
                testTag = "home_tile_contacts"
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionTile(
                title = "Uyarı Provası",
                subtitle = GuardianPolicyDisplay.formatSummary(policyConfig),
                icon = Icons.Rounded.NotificationsActive,
                onClick = onNavigateRehearsal,
                modifier = Modifier.weight(1f),
                testTag = "home_tile_rehearsal"
            )
            QuickActionTile(
                title = "Sağlık & Ayar",
                subtitle = "$recentEventsCount yerel kayıt",
                icon = Icons.Rounded.HealthAndSafety,
                onClick = onNavigateSettings,
                modifier = Modifier.weight(1f),
                testTag = "home_tile_settings"
            )
        }

        // Active Safety Policy Summary
        SeniorCard(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Text(
                text = "Etkin Güvenlik Kuralları",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "• Kural önerisi: ${policyConfig.proposedMissThreshold} cevapsız çağrı / ${policyConfig.proposedWindowSeconds} sn pencere / ${policyConfig.proposedWarningSeconds} sn uyarı.",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "• İnternet izni, bulut hesabı, reklam ve yapay zekâ API'si yoktur.",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "• Acil numaralar (112 vb.) her zaman sistem telefon yolunu kullanır.",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    Surface(
        modifier = modifier
            .heightIn(min = 128.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
