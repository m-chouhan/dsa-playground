#!/usr/bin/env bash
# Open a problem's solutions once your teacher shares the passphrase.
# Usage: scripts/unlock.sh                   (asks which problem if more than one is locked)
#        scripts/unlock.sh <problem-folder>
set -euo pipefail

if [ $# -eq 0 ]; then
  cd "$(dirname "$0")/.."
  locked=()
  for f in */solutions.enc; do [ -f "$f" ] && locked+=("${f%/solutions.enc}"); done
  if [ ${#locked[@]} -eq 0 ]; then
    echo "No locked solutions yet."; exit 1
  elif [ ${#locked[@]} -eq 1 ]; then
    p="${locked[0]}"
  else
    echo "Which problem?"
    select p in "${locked[@]}"; do [ -n "$p" ] && break; done
  fi
else
  p="${1%/}"
  [ -f "$p/solutions.enc" ] || { echo "No solutions.enc in $p"; exit 1; }
fi

echo "Unlocking $p (type the passphrase your teacher shared, then Enter)"
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
if ! openssl enc -d -aes-256-cbc -md sha256 -pbkdf2 -iter 600000 -in "$p/solutions.enc" -out "$tmp/s.tar.gz" 2>/dev/null \
   || ! tar -tzf "$tmp/s.tar.gz" >/dev/null 2>&1; then
  echo "Wrong passphrase."
  exit 1
fi
mkdir -p "$p/solutions"
tar -xzf "$tmp/s.tar.gz" -C "$p/solutions"
echo "Unlocked into $p/solutions/"
