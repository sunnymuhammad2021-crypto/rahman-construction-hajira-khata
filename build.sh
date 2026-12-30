set -e
J=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf obj out; mkdir -p obj out
javac -nowarn -encoding utf-8 -source 8 -target 8 -classpath $J -d obj src/MainActivity.java
dalvik-exchange --dex --output=out/classes.dex obj
aapt package -f -M AndroidManifest.xml -S res -A assets -I $J --min-sdk-version 24 --target-sdk-version 34 -F out/u.apk
(cd out && aapt add u.apk classes.dex >/dev/null)
zipalign -f 4 out/u.apk out/a.apk
[ -f debug.keystore ] || keytool -genkeypair -keystore debug.keystore -storepass android -keypass android -alias d -keyalg RSA -keysize 2048 -validity 10000 -dname CN=Debug
apksigner sign --ks debug.keystore --ks-pass pass:android --out out/RahmanConstruction.apk out/a.apk
apksigner verify out/RahmanConstruction.apk
