#!/usr/bin/env bash
# Builds a debug APK without Gradle, using only JDK 17 + Android SDK build-tools.
# Expected layout (defaults match the toolchain Muse installed):
#   JAVA_HOME   -> JDK 17
#   ANDROID_HOME-> SDK with platforms/android-34 and build-tools/34.0.0
set -euo pipefail

cd "$(dirname "$0")"
JAVA_HOME="${JAVA_HOME:-$HOME/workspace/android-toolchain/jdk17}"
ANDROID_HOME="${ANDROID_HOME:-$HOME/workspace/android-toolchain/sdk}"
BT="$ANDROID_HOME/build-tools/34.0.0"
ANDROID_JAR="$ANDROID_HOME/platforms/android-34/android.jar"
export JAVA_HOME ANDROID_HOME
export PATH="$JAVA_HOME/bin:$PATH"

MIN_SDK=26          # Android 8.0 Oreo
TARGET_SDK=34       # Android 14
VERSION_CODE=4
VERSION_NAME="1.2.1"

OUT=build
rm -rf "$OUT"
mkdir -p "$OUT/res" "$OUT/classes" "$OUT/dex"

echo "== Compiling resources =="
"$BT/aapt2" compile --dir app/src/main/res -o "$OUT/res/compiled.zip"

echo "== Linking APK (minSdk $MIN_SDK, targetSdk $TARGET_SDK) =="
"$BT/aapt2" link \
  -o "$OUT/unsigned.apk" \
  -I "$ANDROID_JAR" \
  --manifest app/src/main/AndroidManifest.xml \
  --min-sdk-version "$MIN_SDK" \
  --target-sdk-version "$TARGET_SDK" \
  --version-code "$VERSION_CODE" \
  --version-name "$VERSION_NAME" \
  "$OUT/res/compiled.zip"

echo "== Compiling Java =="
find app/src/main/java -name '*.java' > "$OUT/sources.txt"
javac -encoding UTF-8 -source 8 -target 8 -classpath "$ANDROID_JAR" \
  -d "$OUT/classes" @"$OUT/sources.txt"

echo "== Dexing =="
"$BT/d8" --lib "$ANDROID_JAR" --min-api "$MIN_SDK" \
  --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')

echo "== Packaging =="
cp "$OUT/unsigned.apk" "$OUT/aalayam-debug.apk"
(cd "$OUT/dex" && zip -q ../aalayam-debug.apk classes.dex)
"$BT/zipalign" -f 4 "$OUT/aalayam-debug.apk" "$OUT/aligned.apk"
mv "$OUT/aligned.apk" "$OUT/aalayam-debug.apk"

echo "== Signing (persistent debug key) =="
# Persistent debug keystore lives OUTSIDE build/ (which is wiped each run)
# so every build — local and CI — has the SAME signature and installs
# over the previous version. The keystore is committed base64-encoded
# (signing/aalayam-debug.keystore.b64); decode it if the binary is absent.
# This is a DEBUG key, intentionally public; never use it for Play Store.
KEYSTORE="signing/aalayam-debug.keystore"
mkdir -p signing
if [ ! -f "$KEYSTORE" ] && [ -f "$KEYSTORE.b64" ]; then
  base64 -d "$KEYSTORE.b64" > "$KEYSTORE"
fi
if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -keystore "$KEYSTORE" \
    -storepass android -keypass android -alias androiddebugkey \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=Android Debug,O=Android,C=US" >/dev/null 2>&1
  base64 -w 76 "$KEYSTORE" > "$KEYSTORE.b64" 2>/dev/null || base64 "$KEYSTORE" > "$KEYSTORE.b64"
fi
"$BT/apksigner" sign --ks "$KEYSTORE" \
  --ks-pass pass:android --key-pass pass:android \
  "$OUT/aalayam-debug.apk"

echo "== Verifying =="
"$BT/apksigner" verify --verbose "$OUT/aalayam-debug.apk" | head -5
"$BT/aapt" dump badging "$OUT/aalayam-debug.apk" | head -5
ls -lh "$OUT/aalayam-debug.apk"
echo "Done: $OUT/aalayam-debug.apk"
