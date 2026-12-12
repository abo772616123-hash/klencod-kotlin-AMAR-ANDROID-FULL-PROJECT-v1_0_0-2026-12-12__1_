package alamer.com

import android.app.Application
import android.util.Log

/**
 * نقطة تهيئة التطبيق.
 *
 * ملاحظة معمارية: لا نغيّر Locale الافتراضي هنا.
 * الاتجاه العربي مفروض بصرياً عبر layoutDirection في كل تخطيط (RTL)،
 * والأرقام تُنسَّق دائماً بالنظام اللاتيني عبر [alamer.com.utils.Digits].
 * تغيير Locale كان سيغيّر تنسيق التواريخ والأرقام تلقائياً إلى العربية،
 * وهو ما تمنعه المواصفات (أرقام 0-9 دائماً).
 */
class AmmarApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "AmmarApplication started")
    }

    private companion object {
        const val TAG = "AmmarApp"
    }
}
