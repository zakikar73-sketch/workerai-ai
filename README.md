# ملاحظاتي

> التقنية: **Java + XML** (Java+XML)
> الحزمة البرمجية: `com.example.mynotes`

تطبيق ملاحظات سريع ومتكامل بلغة Java النقية، يدعم الإضافة والتعديل والحذف وتلوين الملاحظات مع التخزين المحلي عبر SharedPreferences وواجهة RTL عربية كاملة.

## بناء ملف APK وتثبيته على الهاتف

### الطريقة 1: تلقائيًا عبر GitHub Actions
1. يبني سير العمل **Build Android APK** المشروع باستخدام **JDK 17 + Gradle 8.10.2**.
2. عند اكتمال البناء يُرفَع ملف **`generated-app-debug.apk`** ضمن صفحة **Releases** وأيضًا كـ Artifact في **Actions**.

### الطريقة 2: عبر Android Studio
1. افتح هذا المجلد داخل Android Studio.
2. اختر **Build → Build Bundle(s) / APK(s) → Build APK(s)**.