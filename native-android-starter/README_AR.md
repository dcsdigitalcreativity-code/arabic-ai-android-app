# مشروع Android Native حقيقي

هذا المشروع تطبيق Android أصلي مستقل، وليس WebView أو Capacitor.

## التقنية
- Kotlin 2.0.21
- Jetpack Compose وMaterial 3
- Android Gradle Plugin 8.6.1
- Gradle 8.10.2
- JDK 17
- compileSdk وtargetSdk 35، وminSdk 23
- اختبارات JUnit للوحدات واختبار Compose على محاكي Android

## الوظائف
- إضافة مهمة عربية.
- عرض المهام المتبقية.
- تحديد المهمة كمكتملة.
- حذف المهمة.
- منع إضافة عناوين فارغة.

## بناء APK
تُنفذ GitHub Actions الاختبارات وبناء Debug APK وLint واختبار واجهة على محاكي. لا يعتبر البناء ناجحاً إلا عند نجاح هذه المراحل والتحقق من بنية APK وتوقيع Debug وحساب SHA-256.

المخرج:
native-android-starter/app/build/outputs/apk/debug/app-debug.apk

حزمة Debug يوقعها Android Gradle Plugin تلقائياً بمفتاح Debug الاختباري، وليس مفتاح نشر Google Play.