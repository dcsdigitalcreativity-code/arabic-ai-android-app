# دليل بناء تطبيق أندرويد (APK) باستخدام Capacitor

هذا الدليل يوضح خطوات تحويل تطبيق الويب (Cordova/Capacitor) إلى تطبيق أندرويد أصلي وتوليد ملف APK جاهز للتثبيت.

## المتطلبات المسبقة

1. **Node.js** مثبت (الإصدار 18 أو أحدث).
2. **Android Studio** مثبت مع SDK أندرويد ومتغيرات البيئة (`ANDROID_HOME`).
3. اتصال بالإنترنت لتثبيت الحزم.

---

## الخطوة 1: تثبيت dependancies

افتح الطرفية في مجلد المشروع ثم نفذ:

```bash
npm install
```

## الخطوة 2: تهيئة Capacitor وإضافة منصة أندرويد

```bash
npm run init:capacitor
npm run add:android
npm run sync
```

> إذا طلب منك `cap init` إدخال اسم التطبيق ومعرف الحزمة، يمكنك استخدام القيم الافتراضية من `capacitor.config.json` أو تعديلها.

## الخطوة 3: فتح المشروع في Android Studio

```bash
npm run open:android
```

أو افتح Android Studio يدوياً واختر "Open" ثم حدد مجلد `android` داخل مشروعك.

## الخطوة 4: توليد APK

### الخيار أ: عبر واجهة Android Studio

1. من القائمة العلوية اختر **Build** → **Build Bundle(s) / APK(s)** → **Build APK(s)**.
2. انتظر حتى تنتهي عملية البناء.
3. سيوجد ملف الـ APK في المسار التالي:
   ```
   android/app/build/outputs/apk/debug/app-debug.apk
   ```

### الخيار ب: عبر سطر الأوامر (Gradle)

```bash
cd android
./gradlew assembleDebug
```

ملف الـ APK النهائي سيكون في:
```
app/build/outputs/apk/debug/app-debug.apk
```

## الخطوة 5: تثبيت التطبيق على الجهاز

1. فعّل خيار **تصحيح errores عبر USB (USB Debugging)** من خيارات المطور في هاتفك.
2.وصّل الهاتف بالكمبيوتر عبر كابل USB.
3. ثبت التطبيق باستخدام الأمر:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```
   أو اسحب ملف APK إلى الهاتف وثبته يدوياً.

---

## النشر التلقائي عبر GitHub Actions (اختياري)

يمكنك إضافة ملف `.github/workflows/android-ci.yml` لبناء الـ APK تلقائياً عند كل دفعة (push). مثال مختصر:

```yaml
name: Build Android APK

on:
  push:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - name: Setup Node
        uses: actions/setup-node@v4
        with:
          node-version: '18'
      - run: npm install
      - name: Add Android platform
        run: npx cap add android
      - name: Sync Capacitor
        run: npx cap sync
      - name: Setup Android SDK
        uses: android-actions/setup-android@v3
      - name: Build Debug APK
        run: cd android && ./gradlew assembleDebug
      - name: Upload APK
        uses: actions/upload-artifact@v4
        with:
          name: app-debug-apk
          path: android/app/build/outputs/apk/debug/app-debug.apk
```

---

## ملاحظات هامة

- التطبيق يخزن البيانات محلياً باستخدام `localStorage`، لذا ستبقى القائمة محفوظة حتى بعد إغلاق التطبيق وإعادة فتحه.
- إذا أجريت تعديلات على `index.html` أو `styles.css` أو `app.js`, نفذ أمر `npm run sync` ثم أعد بناء الـ APK.
- للإصدار النهائي (Release)، ستحتاج إلى توقيع الـ APK بمفتاح توقيع (Keystore) قبل رفعه إلى متجر Google Play.