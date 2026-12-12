package alamer.com.common

/**
 * تمثيل موحّد لحالات الواجهة الخمس.
 * لا يحتوي أي منطق أعمال — مجرد غلاف للحالة.
 *
 * يقابل الحالات الموثّقة في AMAR-SCREEN-SPECIFICATIONS §1 (حالات موحدة).
 */
sealed interface UiState<out T> {

    /** لم يبدأ التحميل بعد. */
    data object Idle : UiState<Nothing>

    /** جارٍ تحميل البيانات — تُعرض view_state_loading. */
    data object Loading : UiState<Nothing>

    /** بيانات جاهزة للعرض. */
    data class Content<T>(val data: T) : UiState<T>

    /** لا بيانات — تُعرض view_state_empty. */
    data class Empty(val message: String? = null) : UiState<Nothing>

    /**
     * فشل — تُعرض view_state_error.
     * @param code رمز قصير اختياري يُعرض للمستخدم بخط صغير.
     * @param message نص عربي جاهز للعرض (لا رسائل تقنية خامة).
     */
    data class Error(val code: String? = null, val message: String? = null) : UiState<Nothing>
}
