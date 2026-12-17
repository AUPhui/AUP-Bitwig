#!/bin/sh
# Build keep-plugin-interfaces from source.
#
# Needs: JDK 21+ (set JAVA_HOME or have java on PATH) and a Patchbay (BML) install folder, which
# brings the mod kit and Framework: Settings.
#
#   BML="$HOME/Downloads/BML-0.36.0-dev.16-macos" sh build.sh
#
# Output: build/keep-plugin-interfaces/ — a mod folder ready to drop into <BML>/mods/.
set -eu

HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BITWIG_APP=${BITWIG_APP:-/Applications/Bitwig Studio.app}
BML=${BML:?set BML to the Patchbay (BML) install folder}
JAVA=${JAVA:-${JAVA_HOME:+$JAVA_HOME/bin/java}}
JAVA=${JAVA:-java}

BITWIG_JAVA="$BITWIG_APP/Contents/Java"
KIT="$BML/modkit"
SETTINGS_FRAMEWORK="$BML/mods/preferences-composition-framework/helper.jar"

for f in "$BITWIG_JAVA/bitwig.jar" "$KIT/bml-modkit.jar" "$KIT/bml-api.jar" "$SETTINGS_FRAMEWORK"; do
    [ -f "$f" ] || { echo "missing: $f" >&2; exit 2; }
done

BUILD="$HERE/build"
rm -rf "$BUILD"
mkdir -p "$BUILD/classes"

echo "1/4 compile jar"
"$JAVA" -jar "$KIT/bml-modkit.jar" compile-jar "$BITWIG_JAVA/bitwig.jar" "$BUILD/compile.jar"

echo "2/4 javac"
"$JAVA" -version 2>&1 | head -1
javac --release 21 \
    -cp "$BUILD/compile.jar:$BITWIG_JAVA/libs.jar:$KIT/bml-api.jar:$SETTINGS_FRAMEWORK" \
    -d "$BUILD/classes" \
    $(find "$HERE/src" -name '*.java')

echo "3/4 modkit finish (checks every hook against Bitwig, removes the kit annotations)"
"$JAVA" -jar "$KIT/bml-modkit.jar" finish "$BUILD/classes" "$BUILD/hooks.json" \
    "$BITWIG_JAVA/bitwig.jar" "$BITWIG_JAVA/libs.jar"

echo "4/4 package"
OUT="$BUILD/keep-plugin-interfaces"
mkdir -p "$OUT"
( cd "$BUILD/classes" && "$JAVA_HOME/bin/jar" cf "$OUT/helper.jar" . 2>/dev/null || jar cf "$OUT/helper.jar" . )
cp "$HERE/mod.json" "$HERE/preferences.properties" "$HERE/README.md" "$OUT/"

echo
echo "done: $OUT"
echo "install: copy that folder into $BML/mods/ (Bitwig closed), then start Patchbay and Load."
