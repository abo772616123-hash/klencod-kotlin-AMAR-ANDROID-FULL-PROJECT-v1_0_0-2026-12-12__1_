package alamer.com.utils

import java.util.Locale

/**
 * الأرقام في التطبيق لاتينية دائماً (0-9).
 *
 * هذا ملف حماية واحد يضمن القاعدة في كل الشاشات:
 *  - أي إدخال قادم من لوحة مفاتيح عربية (٠-٩) يُحوَّل
 *  - أي إخراج يُنسَّق بـ Locale.US لا Locale الافتراضي
 */
object Digits {

    private const val ARABIC_INDIC_ZERO = '\u0660' // ٠
    private const val EXTENDED_ARABIC_ZERO = '\u06F0' // ۰ (فارسية)

    /** يحوّل ٠-٩ و ۰-۹ إلى 0-9. أي محرف آخر يبقى كما هو. */
    fun toWestern(input: String): String {
        val out = StringBuilder(input.length)
        for (ch in input) {
            out.append(
                when (ch) {
                    in ARABIC_INDIC_ZERO..(ARABIC_INDIC_ZERO + 9) ->
                        '0' + (ch - ARABIC_INDIC_ZERO)
                    in EXTENDED_ARABIC_ZERO..(EXTENDED_ARABIC_ZERO + 9) ->
                        '0' + (ch - EXTENDED_ARABIC_ZERO)
                    else -> ch
                }
            )
        }
        return out.toString()
    }

    /** تنسيق مبلغ/سعر بخانتين عشريتين: 61.5 → "61.50" */
    fun money(value: Double): String = String.format(Locale.US, "%.2f", value)

    /** تنسيق كمية دون أصفار زائدة: 2.0 → "2" · 2.50 → "2.5" */
    fun quantity(value: Double, maxDecimals: Int = 3): String {
        val formatted = String.format(Locale.US, "%.${maxDecimals}f", value)
        return if (formatted.contains('.')) {
            formatted.trimEnd('0').trimEnd('.')
        } else {
            formatted
        }
    }

    /** عدد صحيح بفواصل آلاف: 12345 → "12,345" */
    fun count(value: Long): String = String.format(Locale.US, "%,d", value)
}
