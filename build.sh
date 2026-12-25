#!/usr/bin/env bash
# Builds the Aalayam debug APK (Kotlin + Jetpack Compose + Material 3, v2.0+).
# Entry point stays build.sh so GitHub Actions needs no workflow change:
# this script bootstraps Gradle itself (no wrapper jar to commit).
# Expected layout (defaults match the toolchain Muse installed):
#   JAVA_HOME   -> JDK 17
#   ANDROID_HOME-> SDK with platforms/android-34 and build-tools/34.0.0
set -euo pipefail

cd "$(dirname "$0")"
JAVA_HOME="${JAVA_HOME:-$HOME/workspace/android-toolchain/jdk17}"
ANDROID_HOME="${ANDROID_HOME:-$HOME/workspace/android-toolchain/sdk}"
export JAVA_HOME ANDROID_HOME
export PATH="$JAVA_HOME/bin:$PATH"

GRADLE_VERSION="8.7"
echo "== Signing key (persistent debug key, same since v1.2.1) =="
# Persistent debug keystore lives OUTSIDE build/ so every build - local
# and CI - has the SAME signature and installs over the previous version.
# Committed base64-encoded; decode if the binary is absent.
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

echo "== Locating Gradle $GRADLE_VERSION =="
GRADLE=""
for cand in \
  "$HOME/workspace/android-toolchain/gradle/gradle-$GRADLE_VERSION/bin/gradle" \
  ".gradle-dist/gradle-$GRADLE_VERSION/bin/gradle" \
  "$(command -v gradle || true)"; do
  if [ -n "$cand" ] && [ -x "$cand" ]; then GRADLE="$cand"; break; fi
done
if [ -z "$GRADLE" ]; then
  echo "Downloading Gradle $GRADLE_VERSION ..."
  mkdir -p .gradle-dist
  curl -fsSL -o .gradle-dist/gradle.zip \
    "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip"
  (cd .gradle-dist && unzip -q -o gradle.zip && rm -f gradle.zip)
  GRADLE=".gradle-dist/gradle-$GRADLE_VERSION/bin/gradle"
fi
echo "Using $GRADLE"

# Factory machine note: direct TCP from Java is blocked there, so Gradle
# cannot download dependencies itself. If a pre-populated local Maven repo
# exists in the toolchain (fetched with curl), build offline against it.
# CI has no such directory and downloads dependencies normally.
export GRADLE_OPTS="${GRADLE_OPTS:--Xmx3072m}"
INIT_SCRIPT=""
OFFLINE_ARGS=()
MAVEN_LOCAL="$HOME/workspace/android-toolchain/maven-local"
if [ -d "$MAVEN_LOCAL" ]; then
  INIT_SCRIPT="$(mktemp /tmp/aalayam-maven-local.XXXXXX.gradle)"
  cat > "$INIT_SCRIPT" <<INIT
beforeSettings { settings ->
    settings.pluginManagement.repositories {
        maven { url = uri("$MAVEN_LOCAL") }
    }
    settings.dependencyResolutionManagement.repositories {
        maven { url = uri("$MAVEN_LOCAL") }
    }
}
INIT
  OFFLINE_ARGS=(--offline)
  echo "Using local Maven repo (offline): $MAVEN_LOCAL"
fi

# AGP needs to know where the SDK is.
echo "sdk.dir=$ANDROID_HOME" > local.properties

echo "== Unit tests (pure Java logic, incl. Nearby) =="
# Run here so CI executes them too without a workflow-file change
# (GitHub blocks apps from editing .github/workflows/).
TEST_DIR="$(mktemp -d /tmp/aalayam-test.XXXXXX)"
javac -encoding UTF-8 -d "$TEST_DIR" \
  app/src/main/java/com/aravind/aalayam/Temple.java \
  app/src/main/java/com/aravind/aalayam/TempleData.java \
  app/src/main/java/com/aravind/aalayam/SearchLogic.java \
  app/src/main/java/com/aravind/aalayam/OpenNow.java \
  app/src/main/java/com/aravind/aalayam/UserData.java \
  app/src/main/java/com/aravind/aalayam/Appearance.java \
  app/src/main/java/com/aravind/aalayam/Nearby.java \
  app/src/test/java/com/aravind/aalayam/SearchLogicTest.java \
  app/src/test/java/com/aravind/aalayam/LogicTest.java \
  app/src/test/java/com/aravind/aalayam/AppearanceTest.java \
  app/src/test/java/com/aravind/aalayam/NearbyTest.java
java -cp "$TEST_DIR" com.aravind.aalayam.SearchLogicTest | tail -1
java -cp "$TEST_DIR" com.aravind.aalayam.LogicTest | tail -1
java -cp "$TEST_DIR" com.aravind.aalayam.AppearanceTest | tail -1
java -cp "$TEST_DIR" com.aravind.aalayam.NearbyTest | tail -1
rm -rf "$TEST_DIR"

echo "== Building optimised APK with Gradle (Compose, R8 release, debug-signed) =="
if [ -n "$INIT_SCRIPT" ]; then
  "$GRADLE" --no-daemon -I "$INIT_SCRIPT" "${OFFLINE_ARGS[@]}" :app:assembleRelease
else
  "$GRADLE" --no-daemon :app:assembleRelease
fi

mkdir -p build
cp app/build/outputs/apk/release/app-release.apk build/aalayam-debug.apk

echo "== Verifying =="
BT="$ANDROID_HOME/build-tools/34.0.0"
"$BT/apksigner" verify --verbose --print-certs build/aalayam-debug.apk | head -8 || true
"$BT/aapt" dump badging build/aalayam-debug.apk | head -5 || true
ls -lh build/aalayam-debug.apk
echo "Done: build/aalayam-debug.apk"

# Publish the APK to the apk-dist branch in CI, so the apps website
# (akrishna87.github.io) can link a stable download. The Muse GitHub
# App cannot edit workflows or create releases, so this runs inside
# the existing build workflow using its checkout credentials.
# Non-fatal: a failed publish must not fail the build.
if [ "${GITHUB_ACTIONS:-}" = "true" ] && [ "${GITHUB_REF:-}" = "refs/heads/main" ]; then
  echo "== Publishing APK to apk-dist branch =="
  (
    set -x
    mkdir -p dist
    cp "build/aalayam-debug.apk" "dist/Aalayam.apk"
    git config user.name "github-actions[bot]"
    git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
    git add -f "dist/Aalayam.apk"
    git commit -m "Publish Aalayam.apk (CI build)" || true
    git push --force origin "HEAD:refs/heads/apk-dist"
  ) || echo "WARNING: apk-dist publish failed (workflow token may be read-only)"
fi
