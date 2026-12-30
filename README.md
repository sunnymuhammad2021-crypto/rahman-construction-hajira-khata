# rahman-construction-hajira-khata
Offline Bangla Attendance Register Android App (হাজিরা খাতা)

**RAHMAN CONSTRUCTION – হাজিরা খাতা**: কাগজের হাজিরা বইয়ের মতো একটি অফলাইন অ্যাপ। A paper-khata style attendance and wage register. No login, no internet permission.

## বৈশিষ্ট্য
- মাসিক হাজিরা গ্রিড: P (উপস্থিত), A (অনুপস্থিত), H (ছুটি), ½ (অর্ধদিন), দেওয়া টাকা, অতিরিক্ত আয়, সাইট ও নোট
- তারিখ বড় করে দেখার মোড
- মোট হাজিরা, রেট, মোট আয়, মোট প্রদান, চূড়ান্ত হিসাব / বাকি (হাতে বদলানো যায়), মন্তব্য
- কর্মচারীর প্রোফাইল: ছবি, ফোন, পদ, দৈনিক/মাসিক বেতন, প্রধান সাইট, অগ্রিম/প্রদান, সাইটভিত্তিক দিন
- সাইট: চালু/বন্ধ, নোট, পরিসংখ্যান
- দৈনিক, মাসিক, বাৎসরিক, কর্মচারী ও সাইট রিপোর্ট (বাংলা টেক্সট, WhatsApp/Messenger)
- ব্যাকআপ ফাইল সেভ ও রিস্টোর

## Features
- Monthly attendance grid with payments, extra earnings, site and notes per day; date-focus mode
- Wage summary with a manually editable final balance
- Worker profiles, payment history, site management (active/inactive)
- Text reports through the Android share sheet; JSON backup and restore

## Calculation rules
- Earned = present days × daily rate + extra. Half day = 0.5; holiday is unpaid.
- Monthly salary: one day = salary ÷ 30.
- Money entered in a date cell counts as paid. A negative balance means an advance.

## Project structure
A small Java Activity hosting a local HTML/CSS/JavaScript UI in a WebView (not Kotlin/Compose). Data is stored in the app's private `data.json`.

| Path | Contents |
|---|---|
| `src/MainActivity.java` | WebView, storage, share and backup bridge |
| `assets/index.html` | UI and app logic |
| `res/`, `AndroidManifest.xml` | Resources and manifest (min SDK 24, target SDK 34) |
| `build.sh` | Command-line build |

## Android build instructions (Ubuntu 24.04)
This is not a Gradle / Android Studio project.

```bash
sudo apt-get update
sudo apt-get install -y openjdk-21-jdk-headless aapt apksigner zipalign dalvik-exchange android-sdk-platform-23
bash build.sh
```

The APK is written to `out/RahmanConstruction.apk`.

**Signing:** `build.sh` uses `debug.keystore` in the project root and creates one if it is missing. To update an installed app without losing data, use the same keystore as the installed version. Never commit it. Do not commit `obj/` or `out/`.

## বিল্ড (সংক্ষেপে)
Ubuntu-তে উপরের প্যাকেজগুলো ইনস্টল করে `bash build.sh` চালান। আপডেট ইনস্টলের জন্য আগের keystore ব্যবহার করুন।

![App Screenshot](screenshots/YOUR_IMAGE_NAME.jpg)
