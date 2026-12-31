#!/usr/bin/env bash
# One-time setup: makes Aalayam's private signing key, locked with RELEASE_KEY_PASSWORD, and the
# record, signed by the old public key, that this one takes over (so phones update in place).
set -euo pipefail
apksigner="$ANDROID_HOME/build-tools/34.0.0/apksigner"
[ ! -e signing/release.p12 ] || { echo "The key already exists; phones couldn't update to a build signed with another."; exit 1; }
base64 -d signing/aalayam-debug.keystore.b64 > signing/aalayam-debug.keystore
keytool -genkeypair -keystore signing/release.p12 -storetype PKCS12 -alias aalayam \
  -keyalg RSA -keysize 4096 -validity 36500 -dname "CN=Aalayam" -storepass:env RELEASE_KEY_PASSWORD
"$apksigner" rotate --out signing/rotation.lineage \
  --old-signer --ks signing/aalayam-debug.keystore --ks-key-alias androiddebugkey --ks-pass pass:android \
  --new-signer --ks signing/release.p12 --ks-key-alias aalayam --ks-pass env:RELEASE_KEY_PASSWORD
