package com.example.domain

/**
 * Pure deterministic phone number normalization, emergency exclusion, and PII masking helper.
 * Grounded in CallBasic TUR008 & TUR020 privacy-by-design rules (zero network, zero raw log leak).
 */
object PhoneNumberNormalizer {

    private val TURKEY_EMERGENCY_AND_SHORT_CODES = setOf(
        "112", "911", "110", "155", "156", "158", "177", "153", "182", "183", "184", "175"
    )

    data class NormalizationResult(
        val rawInput: String,
        val dialable: String,
        val normalizedKey: String,
        val displayFormatted: String,
        val masked: String,
        val isEmergencyOrShort: Boolean,
        val isValidForDial: Boolean,
        val isValidForTrustedList: Boolean,
        val errorMessageTr: String? = null
    )

    fun isEmergencyNumber(input: String): Boolean {
        val digits = input.filter { it.isDigit() }
        return digits in TURKEY_EMERGENCY_AND_SHORT_CODES
    }

    fun sanitizeDialable(input: String): String {
        val trimmed = input.trim()
        val sb = StringBuilder()
        trimmed.forEachIndexed { idx, ch ->
            when {
                ch.isDigit() -> sb.append(ch)
                ch == '*' || ch == '#' -> sb.append(ch)
                ch == '+' && idx == 0 -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun normalize(input: String): NormalizationResult {
        val dialable = sanitizeDialable(input)
        val digitsOnly = dialable.filter { it.isDigit() }

        if (dialable.isEmpty()) {
            return NormalizationResult(
                rawInput = input,
                dialable = "",
                normalizedKey = "",
                displayFormatted = "",
                masked = "",
                isEmergencyOrShort = false,
                isValidForDial = false,
                isValidForTrustedList = false,
                errorMessageTr = "Lütfen bir numara girin."
            )
        }

        if (digitsOnly in TURKEY_EMERGENCY_AND_SHORT_CODES && dialable == digitsOnly) {
            return NormalizationResult(
                rawInput = input,
                dialable = dialable,
                normalizedKey = "EMG:$dialable",
                displayFormatted = dialable,
                masked = dialable,
                isEmergencyOrShort = true,
                isValidForDial = true,
                isValidForTrustedList = false,
                errorMessageTr = "Acil ve kısa numaralar otomatik cevaplamaya eklenemez."
            )
        }

        // Normalize common Turkish formats -> +90XXXXXXXXXX
        val e164 = when {
            dialable.startsWith("+90") && digitsOnly.length == 12 -> "+$digitsOnly"
            dialable.startsWith("0090") && digitsOnly.length == 14 -> "+${digitsOnly.drop(2)}"
            digitsOnly.startsWith("0") && digitsOnly.length == 11 -> "+90${digitsOnly.drop(1)}"
            digitsOnly.length == 10 && digitsOnly.startsWith("5") -> "+90$digitsOnly"
            digitsOnly.length == 10 && (digitsOnly.startsWith("2") || digitsOnly.startsWith("3") || digitsOnly.startsWith("4")) -> "+90$digitsOnly"
            dialable.startsWith("+") && digitsOnly.length in 8..15 -> "+$digitsOnly"
            digitsOnly.length in 7..15 -> digitsOnly
            else -> ""
        }

        val validTrusted = e164.isNotEmpty() && !dialable.contains('*') && !dialable.contains('#')
        val formatted = if (e164.startsWith("+90") && e164.length == 13) {
            val n = e164.drop(3) // 10 digits
            "+90 ${n.substring(0, 3)} ${n.substring(3, 6)} ${n.substring(6, 8)} ${n.substring(8, 10)}"
        } else {
            dialable
        }

        val masked = mask(e164.ifEmpty { dialable })

        return NormalizationResult(
            rawInput = input,
            dialable = dialable,
            normalizedKey = e164.ifEmpty { dialable },
            displayFormatted = formatted,
            masked = masked,
            isEmergencyOrShort = false,
            isValidForDial = digitsOnly.length >= 3,
            isValidForTrustedList = validTrusted,
            errorMessageTr = if (!validTrusted) "Geçerli bir telefon numarası girin (ör. 05XX XXX XX XX)." else null
        )
    }

    fun mask(normalized: String): String {
        val digits = normalized.filter { it.isDigit() }
        if (digits.length <= 4) return "****"
        return if (normalized.startsWith("+90") && digits.length == 12) {
            val tail = digits.takeLast(4)
            "+90 ${digits[2]}** *** ${tail.substring(0, 2)} ${tail.substring(2, 4)}"
        } else {
            val head = normalized.take(3)
            val tail = normalized.takeLast(2)
            "$head *** **$tail"
        }
    }

    fun formatLiveDialInput(input: String): String {
        val clean = sanitizeDialable(input)
        val digits = clean.filter { it.isDigit() }
        return when {
            clean.startsWith("+90") && digits.length in 3..12 -> {
                val n = digits.drop(2)
                buildString {
                    append("+90")
                    if (n.isNotEmpty()) append(" ").append(n.take(3))
                    if (n.length > 3) append(" ").append(n.substring(3, minOf(6, n.length)))
                    if (n.length > 6) append(" ").append(n.substring(6, minOf(8, n.length)))
                    if (n.length > 8) append(" ").append(n.substring(8, minOf(10, n.length)))
                }
            }
            clean.startsWith("0") && digits.length in 2..11 -> {
                buildString {
                    append(digits.take(4))
                    if (digits.length > 4) append(" ").append(digits.substring(4, minOf(7, digits.length)))
                    if (digits.length > 7) append(" ").append(digits.substring(7, minOf(9, digits.length)))
                    if (digits.length > 9) append(" ").append(digits.substring(9, minOf(11, digits.length)))
                }
            }
            else -> clean
        }
    }
}
