# دليل البناء — Klencod IDE

> الهدف: من ملف ZIP إلى APK يعمل، بأقل عدد ممكن من المفاجآت.

---

## 1. قبل الاستيراد

### 1.1 تحقق من المتطلبات

```bash
java -version     # يجب: 17.x
```

إذا كان لديك Java 21 أو 11، **لن يعمل البناء كما هو** — AGP 8.5.2 يحتاج JDK 17.
عيّن `JAVA_HOME` إلى JDK 17:

```bash
export JAVA_HOME=/path/to/jdk-17
export PATH=$JAVA_HOME/bin:$PATH
```

### 1.2 ثبّت مكوّنات Android SDK

```bash
sdkmanager "platforms;android-34" "build-tools;34.0.0" "platform-tools"
```

أو من Android Studio: **SDK Manager → Android 14 (API 34) → Apply**.

### 1.3 ذاكرة ومساحة

| المورد | الحد الأدنى | الموصى به |
|---|---|---|
| RAM | **4 GB** | 8 GB |
| مساحة قرص | 6 GB | 12 GB |

> محاولة بناء فعلية على جهاز بـ 2 GB RAM فشلت بـ `Gradle build daemon disappeared unexpectedly`
> (قتل بسبب نفاد الذاكرة). لا تقع في نفس الفخ.

---

## 2. الاستيراد

### الطريقة أ — Android Studio

1. `File → Open`
2. اختر مجلد **`AMAR-Android`** (المجلد الذي يحتوي `settings.gradle.kts`) — لا تفتح المجلد الأب ولا `app/`.
3. انتظر **Gradle Sync** (أول مرة: 3–10 دقائق، ينزّل ~400 MB).
4. عند رسالة *"Gradle JDK"* → اختر **JDK 17**.

### الطريقة ب — سطر الأوامر

```bash
cd AMAR-Android
./gradlew --version          # تحقق من Gradle 8.14
./gradlew :app:assembleDebug
```

### الطريقة ج — Klencod

1. استورد الأرشيف كـ Gradle Project.
2. اضبط `JAVA_HOME` على JDK 17 داخل إعدادات المشروع.
3. نفّذ Sync.

---

## 3. ترتيب أوامر البناء

| # | الأمر | الغرض | الوقت المتوقع |
|---|---|---|---|
| 1 | `./gradlew --version` | التأكد من Wrapper | 5 ثوان |
| 2 | `./gradlew projects` | فحص صحة الإعدادات | 20 ثانية |
| 3 | `./gradlew :app:assembleDebug` | بناء APK تجريبي | 2–5 دقائق |
| 4 | `./gradlew :app:lintDebug` | فحص ساكن | 1–2 دقيقة |

---

## 4. إذا فشل الـ Sync

الأخطاء المتوقعة وحلولها:

### 4.1 `SDK location not found`

```
export ANDROID_HOME=/path/to/android-sdk
# أو أنشئ local.properties:
echo "sdk.dir=/path/to/android-sdk" > local.properties
```

### 4.2 `Unsupported class file major version`

JDK خاطئ. راجع 1.1. المطلوب **17** تحديداً.

### 4.3 تحذير توافق Kotlin 1.9.20 مع Gradle 8.14

```
Kotlin Gradle plugin 1.9.20 was tested with Gradle up to 8.5.
```

هذا **تحذير لا خطأ** في الغالب. إذا تحوّل إلى خطأ، راجع القسم 6.

### 4.4 `Could not resolve com.android.tools.build:gradle:8.5.2`

تحقق من الوصول إلى `dl.google.com`. في بيئة بلا إنترنت، استخدم مستودعاً محلياً
(`mavenLocal()` أو Nexus) — لكن أول Sync يحتاج إنترنت.

### 4.5 نفاد الذاكرة

قلّل الـ heap في `gradle.properties`:

```properties
org.gradle.jvmargs=-Xmx1024m -XX:MaxMetaspaceSize=512m -Dfile.encoding=UTF-8
```

وأغلق Daemons: `./gradlew --stop`.

---

## 5. التحقق من نجاح البناء

APK موجود في:

```
app/build/outputs/apk/debug/app-debug.apk
```

تحقق:

```bash
# توقيع وبيانات الحزمة
$ANDROID_HOME/build-tools/34.0.0/aapt2 dump badging app/build/outputs/apk/debug/app-debug.apk | head -5
```

يجب أن ترى:

```
package: name='alamer.com.debug' versionCode='1' versionName='0.1.0-shell-debug'
```

> ملاحظة: إصدار debug يحمل لاحقة `.debug` حتى يمكن تثبيته جنباً إلى جنب مع المستقبلي.

---

## 6. خطة بديلة إذا فشل توافق Gradle 8.14

المواصفة المجمّدة تحدد Gradle **8.14**. لكن Kotlin 1.9.20 مُختبَر رسمياً حتى Gradle **8.5**.

إذا فشل البناء بسبب هذا التعارض، فالخياران — **ولا يُنفَّذ أيّهما إلا بقرار موثّق من المالك**:

| الخيار | التغيير | الأثر |
|---|---|---|
| **أ** | خفض Gradle إلى `8.7` (أقل إصدار يقبله AGP 8.5.2) | يخالف "8.14" في المواصفة |
| **ب** | رفع Kotlin إلى `2.0.21` | يخالف "1.9.20" في المواصفة |

**كيف تُنفّذ الخطة أ فوراً:**

```properties
# gradle/wrapper/gradle-wrapper.properties
distributionUrl=https\://services.gradle.org/distributions/gradle-8.7-bin.zip
```

**كيف تُنفّذ الخطة ب فوراً:**

```toml
# gradle/libs.versions.toml
kotlin = "2.0.21"
```

القرار مسجّل كـ `P-10` في تقرير التحقق. **لا تنفّذ أحدهما بصمت.**

---

## 7. بعد البناء

1. ثبّت APK على جهاز أو محاكي API 24+.
2. يجب أن تظهر شاشة واحدة: شعار + لافتة «هيكل تقني أولي» + 13 مجالاً بحالة «قيد التصميم».
3. اضغط أي مجال → تظهر شاشة «قيد الاعتماد» مع معرّف الشاشة.
4. اضغط رجوع → تعود للهيكل.
5. أرسل نتيجة التثبيت إلى Arena قبل بدء مرحلة الشاشات.

---

## 8. جدول الأخطاء المحتملة

| العَرَض | السبب الأرجح | الحل |
|---|---|---|
| Sync دائماً "Downloading…" | شبكة بطيئة | انتظر — أول مرة فقط |
| `Duplicate class` | مكتبة مكرّرة | لا تُضف مكتبات يدوياً — الكتالوج يكفي |
| `AAPT: error: resource not found` | ملف مورد ناقص | أبلغ Arena بالاسم الدقيق |
| `Unresolved reference: R` | Sync فاشل | أصلح Sync أولاً |
| APK يفتح ثم يُغلق فوراً | `AmmarApplication` غير موجود | راجع `AndroidManifest.xml` |
| الواجهة تنعكس يميناً | ✅ متوقع — RTL مفروض | ليس خطأ |
