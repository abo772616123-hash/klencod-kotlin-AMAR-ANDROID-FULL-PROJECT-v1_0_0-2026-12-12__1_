package alamer.com.utils

import android.view.View

/**
 * فرض الاتجاه العربي.
 *
 * التطبيق يفرض RTL بصرياً حتى لو كانت لغة الجهاز إنجليزية،
 * لأن كل الواجهة عربية. الطبقة الأولى هي android:layoutDirection="rtl"
 * في جذر كل تخطيط؛ هذه الأدوات للحالات الديناميكية (عرض مضمّن، حوارات).
 */
object Direction {

    fun forceRtl(vararg views: View) {
        views.forEach { it.layoutDirection = View.LAYOUT_DIRECTION_RTL }
    }

    /** للعناصر التي يجب أن تبقى LTR (أرقام، باركود، تواريخ). */
    fun forceLtr(vararg views: View) {
        views.forEach { it.layoutDirection = View.LAYOUT_DIRECTION_LTR }
    }
}
