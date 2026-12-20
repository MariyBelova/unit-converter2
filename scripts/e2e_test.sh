#!/usr/bin/env bash
# E2E-сценарии для консольного конвертера: подаём сценарий ввода на stdin
# контейнера из собранного образа и сверяем строку результата.
# Использование: bash scripts/e2e_test.sh [image]
set -euo pipefail

IMAGE="${1:-unit-converter2:e2e}"
LOG="e2e-results.txt"
: > "$LOG"
FAILED=0

check() {
  local input="$1" expected="$2" label="$3" out
  if out=$(printf '%s\n' "$input" | docker run -i --rm "$IMAGE" 2>&1) && echo "$out" | grep -Fq "$expected"; then
    echo "PASS: $label" | tee -a "$LOG"
  else
    echo "FAIL: $label (ожидалось: $expected)" | tee -a "$LOG"
    echo "--- вывод приложения ---" | tee -a "$LOG"
    echo "$out" | tee -a "$LOG"
    FAILED=1
  fi
}

check $'2\nm\nkm\n10'      "10.0 m = 0.01 km"        "длина: m -> km"
check $'2\nkm\nm\n10'      "10.0 km = 10000.0 m"     "длина: km -> m"
check $'2\nm\nmi\n56585'   "56585.0 m = 35.16 mi"    "длина: m -> mi"
check $'1\nC\nK\n100'      "100.0 C = 373.15 K"      "температура: C -> K"
check $'1\nF\nC\n32'       "32.0 F = 0.0 C"          "температура: F -> C"
check $'2\nm\nsm\n5'       "Ошибка: неизвестная единица."  "негативный: неизвестная единица"
check $'2\nm\nkm\nabc'     "Ошибка: значение должно быть числом." "негативный: не число"

if [ "$FAILED" -eq 0 ]; then
  echo "Все E2E-сценарии пройдены." | tee -a "$LOG"
else
  echo "Есть упавшие E2E-сценарии." | tee -a "$LOG"
  exit 1
fi
