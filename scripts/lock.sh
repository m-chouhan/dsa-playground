#!/usr/bin/env bash
# Teacher: encrypt a solutions folder into <problem>/solutions.enc
# Usage: scripts/lock.sh <folder-with-solutions> <problem-folder>
set -euo pipefail
[ $# -eq 2 ] && [ -d "$1" ] && [ -d "$2" ] || { echo "Usage: $0 <folder-with-solutions> <problem-folder>"; exit 1; }
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
COPYFILE_DISABLE=1 tar -czf "$tmp/s.tar.gz" -C "$1" .
openssl enc -aes-256-cbc -md sha256 -pbkdf2 -iter 600000 -salt -in "$tmp/s.tar.gz" -out "$tmp/s.enc"
mv "$tmp/s.enc" "$2/solutions.enc"
echo "Locked: $2/solutions.enc"
