package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.GuardianPolicyConfig
import com.example.ui.theme.CallBasicThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.callBasicDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "callbasic_ui_prefs"
)

data class UserPreferences(
    val themeMode: CallBasicThemeMode = CallBasicThemeMode.LIGHT,
    val fontScaleBoost: Float = 1.0f,
    val reducedMotion: Boolean = false,
    val warningToneEnabled: Boolean = true,
    val vibrateEnabled: Boolean = true,
    val policyConfig: GuardianPolicyConfig = GuardianPolicyConfig()
)

/**
 * Non-authorizing presentation & rehearsal parameter storage only.
 * Per CallBasic TUR020: consent and automation master enable are NEVER auto-enabled from DataStore.
 */
class SettingsDataStore(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE_BOOST = floatPreferencesKey("font_scale_boost")
        val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        val WARNING_TONE = booleanPreferencesKey("warning_tone")
        val VIBRATE = booleanPreferencesKey("vibrate")
        val MISS_THRESHOLD = intPreferencesKey("miss_threshold")
        val WINDOW_SECONDS = intPreferencesKey("window_seconds")
        val WARNING_SECONDS = intPreferencesKey("warning_seconds")
    }

    val preferencesFlow: Flow<UserPreferences> = context.callBasicDataStore.data.map { prefs ->
        val mode = prefs[Keys.THEME_MODE]?.let {
            runCatching { CallBasicThemeMode.valueOf(it) }.getOrDefault(CallBasicThemeMode.LIGHT)
        } ?: CallBasicThemeMode.LIGHT

        UserPreferences(
            themeMode = mode,
            fontScaleBoost = (prefs[Keys.FONT_SCALE_BOOST] ?: 1.0f).coerceIn(1.0f, 1.3f),
            reducedMotion = prefs[Keys.REDUCED_MOTION] ?: false,
            warningToneEnabled = prefs[Keys.WARNING_TONE] ?: true,
            vibrateEnabled = prefs[Keys.VIBRATE] ?: true,
            policyConfig = GuardianPolicyConfig(
                proposedMissThreshold = (prefs[Keys.MISS_THRESHOLD] ?: 3).coerceIn(2, 5),
                proposedWindowSeconds = (prefs[Keys.WINDOW_SECONDS] ?: 300).coerceIn(60, 600),
                proposedWarningSeconds = (prefs[Keys.WARNING_SECONDS] ?: 5).coerceIn(5, 15)
            )
        )
    }

    suspend fun setThemeMode(mode: CallBasicThemeMode) {
        context.callBasicDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFontScaleBoost(scale: Float) {
        context.callBasicDataStore.edit { it[Keys.FONT_SCALE_BOOST] = scale.coerceIn(1.0f, 1.3f) }
    }

    suspend fun setReducedMotion(enabled: Boolean) {
        context.callBasicDataStore.edit { it[Keys.REDUCED_MOTION] = enabled }
    }

    suspend fun setWarningTone(enabled: Boolean) {
        context.callBasicDataStore.edit { it[Keys.WARNING_TONE] = enabled }
    }

    suspend fun setVibrate(enabled: Boolean) {
        context.callBasicDataStore.edit { it[Keys.VIBRATE] = enabled }
    }

    suspend fun setPolicyConfig(config: GuardianPolicyConfig) {
        context.callBasicDataStore.edit {
            it[Keys.MISS_THRESHOLD] = config.proposedMissThreshold.coerceIn(2, 5)
            it[Keys.WINDOW_SECONDS] = config.proposedWindowSeconds.coerceIn(60, 600)
            it[Keys.WARNING_SECONDS] = config.proposedWarningSeconds.coerceIn(5, 15)
        }
    }

    suspend fun clearAll() {
        context.callBasicDataStore.edit { it.clear() }
    }
}
