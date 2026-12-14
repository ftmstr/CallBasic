package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.components.SeniorPrimaryButton

/**
 * CB-UX-03 Explicit Owner Consent Dialog.
 * All checkboxes start UNCHECKED; enabling requires deliberate confirmation by device owner.
 */
@Composable
fun ExplicitConsentDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    var ackRehearsalOnly by remember { mutableStateOf(false) }
    var ackInstantDisable by remember { mutableStateOf(false) }
    var ackOwnerOnly by remember { mutableStateOf(false) }
    val allChecked = ackRehearsalOnly && ackInstantDisable && ackOwnerOnly

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Açık Onay (Cihaz Sahibi)",
                style = MaterialTheme.typography.headlineMedium
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "CallBasic güvenlik gereği varsayılan olarak kapalıdır. Prova modunu açmadan önce aşağıdaki maddeleri okuyup onaylayın:",
                    style = MaterialTheme.typography.bodyMedium
                )
                ConsentCheckRow(
                    checked = ackRehearsalOnly,
                    text = "Bu sürüm yalnızca güvenli Prova Modu çalıştırır; gerçek telefon çağrılarını gizlice cevaplamaz veya kesmez.",
                    onToggle = { ackRehearsalOnly = !ackRehearsalOnly },
                    testTag = "consent_check_rehearsal"
                )
                ConsentCheckRow(
                    checked = ackInstantDisable,
                    text = "Otomatik cevaplamayı istediğim an tek dokunuşla ve onaysız kapatabileceğimi biliyorum.",
                    onToggle = { ackInstantDisable = !ackInstantDisable },
                    testTag = "consent_check_disable"
                )
                ConsentCheckRow(
                    checked = ackOwnerOnly,
                    text = "Cihaz sahibi benim; başka biri adına veya acil numaralar için onay vermiyorum.",
                    onToggle = { ackOwnerOnly = !ackOwnerOnly },
                    testTag = "consent_check_owner"
                )
            }
        },
        confirmButton = {
            SeniorPrimaryButton(
                text = "Prova Modunu Etkinleştir",
                enabled = allChecked,
                onClick = onConfirm,
                testTag = "consent_confirm_button"
            )
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("consent_cancel_button")
            ) {
                Text("Onay Vermeden Çık", style = MaterialTheme.typography.labelLarge)
            }
        }
    )
}

@Composable
private fun ConsentCheckRow(
    checked: Boolean,
    text: String,
    onToggle: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .clickable(onClick = onToggle)
            .padding(vertical = 4.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.Top
    ) {
        Checkbox(checked = checked, onCheckedChange = { onToggle() })
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
        )
    }
}
