#!/usr/bin/env bash
#
# Build & Run — Java Learning Guide
#
# Compiles and runs each .java file individually.
# This avoids cross-file conflicts in the default package.
#
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
echo "========================================"
echo " Java Learning Guide — Build & Run"
echo " Root: $ROOT"
echo " Java: $(java -version 2>&1 | head -1)"
echo "========================================"
echo

# Enable preview features for pattern matching etc.
JAVA_OPTS="--enable-preview"
JAVAC_OPTS="--enable-preview --release 21"

MODULES=(
  "01_basics:HelloWorld"
  "01_basics:VariablesAndTypes"
  "01_basics:ControlFlow"
  "01_basics:MethodsAndScope"
  "02_oop:ClassesAndObjects"
  "02_oop:InheritanceAndPolymorphism"
  "02_oop:AbstractClasses"
  "02_oop:Interfaces"
  "03_advanced_oop:Records"
  "03_advanced_oop:SealedClasses"
  "03_advanced_oop:EnumTypes"
  "03_advanced_oop:PatternMatching"
  "04_generics_and_collections:Generics"
  "04_generics_and_collections:CollectionsDemo"
  "04_generics_and_collections:Streams"
  "04_generics_and_collections:OptionalDemo"
  "05_exceptions_and_io:Exceptions"
  "05_exceptions_and_io:FileIO"
  "05_exceptions_and_io:Serialization"
  "06_concurrency:ThreadsAndRunnables"
  "06_concurrency:Synchronization"
  "06_concurrency:ExecutorsAndFutures"
  "06_concurrency:VirtualThreads"
  "07_functional:Lambdas"
  "07_functional:MethodReferences"
  "08_advanced:Annotations"
  "08_advanced:Reflection"
  "08_advanced:Performance"
  "09_testing:CalculatorTest"
)

FAILED=0
COMPILED=0

for entry in "${MODULES[@]}"; do
  DIR="${entry%%:*}"
  CLASS="${entry##*:}"
  FILE="$ROOT/$DIR/$CLASS.java"

  if [ ! -f "$FILE" ]; then
    echo "[SKIP] $FILE not found"
    continue
  fi

  echo ""
  echo "--- $DIR/$CLASS.java ---"

  # Compile
  if javac $JAVAC_OPTS "$FILE" 2>&1; then
    echo "  [OK] Compiled"
    COMPILED=$((COMPILED + 1))
  else
    echo "  [FAIL] Compilation error"
    FAILED=$((FAILED + 1))
    continue
  fi

  # Run (with timeout to prevent infinite loops)
  if timeout 30 java $JAVA_OPTS -cp "$ROOT/$DIR" "$CLASS" 2>&1; then
    echo "  [OK] Ran successfully"
  else
    EXIT_CODE=$?
    if [ $EXIT_CODE -eq 124 ]; then
      echo "  [TIMEOUT] Execution timed out (30s)"
    else
      echo "  [FAIL] Execution failed with exit code $EXIT_CODE"
    fi
    FAILED=$((FAILED + 1))
  fi

  echo ""
done

echo "========================================"
echo " Summary: $COMPILED compiled, $FAILED failed"
echo "========================================"

# Clean up .class files
find "$ROOT" -name '*.class' -delete

exit $FAILED
