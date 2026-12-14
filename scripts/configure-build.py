"""Configure a disposable pinned checkout; never commit its generated credentials."""
import json
import os
import pathlib
import re
import sys

root = pathlib.Path(sys.argv[1])
api_id = os.environ["IOSGRAM_API_ID"]
api_hash = os.environ["IOSGRAM_API_HASH"]
firebase = pathlib.Path(os.environ["IOSGRAM_FIREBASE_JSON"]).read_bytes()
packages = {x["client_info"]["android_client_info"]["package_name"]
            for x in json.loads(firebase)["client"]}
if "io.iosgram.client.web" not in packages:
    sys.exit("Firebase must contain Android app io.iosgram.client.web")
if not re.fullmatch(r"[1-9][0-9]*", api_id) or not 4 < int(api_id) <= 2147483647:
    sys.exit("Invalid dedicated API ID")
if not re.fullmatch(r"[a-fA-F0-9]{32}", api_hash):
    sys.exit("Invalid API hash")
p = root / "TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java"
s = p.read_text()
s, n = re.subn(r"public static int APP_ID = \d+;", f"public static int APP_ID = {api_id};", s)
s, m = re.subn(r'public static String APP_HASH = "[^"]*";',
               f'public static String APP_HASH = "{api_hash}";', s)
if (n, m) != (1, 1):
    sys.exit("Unexpected upstream BuildVars format")
p.write_text(s)
for module in ("TMessagesProj", "TMessagesProj_AppStandalone"):
    (root / module / "google-services.json").write_bytes(firebase)
print("Local build identity configured; secret values not printed.")
