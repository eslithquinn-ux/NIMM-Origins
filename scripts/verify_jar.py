import sys
import zipfile

with zipfile.ZipFile(sys.argv[1]) as jar:
    required = {
        "META-INF/neoforge.mods.toml",
        "dev/nimmerland/origins/NimmerlandOrigins.class",
        "pack.mcmeta",
        "assets/nimmerland_origins/lang/en_us.json",
    }
    missing = required - set(jar.namelist())
    if missing:
        raise SystemExit(f"Missing packaged files: {sorted(missing)}")
    if jar.testzip() is not None:
        raise SystemExit("Corrupt JAR")
    print("Foundation JAR verified.")
