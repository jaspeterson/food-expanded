#!/usr/bin/env python3
"""Unpack vanilla Minecraft's art and sounds into art/reference/ (gitignored) for style matching.

Run ./gradlew build once first, so Gradle has downloaded Minecraft.
"""
import json
import re
import shutil
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
WANTED = re.compile(r"assets/minecraft/(textures/(item|block|mob_effect|gui/sprites/hud/heart|entity/(chicken|cow|pig|rabbit|sheep|turtle))/.*\.png|models/(item|block)/.*\.json)")

SOUNDS = re.compile(r"minecraft/(sounds\.json|sounds/(block|dig|entity|fire|item|liquid|mob/(chicken|goat|parrot|sheep|silverfish|turtle)|random|step)/.*\.ogg)")


def unpack_sounds(version, out):
    """Sounds aren't in the game's jar. Gradle downloads them under names that only the index knows."""
    assets = Path.home() / ".gradle/caches/fabric-loom/assets"
    indexes = sorted(assets.glob(f"indexes/{version}-*.json"))
    if not indexes:
        print("No sounds found. Run `make run` or `make photos` once to download them, then try again.")
        return 0
    count = 0
    for name, entry in json.loads(indexes[-1].read_text())["objects"].items():
        source = assets / "objects" / entry["hash"][:2] / entry["hash"]
        if SOUNDS.fullmatch(name) and source.exists():
            target = out / "assets" / name
            target.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(source, target)
            count += 1
    return count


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
    sounds = unpack_sounds(version, out)
    print(f"Unpacked {len(names)} vanilla pictures and models and {sounds} sound files into {out.relative_to(ROOT)}/")


if __name__ == "__main__":
    main()
