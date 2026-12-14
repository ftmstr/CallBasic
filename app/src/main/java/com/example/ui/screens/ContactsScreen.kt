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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.PeopleOutline
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LineScope
import com.example.data.TrustedContactEntity
import com.example.domain.PhoneNumberNormalizer
import com.example.ui.components.SeniorCard
import com.example.ui.components.SeniorOutlinedButton
import com.example.ui.components.SeniorPrimaryButton
import com.example.ui.components.StatusPill
import com.example.ui.components.launchSystemDialer
import com.example.ui.theme.SafeGreenContainer
import com.example.ui.theme.SafeOnGreenContainer

@Composable
fun ContactsScreen(
    contacts: List<TrustedContactEntity>,
    onSaveContact: (
        existingId: Long?,
        displayName: String,
        rawNumber: String,
        lineScope: LineScope,
        relationNote: String,
        consentGranted: Boolean,
        onError: (String) -> Unit,
        onSuccess: () -> Unit
    ) -> Unit,
    onRevokeConsent: (TrustedContactEntity) -> Unit,
    onGrantConsent: (TrustedContactEntity) -> Unit,
    onDeleteContact: (TrustedContactEntity) -> Unit,
    onDialLaunched: (String, String?) -> Unit,
    onShowError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAddEditDialog by remember { mutableStateOf(false) }
    var editingContact by remember { mutableStateOf<TrustedContactEntity?>(null) }
    var deleteCandidate by remember { mutableStateOf<TrustedContactEntity?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Güvenilir Kişiler",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Kayıtlar yalnız cihazınızda tutulur. Acil numaralar otomatik listeye eklenemez.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        SeniorPrimaryButton(
            text = "Yeni Güvenilir Kişi Ekle",
            icon = Icons.Rounded.Add,
            onClick = {
                editingContact = null
                showAddEditDialog = true
            },
            testTag = "contacts_add_button"
        )

        if (contacts.isEmpty()) {
            SeniorCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PeopleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Henüz kayıtlı kişi yok",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "İsterseniz aile bireyi veya güvendiğiniz bir numarayı ekleyin. Gerçek kişi bilgisi paylaşmadan Uyarı Provası ekranında sentetik demo kişiyle de test yapabilirsiniz.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(contacts, key = { it.id }) { contact ->
                    TrustedContactCard(
                        contact = contact,
                        onCall = {
                            val ok = launchSystemDialer(context, contact.normalizedNumber)
                            if (ok) onDialLaunched(contact.normalizedNumber, contact.displayName)
                            else onShowError("Telefon uygulaması açılamadı.")
                        },
                        onEdit = {
                            editingContact = contact
                            showAddEditDialog = true
                        },
                        onToggleConsent = {
                            if (contact.ownerConsentGranted) onRevokeConsent(contact)
                            else onGrantConsent(contact)
                        },
                        onDelete = { deleteCandidate = contact }
                    )
                }
                item { Spacer(Modifier.height(12.dp)) }
            }
        }
    }

    if (showAddEditDialog) {
        ContactEditDialog(
            existing = editingContact,
            onDismiss = { showAddEditDialog = false },
            onSave = { name, number, line, note, consent, onErr ->
                onSaveContact(editingContact?.id, name, number, line, note, consent, onErr) {
                    showAddEditDialog = false
                }
            }
        )
    }

    deleteCandidate?.let { victim ->
        AlertDialog(
            onDismissRequest = { deleteCandidate = null },
            title = { Text("Kişiyi Sil", style = MaterialTheme.typography.headlineMedium) },
            text = {
                Text(
                    "${victim.displayName} (${victim.numberMask}) cihazdaki güvenilir listeden silinsin mi?",
                    style = MaterialTheme.typography.bodyLarge
                )
            },
            confirmButton = {
                SeniorPrimaryButton(
                    text = "Evet, Sil",
                    containerColor = MaterialTheme.colorScheme.error,
                    onClick = {
                        onDeleteContact(victim)
                        deleteCandidate = null
                    },
                    testTag = "confirm_delete_contact_button"
                )
            },
            dismissButton = {
                TextButton(
                    onClick = { deleteCandidate = null },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Vazgeç", style = MaterialTheme.typography.labelLarge)
                }
            }
        )
    }
}

@Composable
private fun TrustedContactCard(
    contact: TrustedContactEntity,
    onCall: () -> Unit,
    onEdit: () -> Unit,
    onToggleConsent: () -> Unit,
    onDelete: () -> Unit
) {
    val lineLabel = runCatching { LineScope.valueOf(contact.lineScope).labelTr }.getOrDefault("Belirtilmedi")
    SeniorCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = contact.displayName, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "${contact.numberMask} · $lineLabel",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (contact.relationNote.isNotBlank()) {
                    Text(
                        text = contact.relationNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Row {
                IconButton(onClick = onEdit, modifier = Modifier.size(48.dp)) {
                    Icon(Icons.Rounded.Edit, contentDescription = "Düzenle")
                }
                IconButton(onClick = onDelete, modifier = Modifier.size(48.dp)) {
                    Icon(
                        Icons.Rounded.Delete,
                        contentDescription = stringResource(id = R.string.cd_delete_contact),
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusPill(
                label = if (contact.ownerConsentGranted) "Onaylı (rev ${contact.consentRevision})" else "Onay Yok",
                icon = if (contact.ownerConsentGranted) Icons.Rounded.Shield else Icons.Rounded.Warning,
                containerColor = if (contact.ownerConsentGranted) SafeGreenContainer else MaterialTheme.colorScheme.secondaryContainer,
                contentColor = if (contact.ownerConsentGranted) SafeOnGreenContainer else MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SeniorOutlinedButton(
                text = "Ara",
                icon = Icons.Rounded.Call,
                onClick = onCall,
                modifier = Modifier.weight(1f)
            )
            SeniorOutlinedButton(
                text = if (contact.ownerConsentGranted) "İzni Kaldır" else "Onay Ver",
                onClick = onToggleConsent,
                contentColor = if (contact.ownerConsentGranted) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                borderColor = if (contact.ownerConsentGranted) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline,
                modifier = Modifier.weight(1.3f)
            )
        }
    }
}

@Composable
private fun ContactEditDialog(
    existing: TrustedContactEntity?,
    onDismiss: () -> Unit,
    onSave: (
        name: String,
        number: String,
        line: LineScope,
        note: String,
        consent: Boolean,
        onError: (String) -> Unit
    ) -> Unit
) {
    var name by remember { mutableStateOf(existing?.displayName ?: "") }
    var number by remember { mutableStateOf(existing?.displayFormatted ?: "") }
    var note by remember { mutableStateOf(existing?.relationNote ?: "") }
    var line by remember {
        mutableStateOf(
            existing?.lineScope?.let { runCatching { LineScope.valueOf(it) }.getOrDefault(LineScope.SIM_1) } ?: LineScope.SIM_1
        )
    }
    var consent by remember { mutableStateOf(existing?.ownerConsentGranted ?: false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val previewMask = remember(number) {
        val n = PhoneNumberNormalizer.normalize(number)
        if (n.isEmergencyOrShort) n.errorMessageTr
        else if (n.isValidForTrustedList) "Maskeli görünüm: ${n.masked}"
        else null
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (existing == null) "Yeni Güvenilir Kişi" else "Kişiyi Düzenle",
                style = MaterialTheme.typography.headlineMedium
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it; errorMsg = null },
                    label = { Text("Ad Soyad veya Yakınlık") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("contact_name_input")
                )
                OutlinedTextField(
                    value = number,
                    onValueChange = { number = it; errorMsg = null },
                    label = { Text("Telefon Numarası (ör. 05XX...)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth().testTag("contact_number_input")
                )
                if (previewMask != null) {
                    Text(
                        text = previewMask,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Not (isteğe bağlı)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Hat / SIM Kapsamı", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(LineScope.SIM_1, LineScope.SIM_2).forEach { opt ->
                        FilterChip(
                            selected = line == opt,
                            onClick = { line = opt },
                            label = { Text(opt.labelTr) }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = consent, onCheckedChange = { consent = it })
                    Text(
                        text = "Cihaz sahibi olarak bu numara için prova onayını veriyorum.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                errorMsg?.let { err ->
                    Text(
                        text = err,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            SeniorPrimaryButton(
                text = "Kaydet",
                onClick = {
                    onSave(name, number, line, note, consent) { errorMsg = it }
                },
                testTag = "contact_save_button"
            )
        },
        dismissButton = {
            TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = 48.dp)) {
                Text("Vazgeç", style = MaterialTheme.typography.labelLarge)
            }
        }
    )
}
