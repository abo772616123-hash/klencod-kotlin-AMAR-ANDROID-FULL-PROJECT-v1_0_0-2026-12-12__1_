# قائمة التحقق — قبل البناء وبعده

> ✅ = متحقَّق فعلياً · ⚠️ = متحقَّق جزئياً · ❌ = لم يُتحقَّق (يحتاج بيئة Klencod)

---

## أ. محتوى الأرشيف

| # | البند | الحالة | الدليل |
|---|---|---|---|
| A1 | ملف ZIP موجود وقابل للفتح | ✅ | `unzip -t` نجح |
| A2 | مجلد المشروع في جذر ZIP | ✅ | `AMAR-Android/` |
| A3 | لا ملفات فارغة (0 بايت) | ✅ | فحص آلي |
| A4 | كل الملفات المطلوبة موجودة | ✅ | فحص آلي مقابل قائمة |
| A5 | لا ملفات بناء مؤقتة داخل ZIP | ✅ | `build/` و `.gradle/` مستبعدة |

## ب. إعدادات Gradle

| # | البند | الحالة |
|---|---|---|
| B1 | `settings.gradle.kts` سليم بنيوياً | ✅ |
| B2 | `build.gradle.kts` الجذر سليم | ✅ |
| B3 | `app/build.gradle.kts` سليم | ⚠️ تحقق ساكن فقط |
| B4 | Version Catalog متوافق مع المراجع | ✅ |
| B5 | `gradle-wrapper.jar` **أصلي** (43,764 بايت، SHA256 موثّق) | ✅ |
| B6 | `gradle-wrapper.properties` يشير إلى 8.14 | ✅ |
| B7 | `gradlew` قابل للتنفيذ (لاحقة +x) | ✅ |
| B8 | `gradlew.bat` موجود | ✅ |
| B9 | **Gradle Sync ناجح** | ❌ **لم يُنفَّذ — لا SDK ولا ذاكرة كافية** |
| B10 | **`assembleDebug` ناجح** | ❌ **لم يُنفَّذ** |

## ج. البيان والموارد

| # | البند | الحالة |
|---|---|---|
| C1 | `namespace` = `applicationId` = `alamer.com` | ✅ |
| C2 | `MainActivity` معلن ومُصدَّر | ✅ |
| C3 | `AmmarApplication` موجود ومطابق للمانيفست | ✅ |
| C4 | كل `R.layout.*` في Kotlin موجود | ✅ فحص آلي |
| C5 | كل `R.id.*` في Kotlin موجود في تخطيطه | ✅ فحص آلي |
| C6 | كل `@string/*` و`@color/*` و`@dimen/*` معرّفة | ✅ فحص آلي |
| C7 | كل `@drawable/*` و`@mipmap/*` موجودة | ✅ فحص آلي |
| C8 | كل `@style/*` مستخدم معرّف | ✅ فحص آلي |
| C9 | لا مراجع `@layout/*` مفقودة | ✅ فحص آلي |
| C10 | ViewBinding مُفعّل | ✅ |
| C11 | `supportsRtl="true"` | ✅ |
| C12 | `layoutDirection="rtl"` في كل التخطيطات | ✅ فحص آلي |
| C13 | لا Splash | ✅ |

## د. الأمان والنظافة

| # | البند | الحالة |
|---|---|---|
| D1 | لا مفاتيح API أو أسرار | ✅ فحص آلي |
| D2 | لا `keystore` أو `local.properties` | ✅ |
| D3 | لا بيانات عملاء أو أسعار حقيقية | ✅ |
| D4 | لا صلاحية إنترنت | ✅ |
| D5 | لا صلاحيات زائدة | ✅ |

## هـ. التوثيق

| # | البند | الحالة |
|---|---|---|
| E1 | `README.md` | ✅ |
| E2 | `BUILD-GUIDE.md` | ✅ |
| E3 | `DEPENDENCIES.md` | ✅ |
| E4 | `PROJECT-STRUCTURE.md` | ✅ |
| E5 | `FILE-OWNERSHIP.md` | ✅ |
| E6 | `ACCEPTANCE-CHECKLIST.md` | ✅ |
| E7 | `KNOWN-LIMITATIONS.md` | ✅ |

---

## و. ما يجب أن يتحقق في Klencod (لا أستطيع التحقق منه)

هذه البنود **لا تُعدّ ناجحة** حتى تُنفَّذ فعلياً على بيئة فيها SDK:

| # | البند | الأمر |
|---|---|---|
| W1 | Sync ناجح | `./gradlew projects` |
| W2 | تجميع Kotlin ناجح | `./gradlew :app:compileDebugKotlin` |
| W3 | دمج الموارد ناجح | `./gradlew :app:mergeDebugResources` |
| W4 | بناء APK ناجح | `./gradlew :app:assembleDebug` |
| W5 | تثبيت وتشغيل | `adb install app/build/outputs/apk/debug/app-debug.apk` |
| W6 | الهوية تظهر صحيحة | بصرياً |
| W7 | RTL منعكس صحيحاً | بصرياً |
| W8 | التنقل يعمل | 13 مجالاً + رجوع |
| W9 | Lint بلا أخطاء حاجزة | `./gradlew :app:lintDebug` |

**أرسل نتيجة W1–W9 إلى Arena قبل بدء مرحلة الشاشات.**
