# الاعتماديات — القائمة الكاملة والمبرَّرة

> **القاعدة:** لا مكتبة تدخل المشروع بلا سبب مكتوب هنا. ولا إصدار يُثبَّت خارج `gradle/libs.versions.toml`.

---

## 1. الأدوات (Plugins)

| # | الأداة | الإصدار | لماذا | المصدر | يحتاج إنترنت للـ Sync |
|---|---|---|---|---|---|
| 1 | Android Gradle Plugin | **8.5.2** | مجمّد بالمواصفة المعتمدة | `google()` | ✅ |
| 2 | Kotlin Android Plugin | **1.9.20** | مجمّد بالمواصفة المعتمدة | `mavenCentral()` | ✅ |
| 3 | Gradle | **8.14** | مجمّد بالمواصفة | Wrapper | ✅ (أول مرة) |
| 4 | JDK | **17** | يفرضه AGP 8.5.2 | يوفرها Klencod | ❌ |

---

## 2. مكتبات التشغيل (implementation)

| # | المكتبة | الإصدار | لماذا نحتاجها فعلاً | حجم تقريبي |
|---|---|---|---|---|
| 1 | `androidx.core:core-ktx` | 1.13.1 | امتدادات Kotlin على `android.*` الأساسية | 1.2 MB |
| 2 | `androidx.appcompat:appcompat` | 1.7.0 | `AppCompatActivity` + دعم مظهري للثيمات | 1.5 MB |
| 3 | `androidx.activity:activity-ktx` | 1.9.3 | `OnBackPressedDispatcher` (إدارة زر الرجوع) | 60 KB |
| 4 | `androidx.fragment:fragment-ktx` | 1.8.5 | إدارة الشاشات + معاملات آمنة | 350 KB |
| 5 | `androidx.constraintlayout:constraintlayout` | 2.1.4 | تخطيطات دقيقة على مقاسات شاشات مختلفة | 400 KB |
| 6 | `androidx.lifecycle:lifecycle-viewmodel-ktx` | 2.8.7 | الطبقة الوسطى MVVM (🟪 P-002) | 100 KB |
| 7 | `androidx.lifecycle:lifecycle-runtime-ktx` | 2.8.7 | ربط دورة الحياة بالنطاقات | 80 KB |
| 8 | `androidx.annotation` | 1.9.1 | وسوم `@StringRes` / `@DrawableRes` | 30 KB |
| 9 | `com.google.android.material:material` | 1.12.0 | كل المكوّنات: `MaterialButton` · `MaterialCardView` · `TextInputLayout` · الحوارات | 1.8 MB |

**الإجمالي التقريبي: ~5.5 MB** قبل تقليص الموارد.

---

## 3. مكتبات الاختبار (test / androidTest)

| # | المكتبة | الإصدار | الغرض |
|---|---|---|---|
| 1 | `junit:junit` | 4.13.2 | اختبارات وحدة |
| 2 | `androidx.test.ext:junit` | 1.2.1 | اختبارات أجهزة |
| 3 | `androidx.test.espresso:espresso-core` | 3.6.1 | تفاعل مع الواجهة |

⚠️ **لا توجد أي اختبارات مكتوبة بعد** — المكتبات جاهزة للمرحلة القادمة فقط.

---

## 4. مكتبات مرفوضة — ولماذا

| المكتبة | لماذا رُفضت |
|---|---|
| `androidx.navigation` | لا حاجة لها. التنقّل اليدوي عبر `FragmentManager` يكفي لـ122 شاشة ويكلّف صفر اعتماديات (انظر D-02) |
| `Room` / `SQLDelight` | 🚫 محجوب بـ `C-05` — لا قاعدة بيانات قبل اعتماد التصميم |
| `Retrofit` / `OkHttp` | 🚫 التطبيق Local-first بلا إنترنت. لا شبكة في المواصفات |
| `Coil` / `Glide` | لا صور شبكية. الأيقونات Vector محلية |
| `Hilt` / `Koin` | حقن تبعية غير مبرَّر لحجم هذا المشروع حالياً |
| `ZXing` / `ML Kit` | 🚫 الباركود لم يُعتمد بعد (`Q-017`). تُضاف عند تنفيذ `SCR-BCD-01` |
| `DataStore` / `SharedPreferences` | لا توجد إعدادات محفوظة بعد |
| `Firebase` | 🚫 لا سحابة ولا تحليلات — خصوصية بيانات المخبز |

---

## 5. مصفوفة التوافق

| المكوّن | يعمل مع | ملاحظة |
|---|---|---|
| AGP 8.5.2 | Gradle **8.7 → 8.x** | يتطلب JDK 17 · compileSdk 34 |
| Kotlin 1.9.20 | Gradle **6.8.3 → 8.5** (مُختبَر) | ⚠️ انظر التحذير أدناه |
| Compose | — | ❌ غير مستخدم (XML Views إلزامي) |
| Material 1.12.0 | AGP 8.5.2 · compileSdk 34 | ✅ |

### ⚠️ تحذير توافق حقيقي (لم أخفِه)

المواصفة المجمّدة تطلب **Gradle 8.14** و **Kotlin 1.9.20** معاً.
لكن Kotlin 1.9.20 مُختبَر رسمياً حتى Gradle **8.5** فقط.

| الاحتمال | التقدير |
|---|---|
| يعمل مع تحذير فقط | **70%** |
| يفشل بـ `Unsupported Gradle version` | 25% |
| يفشل بخطأ آخر | 5% |

**لم أتحقق تجريبياً** (لا يمكن تشغيل Gradle Sync في بيئتي — انظر `KNOWN-LIMITATIONS` KL-01).
الخطط البديلة مجهّزة في `BUILD-GUIDE.md` القسم 6. **لا تُغيَّر المواصفة إلا بقرار المالك.**

---

## 6. ما يحتاجه Klencod ولم يُضمَّن في ZIP

| المكوّن | الحجم | لماذا لم يُضمَّن |
|---|---|---|
| Android SDK Platform 34 | ~60 MB | يُثبَّت عبر `sdkmanager` |
| Build-Tools 34.0.0 | ~55 MB | يُثبَّت عبر `sdkmanager` |
| Platform-Tools | ~10 MB | `adb` |
| توزيعة Gradle 8.14 | 137 MB | ينزّلها Wrapper تلقائياً |
| مكتبات الاعتماديات | ~400 MB | Gradle ينزّلها عند Sync |
| JDK 17 | ~180 MB | يوفرها نظام التشغيل |

**حجم الـ ZIP صغير عمداً** — كل ما فيه نص قابل للقراءة والمراجعة.
