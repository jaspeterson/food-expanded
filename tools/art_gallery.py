#!/usr/bin/env python3
"""Build one page with all of the mod's art and sounds, and its open issues: build/art-gallery.html.

Usage: python3 tools/art_gallery.py [--open]

Pictures and sounds come from the mod's assets, and each one's status comes from docs/art/QUEUE.md. The issues come from
docs/ISSUES.md. The page is a single file with everything embedded, so it works offline. Needs only Python's standard
library.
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
TASK = re.compile(r"^- \[([ x!])\] \*\*((?:ART|SND)-\d+): (.+?)\*\*\n((?:[ \t]+.*\n?)*)", re.M)
ACCEPTED = re.compile(r"^- \*\*((?:ART|SND)-\d+): (.+?)\*\*(.*)$", re.M)
FILE = re.compile(r"`(assets/[^`]+\.(?:png|json))`")
EVENT = re.compile(r"`([a-z_]+(?:\.[a-z_]+)+)`")
STATUS = {"x": "review", "!": "blocked", " ": "todo"}


def png(path):
    return "data:image/png;base64," + base64.b64encode(path.read_bytes()).decode()


def ogg(path):
    return "data:audio/ogg;base64," + base64.b64encode(path.read_bytes()).decode()


def ogg_problems(path):
    """Checks one of our own sounds against the style guide. Reads the Vorbis header and the last page's position."""
    data = path.read_bytes()
    header = data.find(b"\x01vorbis")
    last = data.rfind(b"OggS")
    if header < 0 or last < 0:
        return ["not an Ogg Vorbis file"]
    channels = data[header + 11]
    rate = int.from_bytes(data[header + 12:header + 16], "little")
    seconds = int.from_bytes(data[last + 6:last + 14], "little") / max(rate, 1)
    problems = []
    if channels != 1:
        problems.append("not mono, so it plays everywhere at full volume")
    if seconds > 3:
        problems.append(f"{seconds:.1f} seconds long")
    return problems


def read_sounds(base):
    file = base / "sounds.json"
    return json.loads(file.read_text()) if file.exists() else {}


def clips(event, sounds, base, vanilla, volume=1, pitch=1):
    """Every recording that a sound event can play, following references to vanilla's events."""
    found = []
    for entry in sounds.get(event, {}).get("sounds", []):
        entry = entry if isinstance(entry, dict) else {"name": entry}
        namespace, _, name = entry["name"].rpartition(":")
        loud, high = volume * entry.get("volume", 1), pitch * entry.get("pitch", 1)
        ours = namespace == "pasture_pantry"
        where = ASSETS if ours else REFERENCE
        if entry.get("type") == "event":
            inner = clips(name, read_sounds(ASSETS) if ours else vanilla, where, vanilla, loud, high)
            found += inner or [{"name": entry["name"], "problems": ["no such sound, or `make reference` hasn't been run"]}]
            continue
        file = where / "sounds" / (name + ".ogg")
        clip = {"name": entry["name"], "volume": loud, "pitch": high, "ours": ours, "problems": []}
        if file.exists():
            clip["audio"] = ogg(file)
            clip["problems"] = ogg_problems(file) if ours else []
        else:
            clip["problems"] = ["file not found"]
        found.append(clip)
    return found


def read_queue():
    """Maps each file named in the queue to its task."""
    text = (ROOT / "docs/art/QUEUE.md").read_text().split("## Task template")[0]
    todo, _, accepted = text.partition("\n## Accepted")
    tasks = []
    todo, _, paused = todo.partition("\n## Paused")
    for (mark, number, name, body), waits in [(task, False) for task in TASK.findall(todo)] + [(task, True) for task in TASK.findall(paused)]:
        make = re.search(r"\*\*Make:\*\* (.*)", body)
        notes = re.search(r"\*\*Notes:\*\* *(.*)", body)
        # Other lines may mention another task's files, such as a reference.
        files = re.search(r"\*\*Files:\*\* (.*)", body)
        tasks.append({"id": number, "name": name, "status": "paused" if waits else STATUS[mark], "files": FILE.findall(files[1]) if files else [],
                      "events": EVENT.findall(body) if number.startswith("SND") else [],
                      "make": make[1] if make else "", "notes": notes[1] if notes else ""})
    for number, name, rest in ACCEPTED.findall(accepted):
        tasks.append({"id": number, "name": name, "status": "accepted", "files": FILE.findall(rest),
                      "events": EVENT.findall(rest) if number.startswith("SND") else [],
                      "make": "", "notes": ""})
    return tasks


def read_issues():
    """Every open issue: its number, its section, what it is about, and the possible fix."""
    issues = []
    for section in (ROOT / "docs/ISSUES.md").read_text().split("\n## ")[1:]:
        title, _, body = section.partition("\n")
        if title.strip() == "Settled":
            continue
        for line in body.splitlines():
            cells = [cell.strip().replace("\\|", "|") for cell in re.split(r"(?<!\\)\|", line.strip())[1:-1]]
            if len(cells) >= 3 and cells[0].isdigit():
                issues.append({"number": int(cells[0]), "group": title.strip(), "text": cells[1], "fix": cells[2]})
    return issues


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


# What the code plays, and how long each one has to be. None means that any length works.
ANIMATIONS = {"duck": {"idle": None, "walk": None, "swim": None, "flap": None, "dabble": 3}}
ANIMATIONS["duckling"] = ANIMATIONS["duck"]
ANIMATIONS["turkey"] = {"idle": None, "walk": None, "flap": None, "display": 4}
ANIMATIONS["poult"] = {"idle": None, "walk": None, "flap": None}
ANIMATIONS["quail"] = ANIMATIONS["quail_chick"] = ANIMATIONS["poult"]
ANIMATIONS["deer"] = ANIMATIONS["doe"] = ANIMATIONS["fawn"] = {"idle": None, "walk": None, "graze": 4}
ANIMATIONS["crab"] = {"idle": None, "walk": None, "snap": 2}
# Models that come in more than one look. The others have one texture with the same name as the model.
TEXTURES = {"turkey": ["turkey_tom", "turkey_hen"]}


def load_animal(path):
    """Reads an animal's shape, movements, and texture, and checks them for anything that the game can't show."""
    name = path.name.removesuffix(".geo.json")
    geometry = json.loads(path.read_text())["minecraft:geometry"][0]
    size = [geometry["description"]["texture_width"], geometry["description"]["texture_height"]]
    bones, problems = geometry["bones"], []
    names = [bone["name"] for bone in bones]
    if "head" not in names:
        problems.append("no bone called head")
    for bone in bones:
        if bone.get("parent", names[0]) not in names:
            problems.append(f"{bone['name']} has a missing parent")
        for cube in bone.get("cubes", []):
            if not isinstance(cube.get("uv"), list):
                problems.append(f"{bone['name']} doesn't use box UV")
            elif any(length % 1 for length in cube["size"]):
                problems.append(f"{bone['name']} has a cube that isn't a whole number of pixels")

    looks = []
    for look in TEXTURES.get(name, [name]):
        texture = ASSETS / f"textures/entity/{look}.png"
        looks.append({"name": look.replace("_", " ").capitalize(), "texture": png(texture) if texture.exists() else ""})
        if not texture.exists():
            problems.append(f"no textures/entity/{look}.png")
        else:
            real = [int.from_bytes(texture.read_bytes()[at:at + 4], "big") for at in (16, 20)]
            if real != size:
                problems.append(f"{look}.png is {real[0]}×{real[1]}, but the model expects {size[0]}×{size[1]}")

    file = path.with_name(name + ".animation.json")
    animations = json.loads(file.read_text())["animations"] if file.exists() else {}
    for wanted, length in ANIMATIONS.get(name, {}).items():
        if wanted not in animations:
            problems.append(f"no {wanted} animation")
        elif length and animations[wanted].get("animation_length") != length:
            problems.append(f"{wanted} should last {length} seconds")
    for title, animation in animations.items():
        if "animation_length" not in animation:
            problems.append(f"{title} has no length")
        for bone, channels in animation.get("bones", {}).items():
            if bone not in names:
                problems.append(f"{title} moves {bone}, which isn't in the model")
            for text in re.findall(r'"([^"]*)"', json.dumps([list(channel.values()) if isinstance(channel, dict) else channel
                                                           for channel in channels.values()])):
                if text not in ("pre", "post", "vector", "lerp_mode", "catmullrom", "linear"):
                    problems.append(f"{title} has a formula, {text}, instead of numbers")
    return {"bones": bones, "size": size, "animations": animations, "looks": looks,
            "problems": list(dict.fromkeys(problems))}


def collect():
    tasks = read_queue()
    # When a new task redraws accepted art, the new one counts as soon as it waits for review.
    owner = {file: task for task in sorted(tasks, key=lambda task: task["status"] == "review") for file in task["files"]}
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
                       for file in owner[card["path"]]["files"] if "/textures/block/" in file}
    for path in sorted((ASSETS / "animals").glob("*.geo.json")):
        add(path, "Animals", animal=load_animal(path))
        name = path.name.removesuffix(".geo.json")
        shown_on_models.update((ASSETS / f"textures/entity/{look}.png").relative_to(RESOURCES).as_posix() for look in TEXTURES.get(name, [name]))
    for path in sorted(ASSETS.rglob("*.png")):
        if path.relative_to(RESOURCES).as_posix() in shown_on_models:
            continue
        kind = path.relative_to(ASSETS).parts[:2]
        group = {("textures", "item"): "Item sprites", ("textures", "block"): "Block textures",
                 ("textures", "entity"): "Animal textures"}.get(kind, "Other")
        add(path, group, image=png(path))

    language = json.loads((ASSETS / "lang/en_us.json").read_text())
    event_owner = {event: task for task in tasks for event in task["events"]}
    sounds, vanilla = read_sounds(ASSETS), read_sounds(REFERENCE)
    for event, details in sounds.items():
        task = event_owner.get(event)
        found = clips(event, sounds, ASSETS, vanilla)
        status = task["status"] if task else "untracked"
        if status == "todo" and not any(clip.get("ours") for clip in found):
            status = "standin"
        cards.append({"path": event, "group": "Sounds", "name": language.get(details.get("subtitle"), event),
                      "task": task["id"] if task else "", "status": status, "notes": task["notes"] if task else "",
                      "clips": found})

    # Feedback on a task with several pictures needs to say which one it is about.
    for card in cards:
        if card["task"] and "clips" not in card and sum(other["task"] == card["task"] for other in cards) > 1:
            kind = " picture" if "/textures/item/" in card["path"] else ""
            card["name"] += " (" + Path(card["path"]).name.split(".")[0].replace("_", " ") + kind + ")"

    waiting = [task for task in tasks if task["status"] in ("todo", "blocked")
               and (task["events"] or not all((RESOURCES / file).exists() for file in task["files"]))]
    order = ["Animals", "3D models", "Item sprites", "Block textures", "Animal textures", "Sounds", "Other"]
    cards.sort(key=lambda card: (order.index(card["group"]), card["task"] or "Z", card["name"]))
    return {"cards": cards, "waiting": waiting, "issues": read_issues()}


def main():
    data = collect()
    template = (Path(__file__).parent / "art_gallery.html").read_text()
    payload = json.dumps(data).replace("</", "<\\/")
    out = ROOT / "build/art-gallery.html"
    out.parent.mkdir(exist_ok=True)
    out.write_text(template.replace("/*DATA*/null", payload))
    print(f"{len(data['cards'])} pieces of art and sounds, {len(data['waiting'])} tasks still to make, {len(data['issues'])} open issues.")
    print(f"Open {out}")
    if "--open" in sys.argv[1:]:
        webbrowser.open(out.as_uri())


if __name__ == "__main__":
    main()
