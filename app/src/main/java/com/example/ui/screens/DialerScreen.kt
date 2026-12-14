package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.TrustedContactEntity
import com.example.domain.PhoneNumberNormalizer
import com.example.ui.components.InfoBanner
import com.example.ui.components.SeniorCard
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.components.StatusPill
import com.example.ui.components.launchSystemDialer
import com.example.ui.theme.SafeGreen
import com.example.ui.theme.SafeGreenContainer
import com.example.ui.theme.SafeOnGreenContainer

@Composable
fun DialerScreen(
    dialerInput: String,
    contacts: List<TrustedContactEntity>,
    onAppendDigit: (String) -> Unit,
    onDeleteDigit: () -> Unit,
    onClear: () -> Unit,
    onDialLaunched: (String, String?) -> Unit,
    onShowError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val normalized = PhoneNumberNormalizer.normalize(dialerInput)
    val matchedContact = if (normalized.normalizedKey.isNotEmpty() && !normalized.isEmergencyOrShort) {
        contacts.firstOrNull { it.normalizedNumber == normalized.normalizedKey }
    } else null

    val keypadRows = listOf(
        listOf("1" to "", "2" to "ABC", "3" to "DEF"),
        listOf("4" to "GHI", "5" to "JKL", "6" to "MNO"),
        listOf("7" to "PQRS", "8" to "TUV", "9" to "WXYZ"),
        listOf("*" to "", "0" to "+", "#" to "")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Telefon Tuş Takımı",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Arama, izin gerektirmeyen sistem telefon ekranını açar ve siz onaylarsınız.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Number Display Card
        SeniorCard(
            containerColor = MaterialTheme.colorScheme.surface,
            borderColor = if (normalized.isEmergencyOrShort) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (dialerInput.isEmpty()) "Numara girin" else PhoneNumberNormalizer.formatLiveDialInput(dialerInput),
                    style = MaterialTheme.typography.displaySmall,
                    color = if (dialerInput.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
                if (dialerInput.isNotEmpty()) {
                    IconButton(
                        onClick = onDeleteDigit,
                        modifier = Modifier
                            .size(52.dp)
                            .testTag("dialer_backspace_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Backspace,
                            contentDescription = stringResource(id = R.string.cd_clear_digit),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            if (matchedContact != null) {
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                    StatusPill(
                        label = "Güvenilir Kişi: ${matchedContact.displayName}",
                        icon = Icons.Rounded.Shield,
                        containerColor = SafeGreenContainer,
                        contentColor = SafeOnGreenContainer
                    )
                }
            } else if (normalized.isEmergencyOrShort) {
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                    StatusPill(
                        label = "Acil numara · Doğrudan sistem arama yolu",
                        icon = Icons.Rounded.Warning,
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }

        // Tactile Senior Keypad (64dp+ tall targets!)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            keypadRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { (digit, letters) ->
                        DialKeyButton(
                            digit = digit,
                            letters = letters,
                            onClick = { onAppendDigit(digit) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (dialerInput.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .size(width = 76.dp, height = 64.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onClear)
                        .testTag("dialer_clear_button"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Clear,
                            contentDescription = "Numarayı temizle",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
            SeniorPrimaryButton(
                text = if (normalized.isEmergencyOrShort) "Sistemde $dialerInput Ara" else "Ara",
                icon = Icons.Rounded.Call,
                criticalHeight = true,
                enabled = normalized.isValidForDial,
                containerColor = if (normalized.isEmergencyOrShort) MaterialTheme.colorScheme.error else SafeGreen,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                onClick = {
                    val ok = launchSystemDialer(context, dialerInput)
                    if (ok) {
                        onDialLaunched(dialerInput, matchedContact?.displayName)
                    } else {
                        onShowError("Telefon uygulaması açılamadı.")
                    }
                },
                modifier = Modifier.weight(1f),
                testTag = "dialer_call_button"
            )
        }

        InfoBanner(
            text = "CallBasic gizlice arama başlatmaz. 'Ara' düğmesi yalnızca cihazın kendi telefon uygulamasını bu numarayla açar."
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun DialKeyButton(
    digit: String,
    letters: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 66.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("dial_key_$digit"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = digit,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            if (letters.isNotEmpty()) {
                Text(
                    text = letters,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
