#!/usr/bin/env bash
# 手工构建知时 APK（不依赖 Gradle / AGP）
set -euo pipefail

PROJ="$(cd "$(dirname "$0")" && pwd)"
SDK="${ANDROID_SDK_ROOT:-/opt/android-sdk}"
BT="$SDK/build-tools/34.0.0"
PLATFORM="$SDK/platforms/android-34/android.jar"
WEB="$PROJ/../zhishi"
ASSETS="$PROJ/assets/www"
OUT="$PROJ/build"
SIGN="$PROJ/signing"
VERSION_NAME="1.0.0"
VERSION_CODE="1"
MIN_SDK="29"
TARGET_SDK="34"
APK_OUT="$PROJ/../zhishi-${VERSION_NAME}.apk"

export JAVA_HOME="${ANDROID_JAVA_HOME:-/root/.local/share/mise/installs/java/17.0.21.1+2}"
export PATH="$JAVA_HOME/bin:$PATH"

echo "==> 同步网页资源"
mkdir -p "$ASSETS"
bun build "$WEB/js/app.js" --outfile "$ASSETS/app.bundle.js" --format=iife --minify --target=browser >/dev/null
python3 - "$WEB/index.html" "$ASSETS/index.html" <<'PY'
import sys
src = open(sys.argv[1], encoding="utf-8").read()
src = src.replace('<script type="module" src="js/app.js"></script>',
                  '<script defer src="app.bundle.js"></script>')
src = src.replace('  <link rel="manifest" href="manifest.webmanifest" />\n', '')
open(sys.argv[2], "w", encoding="utf-8").write(src)
PY
cp "$WEB/styles.css" "$ASSETS/styles.css"

echo "==> 编译资源"
rm -rf "$OUT"
mkdir -p "$OUT/gen" "$OUT/classes" "$OUT/dex"
"$BT/aapt2" compile --dir "$PROJ/res" -o "$OUT/res.zip"

echo "==> 链接资源与清单"
"$BT/aapt2" link \
  -o "$OUT/app-unsigned.apk" \
  -I "$PLATFORM" \
  --manifest "$PROJ/AndroidManifest.xml" \
  -A "$PROJ/assets" \
  --java "$OUT/gen" \
  --min-sdk-version "$MIN_SDK" \
  --target-sdk-version "$TARGET_SDK" \
  --version-code "$VERSION_CODE" \
  --version-name "$VERSION_NAME" \
  --auto-add-overlay \
  "$OUT/res.zip"

echo "==> 编译 Java"
javac -encoding UTF-8 -source 8 -target 8 -bootclasspath "$PLATFORM" -nowarn \
  -d "$OUT/classes" $(find "$PROJ/src" "$OUT/gen" -name '*.java')

echo "==> 生成 dex"
"$BT/d8" --release --min-api "$MIN_SDK" --lib "$PLATFORM" \
  --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')

cp "$OUT/app-unsigned.apk" "$OUT/app-dex.apk"
(cd "$OUT/dex" && zip -q -X "$OUT/app-dex.apk" classes.dex)

echo "==> 对齐"
"$BT/zipalign" -f -p 4 "$OUT/app-dex.apk" "$OUT/app-aligned.apk"

echo "==> 签名"
mkdir -p "$SIGN"
if [ ! -f "$SIGN/zhishi.jks" ]; then
  PASS="$(head -c 9 /dev/urandom | base64 | tr -dc 'A-Za-z0-9' | head -c 14)"
  printf '%s' "$PASS" > "$SIGN/pass.txt"
  keytool -genkeypair -v -keystore "$SIGN/zhishi.jks" -alias zhishi \
    -keyalg RSA -keysize 2048 -validity 10950 \
    -storepass "$PASS" -keypass "$PASS" \
    -dname "CN=Zhishi, OU=Personal, O=Zhishi, L=Shanghai, S=Shanghai, C=CN" >/dev/null 2>&1
fi
PASS="$(cat "$SIGN/pass.txt")"
"$BT/apksigner" sign --ks "$SIGN/zhishi.jks" --ks-key-alias zhishi \
  --ks-pass "pass:$PASS" --key-pass "pass:$PASS" \
  --v1-signing-enabled true --v2-signing-enabled true --v3-signing-enabled true \
  --out "$APK_OUT" "$OUT/app-aligned.apk"

echo "==> 校验"
"$BT/apksigner" verify --print-certs "$APK_OUT" | head -5
"$BT/aapt2" dump badging "$APK_OUT" | head -6
ls -lh "$APK_OUT"
