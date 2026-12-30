#!/usr/bin/env python3
"""Unpack vanilla Minecraft's food and tableware art into art/reference/ (gitignored) for style matching.

Run ./gradlew build once first, so Gradle has downloaded Minecraft.
"""
import re
import shutil
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
WANTED = re.compile(r"assets/minecraft/(textures/(item|block)/.*\.png|models/(item|block)/.*\.json)")


def main():
    version = re.search(r"^minecraft_version=(.+)$", (ROOT / "gradle.properties").read_text(), re.M)[1].strip()
    jar = Path.home() / ".gradle/caches/fabric-loom" / version / "minecraft-client.jar"
    if not jar.exists():
        sys.exit(f"{jar} not found. Run ./gradlew build first.")
    out = ROOT / "art/reference"
    shutil.rmtree(out, ignore_errors=True)
    with zipfile.ZipFile(jar) as archive:
        names = [name for name in archive.namelist() if WANTED.fullmatch(name)]
        archive.extractall(out, names)
    print(f"Unpacked {len(names)} vanilla files into {out.relative_to(ROOT)}/")


if __name__ == "__main__":
    main()
