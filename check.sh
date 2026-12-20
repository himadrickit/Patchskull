#!/usr/bin/env bash
# check.sh — skeleton integrity check.
# Usage: ./check.sh   (or: mise run check)
# Exit 0 = skeleton intact; exit 1 = problems found.

set -u

fail=0

file() {
  if [ -e "$2" ]; then
    echo "ok       $1"
  else
    echo "MISSING  $1 ($2)"
    fail=1
  fi
}

# --- skeleton structure -----------------------------------------------------
file "patches build script"        patches/build.gradle.kts
file "shared Constants"            patches/src/main/kotlin/com/messengram/patches/shared/Constants.kt
file "example patch template"      patches/src/main/kotlin/com/messengram/patches/example/ExamplePatch.kt
file "gradle settings"             settings.gradle.kts
file "gradle version catalog"      gradle/libs.versions.toml
file "build pipeline"              build.sh
file "tools fetcher"               fetch-tools.sh
file "extension entry point"       extensions/extension/src/main/java/com/messengram/extension/Entry.java
file "extension response filter"   extensions/extension/src/main/java/com/messengram/extension/ResponseFilter.java

# --- no stale Messengram patches left ---------------------------------------
stale=0
for f in patches/src/main/kotlin/com/messengram/patches/clone \
         patches/src/main/kotlin/com/messengram/patches/applock \
         patches/src/main/kotlin/com/messengram/patches/debug \
         patches/src/main/kotlin/com/messengram/patches/network \
         patches/src/main/kotlin/com/messengram/patches/settings \
         patches/src/main/kotlin/com/messengram/patches/ui \
         patches/src/main/kotlin/com/messengram/patches/signature \
         patches/src/main/kotlin/com/messengram/patches/performance \
         patches/src/main/kotlin/com/messengram/patches/permissions \
         patches/src/main/kotlin/com/messengram/patches/shared/PatchHelpers.kt \
         CHANGELOG.md; do
  if [ -e "$f" ]; then
    echo "STALE    delete it: $f"
    stale=1
  fi
done
[ "$stale" -eq 0 ] && echo "ok       no stale patch sources"

# --- optional local tooling (warn only) --------------------------------------
if [ -f "${BUNDLE:-}" ]; then
  echo "ok       bundle ${BUNDLE:-}"
else
  echo "note     no bundle (${BUNDLE:-unset}) — set BUNDLE or drop an APK next to build.sh"
fi

if ls tools/morphe-*.jar > /dev/null 2>&1; then
  echo "ok       tools/morphe-*.jar"
else
  echo "note     tools/ missing (run: ./fetch-tools.sh)"
fi

exit "$fail"
