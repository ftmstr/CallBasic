package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Dialpad
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Dialpad
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.CallBasicViewModel
import com.example.ui.screens.ContactsScreen
import com.example.ui.screens.DialerScreen
import com.example.ui.screens.ExplicitConsentDialog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RehearsalScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.CallBasicTheme

private enum class CallBasicRoute(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME("home", R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    DIALER("dialer", R.string.nav_dialer, Icons.Rounded.Dialpad, Icons.Outlined.Dialpad, "nav_dialer"),
    CONTACTS("contacts", R.string.nav_contacts, Icons.Rounded.People, Icons.Outlined.People, "nav_contacts"),
    REHEARSAL("rehearsal", R.string.nav_rehearsal, Icons.Rounded.NotificationsActive, Icons.Outlined.NotificationsActive, "nav_rehearsal"),
    SETTINGS("settings", R.string.nav_settings, Icons.Rounded.Settings, Icons.Outlined.Settings, "nav_settings")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: CallBasicViewModel = viewModel(
                factory = CallBasicViewModel.Factory(application)
            )
            CallBasicApp(viewModel = viewModel)
        }
    }
}

@Composable
private fun CallBasicApp(viewModel: CallBasicViewModel) {
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val contacts by viewModel.contacts.collectAsStateWithLifecycle()
    val events by viewModel.events.collectAsStateWithLifecycle()
    val masterEnabled by viewModel.masterRehearsalEnabled.collectAsStateWithLifecycle()
    val showConsent by viewModel.showConsentDialog.collectAsStateWithLifecycle()
    val dialerInput by viewModel.dialerInput.collectAsStateWithLifecycle()
    val rehearsal by viewModel.rehearsal.collectAsStateWithLifecycle()
    val deviceHealth by viewModel.deviceHealth.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearMessage()
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: CallBasicRoute.HOME.route

    val navigateTo: (CallBasicRoute) -> Unit = { dest ->
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    CallBasicTheme(
        themeMode = preferences.themeMode,
        fontScaleBoost = preferences.fontScaleBoost
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    if (!useRail) {
                        NavigationBar {
                            CallBasicRoute.entries.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTo(item) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(item.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(item.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail {
                            CallBasicRoute.entries.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTo(item) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = stringResource(item.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(item.labelRes),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = CallBasicRoute.HOME.route,
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 680.dp)
                        ) {
                            composable(CallBasicRoute.HOME.route) {
                                HomeScreen(
                                    masterRehearsalEnabled = masterEnabled,
                                    contactsCount = contacts.size,
                                    consentedContactsCount = contacts.count { it.ownerConsentGranted },
                                    recentEventsCount = events.size,
                                    policyConfig = preferences.policyConfig,
                                    onDisableImmediately = viewModel::disableMasterImmediately,
                                    onRequestEnable = viewModel::requestEnableRehearsal,
                                    onNavigateDialer = { navigateTo(CallBasicRoute.DIALER) },
                                    onNavigateContacts = { navigateTo(CallBasicRoute.CONTACTS) },
                                    onNavigateRehearsal = { navigateTo(CallBasicRoute.REHEARSAL) },
                                    onNavigateSettings = { navigateTo(CallBasicRoute.SETTINGS) }
                                )
                            }
                            composable(CallBasicRoute.DIALER.route) {
                                DialerScreen(
                                    dialerInput = dialerInput,
                                    contacts = contacts,
                                    onAppendDigit = viewModel::appendDialDigit,
                                    onDeleteDigit = viewModel::deleteLastDialDigit,
                                    onClear = viewModel::clearDialInput,
                                    onDialLaunched = viewModel::logManualDialLaunched,
                                    onShowError = viewModel::showMessage
                                )
                            }
                            composable(CallBasicRoute.CONTACTS.route) {
                                ContactsScreen(
                                    contacts = contacts,
                                    onSaveContact = viewModel::saveTrustedContact,
                                    onRevokeConsent = viewModel::revokeContactConsent,
                                    onGrantConsent = viewModel::grantContactConsent,
                                    onDeleteContact = viewModel::deleteContact,
                                    onDialLaunched = viewModel::logManualDialLaunched,
                                    onShowError = viewModel::showMessage
                                )
                            }
                            composable(CallBasicRoute.REHEARSAL.route) {
                                val decision = viewModel.evaluateCurrentDecision(rehearsal.nowElapsedMs)
                                RehearsalScreen(
                                    masterEnabled = masterEnabled,
                                    contacts = contacts,
                                    policyConfig = preferences.policyConfig,
                                    rehearsal = rehearsal,
                                    decision = decision,
                                    onRequestEnable = viewModel::requestEnableRehearsal,
                                    onDisableImmediately = viewModel::disableMasterImmediately,
                                    onSelectContact = viewModel::selectRehearsalContact,
                                    onUseSyntheticDemo = viewModel::toggleSyntheticDemoContact,
                                    onToggleLineMismatch = viewModel::setSimulateLineMismatch,
                                    onSimulateMissedCall = viewModel::simulateMissedCall,
                                    onSimulateRebootReset = viewModel::simulateRebootEpochReset,
                                    onSimulateEmergencyAttempt = viewModel::simulateEmergencyTestAttempt,
                                    onResetRehearsal = viewModel::resetRehearsal,
                                    onCancelActiveWarning = viewModel::cancelActiveWarning,
                                    onManualAnswerDemo = viewModel::manualAnswerDemo,
                                    onManualRejectDemo = viewModel::manualRejectDemo,
                                    onDismissWarningDialog = viewModel::dismissRehearsalDialog
                                )
                            }
                            composable(CallBasicRoute.SETTINGS.route) {
                                SettingsScreen(
                                    preferences = preferences,
                                    events = events,
                                    deviceHealth = deviceHealth,
                                    onSetThemeMode = viewModel::setThemeMode,
                                    onSetFontScaleBoost = viewModel::setFontScaleBoost,
                                    onSetReducedMotion = viewModel::setReducedMotion,
                                    onSetWarningTone = viewModel::setWarningTone,
                                    onSetVibrate = viewModel::setVibrate,
                                    onPreviewWarningCue = viewModel::previewWarningCue,
                                    onUpdatePolicyConfig = viewModel::updatePolicyConfig,
                                    onRefreshHealth = viewModel::refreshDeviceHealth,
                                    onClearHistory = viewModel::clearHistoryOnly,
                                    onClearAllData = viewModel::clearAllLocalData
                                )
                            }
                        }
                    }
                }
            }

            if (showConsent) {
                ExplicitConsentDialog(
                    onDismiss = viewModel::dismissConsentDialog,
                    onConfirm = viewModel::confirmExplicitConsentAndEnable
                )
            }
        }
    }
}
