#!/usr/bin/env python3
"""Build one page showing all of the mod's art: build/art-gallery.html.

Usage: python3 tools/art_gallery.py [--open]

Pictures come from the mod's assets and each one's status comes from docs/art/QUEUE.md. The page is a single
file with everything embedded, so it works offline. Needs only Python's standard library.
"""
import base64
import json
import re
import sys
import webbrowser
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
RESOURCES = ROOT / "src/main/resources"
ASSETS = RESOURCES / "assets/pasture_pantry"
REFERENCE = ROOT / "art/reference/assets/minecraft"
TASK = re.compile(r"^- \[([ x!])\] \*\*(ART-\d+): (.+?)\*\*\n((?:[ \t]+.*\n?)*)", re.M)
ACCEPTED = re.compile(r"^- \*\*(ART-\d+): (.+?)\*\*(.*)$", re.M)
FILE = re.compile(r"`(assets/[^`]+\.(?:png|json))`")
STATUS = {"x": "review", "!": "blocked", " ": "todo"}


def png(path):
    return "data:image/png;base64," + base64.b64encode(path.read_bytes()).decode()


def read_queue():
    """Maps each file named in the queue to its task."""
    text = (ROOT / "docs/art/QUEUE.md").read_text().split("## Task template")[0]
    todo, _, accepted = text.partition("\n## Accepted")
    tasks = []
    for mark, number, name, body in TASK.findall(todo):
        make = re.search(r"\*\*Make:\*\* (.*)", body)
        notes = re.search(r"\*\*Notes:\*\* *(.*)", body)
        tasks.append({"id": number, "name": name, "status": STATUS[mark], "files": FILE.findall(body),
                      "make": make[1] if make else "", "notes": notes[1] if notes else ""})
    for number, name, rest in ACCEPTED.findall(accepted):
        tasks.append({"id": number, "name": name, "status": "accepted", "files": FILE.findall(rest),
                      "make": "", "notes": ""})
    return tasks


def locate(kind, name):
    """Finds a texture or model by its game ID in our assets, or in the unpacked vanilla ones."""
    namespace, _, path = name.rpartition(":")
    base = ASSETS if namespace == "pasture_pantry" else REFERENCE
    file = base / kind / (path + (".png" if kind == "textures" else ".json"))
    return file if file.exists() else None


def load_model(path):
    """Merges a block model with its parents and embeds its textures."""
    elements, textures, seen = None, {}, set()
    while path and path not in seen:
        seen.add(path)
        data = json.loads(path.read_text())
        elements = elements or data.get("elements")
        textures = {**data.get("textures", {}), **textures}
        path = locate("models", data["parent"]) if "parent" in data else None
    if not elements:
        return None

    images, missing = {}, []
    for key in textures:
        value = textures[key]
        for _ in range(10):
            value = value.get("sprite", "") if isinstance(value, dict) else value
            if not value.startswith("#"):
                break
            value = textures.get(value[1:], "")
        file = locate("textures", value) if value else None
        if file:
            images[key] = png(file)
        else:
            missing.append(value or key)
    return {"elements": elements, "textures": images, "missing": sorted(set(missing))}


def collect():
    tasks = read_queue()
    owner = {file: task for task in tasks for file in task["files"]}
    cards = []

    def add(path, group, **extra):
        asset = path.relative_to(RESOURCES).as_posix()
        task = owner.get(asset)
        cards.append({"path": asset, "group": group,
                      "name": task["name"] if task else path.stem.replace("_", " ").capitalize(),
                      "task": task["id"] if task else "", "status": task["status"] if task else "untracked",
                      "notes": task["notes"] if task else "", **extra})

    # models/item only repeats block models with hand and inventory positions, so it isn't art to review.
    for path in sorted((ASSETS / "models/block").rglob("*.json")):
        # Models with no shapes of their own only put a texture on a vanilla shape, such as a crop's.
        if "placeholder" not in path.parts and "elements" in json.loads(path.read_text()):
            add(path, "3D models", model=load_model(path))
    shown_on_models = {file for card in cards if card["task"]
                       for file in owner[card["path"]]["files"] if file.endswith(".png")}
    for path in sorted(ASSETS.rglob("*.png")):
        if path.relative_to(RESOURCES).as_posix() in shown_on_models:
            continue
        kind = path.relative_to(ASSETS).parts[:2]
        group = {("textures", "item"): "Item sprites", ("textures", "block"): "Block textures",
                 ("textures", "entity"): "Animal textures"}.get(kind, "Other")
        add(path, group, image=png(path))

    # Feedback on a task with several pictures needs to say which one it is about.
    for card in cards:
        if card["task"] and sum(other["task"] == card["task"] for other in cards) > 1:
            card["name"] += " (" + Path(card["path"]).stem.replace("_", " ") + ")"

    waiting = [task for task in tasks if task["status"] in ("todo", "blocked")
               and not all((RESOURCES / file).exists() for file in task["files"])]
    order = ["3D models", "Item sprites", "Block textures", "Animal textures", "Other"]
    cards.sort(key=lambda card: (order.index(card["group"]), card["task"] or "Z", card["name"]))
    return {"cards": cards, "waiting": waiting}


def main():
    data = collect()
    template = (Path(__file__).parent / "art_gallery.html").read_text()
    payload = json.dumps(data).replace("</", "<\\/")
    out = ROOT / "build/art-gallery.html"
    out.parent.mkdir(exist_ok=True)
    out.write_text(template.replace("/*DATA*/null", payload))
    print(f"{len(data['cards'])} pieces of art, {len(data['waiting'])} tasks still to draw.")
    print(f"Open {out}")
    if "--open" in sys.argv[1:]:
        webbrowser.open(out.as_uri())


if __name__ == "__main__":
    main()
