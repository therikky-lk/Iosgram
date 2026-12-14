"""Configure a disposable checkout for personal testing, not distribution.

The pinned upstream README documents its included sample API ID and dummy
Firebase configuration. Keep the upstream test API identity, generate an
independent signing key, and remap only the dummy Android client package.
Background Firebase push must not be expected to work in this variant.
"""
import json
from pathlib import Path
import sys

root = Path(sys.argv[1])
for module in ("TMessagesProj", "TMessagesProj_AppStandalone"):
    p = root / module / "google-services.json"
    d = json.loads(p.read_text())
    for client in d["client"]:
        info = client["client_info"]["android_client_info"]
        old = info["package_name"]
        if old in {"org.telegram.messenger", "org.telegram.messenger.beta", "org.telegram.messenger.web"}:
            info["package_name"] = old.replace("org.telegram.messenger", "io.iosgram.client", 1)
    if not any(c["client_info"]["android_client_info"]["package_name"] == "io.iosgram.client.web"
               for c in d["client"]):
        raise SystemExit("Missing test package in upstream dummy config")
    p.write_text(json.dumps(d, indent=2))
# Target the physical Samsung A17 rather than build all four ABI variants.
p = root / "TMessagesProj_AppStandalone/build.gradle"
s = p.read_text()
old = 'abiFilters "armeabi-v7a", "arm64-v8a", "x86", "x86_64"'
if s.count(old) != 1:
    raise SystemExit("Unexpected ABI declaration")
p.write_text(s.replace(old, 'abiFilters "arm64-v8a"'))
p = root / "TMessagesProj/build.gradle"
s = p.read_text()
old = "    defaultConfig {\n        minSdk 23"
if s.count(old) != 1:
    raise SystemExit("Unexpected library configuration")
p.write_text(s.replace(old, "    defaultConfig {\n        ndk { abiFilters 'arm64-v8a' }\n        minSdk 23"))
print("Test-only config ready (own package / arm64 / upstream dummy configuration).")
