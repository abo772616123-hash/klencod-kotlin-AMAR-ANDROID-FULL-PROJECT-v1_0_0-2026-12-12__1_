# هيكل المشروع

```
AMAR-Android/
│
├── settings.gradle.kts           تعريف المشروع والمستودعات + تضمين :app
├── build.gradle.kts              تعريف الإضافات فقط (apply false)
├── gradle.properties             أعلام البناء وذاكرة JVM
├── gradlew                       سكربت Gradle لـ Linux/macOS  ← أصلي
├── gradlew.bat                   سكربت Gradle لـ Windows      ← أصلي
├── .gitignore                    ما لا يُرفع لمستودع Git
│
├── gradle/
│   ├── libs.versions.toml        ★ مصدر الحقيقة الوحيد لكل إصدار
│   └── wrapper/
│       ├── gradle-wrapper.jar          ← أصلي 43,764 بايت (SHA256 موثّق)
│       └── gradle-wrapper.properties   ← يوجّه إلى توزيعة 8.14
│
├── README.md                     نظرة عامة والبدء السريع
├── BUILD-GUIDE.md                خطوات البناء وحل المشاكل
├── DEPENDENCIES.md               كل مكتبة وسببها
├── PROJECT-STRUCTURE.md          هذا الملف
├── FILE-OWNERSHIP.md             من يملك ماذا
├── ACCEPTANCE-CHECKLIST.md       قائمة التحقق
├── KNOWN-LIMITATIONS.md          القيود المعروفة
│
└── app/
    ├── build.gradle.kts          إعداد وحدة التطبيق + الاعتماديات
    ├── proguard-rules.pro        قواعد التصغير (معطّل حالياً)
    │
    └── src/main/
        │
        ├── AndroidManifest.xml
        │
        ├── java/alamer/com/                  ← كود Kotlin
        │   │
        │   ├── AmmarApplication.kt           نقطة تهيئة التطبيق
        │   ├── MainActivity.kt               النشاط الوحيد + إدارة زر الرجوع
        │   │
        │   ├── common/
        │   │   ├── BaseFragment.kt           أساس كل الشاشات (ViewBinding آمن)
        │   │   └── UiState.kt                الحالات الخمس الموحدة
        │   │
        │   ├── navigation/
        │   │   ├── ScreenKey.kt              ثوابت شاشات الـ13 مجالاً
        │   │   └── Navigator.kt              تنقّل يدوي مركزي
        │   │
        │   ├── utils/
        │   │   ├── Digits.kt                 ★ كل تنسيق رقمي يمر من هنا
        │   │   └── Direction.kt              فرض RTL/LTR ديناميكياً
        │   │
        │   └── ui/
        │       ├── shell/ShellFragment.kt        هيكل تقني مؤقت
        │       └── placeholder/PlaceholderFragment.kt  شاشة غير معتمد
        │
        └── res/                              ← الموارد
            │
            ├── layout/
            │   ├── activity_main.xml         حاوية النشاط الوحيد
            │   ├── fragment_shell.xml        الهيكل التقني
            │   ├── fragment_placeholder.xml  الشاشة المؤقتة
            │   ├── view_app_bar.xml          ★ CMP-01 شريط العنوان
            │   ├── view_domain_card.xml      ★ CMP-16 بطاقة
            │   ├── view_form_footer.xml      ★ CMP-03 شريط حفظ/إلغاء
            │   ├── view_search_field.xml     ★ CMP-11 حقل بحث
            │   ├── view_state_empty.xml      ★ CMP-23 حالة فراغ
            │   ├── view_state_loading.xml    ★ CMP-24 حالة تحميل
            │   └── view_state_error.xml      ★ CMP-27 حالة خطأ
            │
            ├── values/
            │   ├── colors.xml                ★ الهوية المعتمدة + مشتقات
            │   ├── strings.xml               ★ كل النصوص العربية
            │   ├── dimens.xml                ★ شبكة 4dp والأحجام
            │   ├── styles.xml                ★ أنماط الأزرار والحقول والبطاقات
            │   └── themes.xml                ★ الثيم ومنع الوضع الداكن
            │
            ├── drawable/
            │   ├── ic_*.xml (9 أيقونات)      ★ Vector مرسومة يدوياً
            │   ├── bg_*.xml (4 خلفيات)       ★ أشكال قابلة للتمدد
            │   └── ic_launcher_foreground.xml
            │
            ├── mipmap-anydpi-v26/            ★ أيقونة تكيّفية (API 26+)
            ├── mipmap-{m,h,xh,xxh,xxxh}dpi/  ★ أيقونات PNG (API 24-25)
            │
            └── xml/
                ├── backup_rules.xml
                └── data_extraction_rules.xml
```

---

## المجلدات التي **ستُضاف** بعد الاعتماد

هذه موجودة في الخطة ومحبوسة بـ `C-05`:

```
java/alamer/com/
├── data/            ← Room: Entity · Dao · Database  (AMAR-04)
├── domain/          ← قواعد الأعمال والنماذج        (AMAR-01/02)
└── ui/
    ├── dashboard/   SCR-DASH-01..04
    ├── pos/         SCR-POS-01..10  ★ الأكبر
    ├── items/       SCR-ITM-01..10
    ├── barcode/     SCR-BCD-01..09
    ├── production/  SCR-PRD-01..09
    ├── warehouse/   SCR-WHS-01..12
    ├── customers/   SCR-CUS-01..10
    ├── invoices/    SCR-INV-01..07
    ├── payments/    SCR-PAY-01..07
    ├── returns/     SCR-RET-01..06
    ├── branches/    SCR-BRN-01..07
    ├── reports/     SCR-RPT-01..13
    └── settings/    SCR-SET-01..13
```

---

## قواعد تسمية

| النوع | النمط | مثال |
|---|---|---|
| التخطيطات | `snake_case` بادئة النوع | `fragment_shell.xml` · `view_app_bar.xml` · `dialog_confirm.xml` |
| معرّفات العناصر | `نوع_سياق_وصف` | `btnAppBarBack` · `tvDomainTitle` · `etSearchField` |
| الألوان | `amar_<دور>` | `amar_primary` · `amar_surface` |
| النصوص | `snake_case` | `action_save` · `state_empty_title` |
| الأبعاد | `space_N` / `text_*` | `space_4` · `text_title` |

كود Kotlin الطويل: 100 سطر للدالة كحد أقصى · 400 سطر للملف.
