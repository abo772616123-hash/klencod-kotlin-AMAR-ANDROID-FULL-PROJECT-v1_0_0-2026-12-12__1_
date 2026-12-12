# ===========================================================================
#  قواعد ProGuard/R8 — مشروع العامر
#  ملاحظة: التصغير معطّل حالياً (isMinifyEnabled = false).
#  القواعد محفوظة للاستخدام عند تفعيله في مرحلة لاحقة.
# ===========================================================================

# حفظ أسماء الفئات العامة المستخدمة عبر الانعكاس (لا يوجد حالياً)
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes InnerClasses
-keepattributes EnclosingMethod

# Kotlin
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**

# AndroidX / Material
-dontwarn androidx.**
-keep class androidx.viewbinding.** { *; }

# ViewBinding المولّد
-keep class alamer.com.databinding.** { *; }

# إزالة السجلات في الإصدار النهائي
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
}
