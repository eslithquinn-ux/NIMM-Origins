"""Sanity-check a built Nimmerland Origins JAR.

Usage: python3 scripts/verify_jar.py <jar> [--require-neoorigins]
"""
import json
import sys
import zipfile

jar_path = sys.argv[1]
require_neoorigins = "--require-neoorigins" in sys.argv[2:]

with zipfile.ZipFile(jar_path) as jar:
    names = set(jar.namelist())
    required = {
        "META-INF/neoforge.mods.toml",
        "dev/nimmerland/origins/NimmerlandOrigins.class",
        "pack.mcmeta",
        "assets/nimmerland_origins/lang/en_us.json",
        "data/nimmerland_origins/origins/origins/bird_of_paradise.json",
        "data/neoorigins/tags/item/umbrellas.json",
    }
    missing = required - names
    if missing:
        raise SystemExit(f"Missing packaged files: {sorted(missing)}")
    if jar.testzip() is not None:
        raise SystemExit("Corrupt JAR")
    bad = []
    for name in names:
        if name.endswith(".json") or name.endswith(".mcmeta"):
            try:
                json.loads(jar.read(name))
            except ValueError as exc:
                bad.append(f"{name}: {exc}")
    if bad:
        raise SystemExit("Invalid JSON:\n" + "\n".join(bad))
    toml = jar.read("META-INF/neoforge.mods.toml").decode()
    if "${" in toml:
        raise SystemExit("neoforge.mods.toml still has unexpanded ${...} placeholders")
    nested = [n for n in names if n.startswith("META-INF/jarjar/") and "neo-origins" in n and n.endswith(".jar")]
    if require_neoorigins and not nested:
        raise SystemExit("NeoOrigins is not bundled in META-INF/jarjar/")
    print(f"JAR verified ({len(names)} entries; bundled NeoOrigins: {nested[0] if nested else 'no'}).")
