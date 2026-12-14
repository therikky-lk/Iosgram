#!/usr/bin/env bash
# Materialize the pinned upstream and apply the real UI changes. No credentials needed.
set -euo pipefail
root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
dest="${1:-$root/.work/Telegram-Android}"
rev="$(tr -d '[:space:]' < "$root/UPSTREAM_REVISION")"
[[ "$rev" =~ ^[0-9a-f]{40}$ ]] || { echo "Invalid upstream pin" >&2; exit 1; }
if [[ -e "$dest" ]]; then
    echo "Refusing to overwrite existing checkout: $dest" >&2
    exit 1
fi
mkdir -p "$(dirname "$dest")"
git init -q "$dest"
git -C "$dest" remote add origin https://github.com/TelegramMessenger/Telegram-Android.git
git -C "$dest" fetch --no-tags --depth=1 origin "$rev"
git -C "$dest" checkout --detach "$rev"
git -C "$dest" apply --check "$root/patches/0001-classic-navigation.patch"
git -C "$dest" apply "$root/patches/0001-classic-navigation.patch"
git -C "$dest" diff --check
printf 'Prepared pinned upstream %s at %s\n' "$rev" "$dest"
