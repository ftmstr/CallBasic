package com.example.domain

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

/**
 * Bounded, safe local warning cue player for rehearsal mode.
 * Never modifies global ringtone volume (no global ring write, no parallel playback).
 */
class WarningAlertPlayer(private val context: Context) {
    private var toneGenerator: ToneGenerator? = null

    fun playWarningCue(playTone: Boolean, vibrate: Boolean) {
        stop()
        if (playTone) {
            try {
                // Soft notification stream cue — never changes system volume
                toneGenerator = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 60).also {
                    it.startTone(ToneGenerator.TONE_PROP_BEEP2, 320)
                }
            } catch (_: Throwable) {
                // Gracefully degrade on devices/emulators without audio sink
            }
        }
        if (vibrate) {
            try {
                val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    val manager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                    manager?.defaultVibrator
                } else {
                    @Suppress("DEPRECATION")
                    context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                }
                if (vibrator?.hasVibrator() == true) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        vibrator.vibrate(VibrationEffect.createOneShot(180L, VibrationEffect.DEFAULT_AMPLITUDE))
                    } else {
                        @Suppress("DEPRECATION")
                        vibrator.vibrate(180L)
                    }
                }
            } catch (_: Throwable) {
                // Ignore if device lacks vibrator hardware
            }
        }
    }

    fun stop() {
        try {
            toneGenerator?.stopTone()
            toneGenerator?.release()
        } catch (_: Throwable) {
        } finally {
            toneGenerator = null
        }
    }
}
