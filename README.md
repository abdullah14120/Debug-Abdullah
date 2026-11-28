# Debug Generator (`com.debug.abdullah`)

تطبيق أندرويد بلغة **Kotlin** وواجهة **Material 3** لتوليد تقارير `DEBUG_INFO` ببيانات أجهزة حقيقية متنوعة في كل ضغطة، مع تحديث تلقائي للوقت والتاريخ بتوقيت سنغافورة (`GMT+08:00`) وتوليد معرف `anid` (UUID v4) صالح، والتصدير المباشر إلى ملف `debug.txt`.

## المميزات الرئيسية
- **29 جهاز أندرويد حقيقي متكامل** (Samsung, Google Pixel, Xiaomi/Redmi/POCO, OnePlus, OPPO, Motorola, Sony, Realme, Nothing, Vivo) مع مطابقة دقيقة للـ `Manufacturer` و `Model` و `Device` و `Product` و `Board` و `OS` و `Build` و `useragent`.
- **توقيت سنغافورة الفعلي (`Asia/Singapore` / `GMT+08:00`)** بصيغة `yyyy-MM-dd HH:mm:ss.SSS+0800`.
- **توليد `anid` صالح** بصيغة RFC 4122 UUID v4 باستخدام `SecureRandom` دون تكرار.
- **تحكم كامل بالحقول القابلة للتعديل**: `PHONE`, `pn`, `CCode`, `Entry point (method=)`, `Description`, `Version`, `EMAIL`, `MESSAGE` مع حفظ تلقائي لآخر القيم المدخلة عبر `SharedPreferences`.
- **تصدير مباشر بدون صلاحيات إضافية أو روت** إلى المسار:
  `Android/data/com.debug.abdullah/files/debug.txt`
- **بناء تلقائي عبر GitHub Actions** لإنتاج `Debug APK` و `Release APK` جاهزين للتثبيت.

## طريقة البناء عبر GitHub Actions
1. ارفع محتويات مجلد المشروع إلى مستودع جديد على GitHub (تأكد من وجود مجلد `.github/workflows/android-build.yml` في الجذر).
2. انتقل إلى تبويب **Actions** في المستودع.
3. سيعمل سير العمل **Build Android APK (Debug & Release)** تلقائيًا عند الرفع، أو يمكنك تشغيله يدويًا عبر زر **Run workflow**.
4. بعد انتهاء البناء، حمّل ملف APK الجاهز من قسم **Artifacts**.
