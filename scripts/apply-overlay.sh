#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 /path/to/Telegram-Android"
  exit 2
fi

target="$(cd "$1" && pwd)"
source_dir="$(cd "$(dirname "$0")/.." && pwd)/patches/ios18-ui/src/main/java/org/telegram/ui/ios18"
dest_dir="$target/TMessagesProj/src/main/java/org/telegram/ui/ios18"

if [[ ! -d "$target/TMessagesProj/src/main/java/org/telegram/ui" ]]; then
  echo "Error: target does not look like a Telegram Android source checkout:"
  echo "  $target"
  exit 1
fi

mkdir -p "$dest_dir"
find "$source_dir" -maxdepth 1 -type f -name '*.java' -print0 | while IFS= read -r -d '' file; do
  cp "$file" "$dest_dir/"
done

echo "Copied isolated iOS 18 UI components to:"
echo "  $dest_dir"
echo "No existing Telegram source files were modified."
echo "The components are not wired into Telegram navigation or message controllers yet."
