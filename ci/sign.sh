#!/usr/bin/env bash
# Re-signs the built APK in place with Aalayam's private key. Android 9+ checks that key and the
# record that it took over from the old public one, so installed copies update in place; Android 8
# only knows the old key, so that signature stays too. Before the key is made, changes nothing.
# Usage: sign.sh <apk>   (after build.sh, which decodes the old key)
set -euo pipefail
if [ ! -e signing/release.p12 ]; then
  echo "::warning::No private signing key yet, so this build is signed with the old public key. See README, Signing."
  exit 0
fi
[ -n "${RELEASE_KEY_PASSWORD:-}" ] || { echo "::error::The RELEASE_KEY_PASSWORD secret is missing, so the APK can't be signed."; exit 1; }
apksigner="$ANDROID_HOME/build-tools/34.0.0/apksigner"
"$apksigner" sign --v4-signing-enabled false \
  --ks signing/aalayam-debug.keystore --ks-key-alias androiddebugkey --ks-pass pass:android \
  --next-signer --ks signing/release.p12 --ks-key-alias aalayam --ks-pass env:RELEASE_KEY_PASSWORD \
  --lineage signing/rotation.lineage --rotation-min-sdk-version 28 "$1"
"$apksigner" verify "$1"
history=$("$apksigner" lineage --in "$1" --print-certs)
echo "$history"
[ "$(grep -c 'certificate DN' <<< "$history")" = 2 ] || { echo "::error::The APK doesn't record the move from the old key to the new one"; exit 1; }
