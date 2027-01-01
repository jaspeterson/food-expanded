# Art style and technical rules

## The look

Pasture & Pantry looks like a lived-in farmhouse kitchen, drawn in vanilla Minecraft's style. New art should sit comfortably next to vanilla items and still be recognizable as ours.

- **Our own work:** draw everything from scratch. Don't look at, trace, or recolor art from Farmer's Delight or any other mod. Vanilla Minecraft is the only reference.
- **Warm and natural:** butter yellow, baked browns, tomato red, leafy green, cream. Strong color belongs to the food, and tools and tableware stay quieter.
- **Our signature:** tableware is cream stoneware with small brown speckles and a sage-green rim. Kitchen tools are dark iron with warm wooden handles.
- **Generous:** food looks freshly made and piled high. Meat and butchery are tidy, never bloody.

Shared colors, darkest to lightest:

| Material | Colors |
| --- | --- |
| Stoneware | `#8f7f66` `#c2b08f` `#e2d5b8` `#f5edd8` |
| Sage rim | `#4f6448` `#6f8763` `#93a982` |
| Tool wood | `#4a2f1b` `#6e4727` `#946339` `#b98350` |
| Iron | `#2b2d30` `#45494d` `#6b7074` `#9ba0a3` |

## Reference

`python3 tools/art_reference.py` unpacks vanilla's textures, models, and sounds into `art/reference/`. Git ignores that folder. Use it to compare shading, outlines, and proportions. Don't copy its pixels.

## Textures

- 16×16 PNG with transparency, unless the task gives another size.
- Hard pixel edges: no anti-aliasing, blur, or gradients. Item sprites have no semi-transparent pixels.
- Light comes from the top left.
- Use a small set of shades per material, and shift hue as well as brightness between them.
- Item sprites have a darker outline tinted with the object's own color, not pure black.
- Everything must be recognizable at normal inventory size.

## 3D models

- Use Blockbench's **Java Block/Item** format.
- One block is 16×16×16 units. Stay within the bounds given in the task.
- Use as few cubes as the shape allows, and remove faces that can never be seen.
- The front of the model faces north.
- Set a `particle` texture on every model.
- Texture references use our namespace, such as `pasture_pantry:block/example`. Check this after each export, because Blockbench can leave out the namespace.
- Food models sit on Y 0 and are centered, so they rest on a plate correctly.
- Food that is eaten in portions gets one model per stage: `<name>_stage0` is full, higher numbers have more eaten, and `<name>_empty` is just the dish.

## Animals

An animal is a model with moving parts, a texture, and a set of animations. The code only decides when each animation plays. The shape and all of the movement are yours.

- Use Blockbench's **Bedrock Entity** format. It works for our Java mod, because the game reads its files directly. Don't use Modded Entity, which exports Java code.
- Export the model with **Export Bedrock Geometry** as `<name>.geo.json`, and the animations with **Save All Animations** as `<name>.animation.json`. Name the animations exactly as in the task, with no prefix.
- **Box UV only.** Cubes have whole-number sizes. They may be turned, and may use inflate and mirror.
- It faces north, like our blocks, and stands on Y 0 in the middle of the grid.
- One bone must be called `head`, with its pivot where the neck bends. The game turns it to look around, on top of the animations. Name and arrange the other bones as you like.
- Every bone's pivot goes where the part would really bend. Overlap parts a little at the joints, so that no gaps open when they move.
- Keyframes use plain numbers and linear or smooth (catmull-rom) curves. No formulas, bezier curves, sounds, or particles.
- Animations that play at the same time add up, so only move what each one needs, and start from the normal pose.
- Textures may be any size the task gives, with hard pixel edges, and fully clear or fully solid pixels only.
- The gallery plays every animation, and lists anything the game can't show in red.

## Names and locations

Use lowercase `snake_case`.

| What | Where |
| --- | --- |
| Blockbench source (3D models only) | `art/blockbench/<name>.bbmodel` |
| Item texture | `src/main/resources/assets/pasture_pantry/textures/item/<name>.png` |
| Block or placed food texture | `src/main/resources/assets/pasture_pantry/textures/block/<name>.png` |
| Block or placed food model | `src/main/resources/assets/pasture_pantry/models/block/<name>.json` |
| Animal model | `src/main/resources/assets/pasture_pantry/animals/<name>.geo.json` |
| Animal animations | `src/main/resources/assets/pasture_pantry/animals/<name>.animation.json` |
| Animal texture | `src/main/resources/assets/pasture_pantry/textures/entity/<name>.png` |

Models in `models/block/placeholder/` and `animals/placeholder/` are Opus's temporary stand-ins. Leave them alone; Opus swaps them for yours.

Opus writes the JSON for flat item sprites, so those tasks need only a texture.

## Sounds

Our kitchen sounds close, warm, and handmade: iron, wood, stone, water, and hot fat. Sounds are small and satisfying, never sharp or loud, because players hear them hundreds of times. They should sit comfortably next to vanilla's.

### How sounds work

The code only says when a sound event plays, such as `skillet.flip`. Everything about how it sounds is yours, in `src/main/resources/assets/pasture_pantry/sounds.json`:

```json
"skillet.flip": {
  "subtitle": "subtitles.pasture_pantry.skillet.flip",
  "sounds": [
    {"name": "pasture_pantry:skillet/flip1", "volume": 0.8},
    {"name": "pasture_pantry:skillet/flip2", "volume": 0.8, "pitch": 1.05}
  ]
}
```

- The game picks one entry at random each time, and shifts its pitch by up to 5% either way.
- `volume` goes from just above 0 to 1. The final pitch must stay between 0.5 and 2.
- Until a sound is made, its event plays a vanilla sound, with `"type": "event"`. If a vanilla sound is already the best choice, you may keep or adjust it. Say so in Notes.

### Files

- Save them as `src/main/resources/assets/pasture_pantry/sounds/<group>/<name><number>.ogg`, such as `sounds/skillet/flip1.ogg` for `skillet.flip`.
- **Ogg Vorbis, mono, 44.1 kHz.** Stereo sounds ignore distance and play everywhere, so mono is a must. For example: `ffmpeg -i flip1.wav -ac 1 -ar 44100 -c:a libvorbis -q:a 4 flip1.ogg`
- Start within 10 ms, with no silence before the sound, and fade the end out so that it doesn't click.
- Keep peaks below -3 dBFS. Set loudness with `volume` in the JSON, not by making quiet files.
- A sound for a single action is under 1 second. Nothing is longer than 3 seconds.
- Make at least three recordings of anything that repeats, and vary their timing and texture, not only their pitch.

### No static

The first drafts all had static in them, and the user asked for it to go, even from the sounds they liked. It came from the shared building blocks in `cooking.py`: `air` is white noise through a weak filter, and `tap`, `drop`, `splash`, and `grains` all add some of it, so that even a knock on wood hissed. Don't use them as they are.

**Never lay noise under a sound as a bed.** Build each sound from separate events with silence between them:

| For | Use |
| --- | --- |
| Knocks, taps, and things set down | A few tones that fade at different speeds, started by a single smooth pulse of 1 to 3 ms. Wood fades within 0.1 seconds, stoneware and iron a little later. No noise. |
| Bubbles, drips, and glugs | One sine tone for each bubble that rises a little in pitch as it fades. Big bubbles are low and slow, and small ones high and short. Vary size, time, and loudness. No noise. |
| Sizzling, crackling, and fire | Hundreds of single, tiny pops, each only a few milliseconds long with its own pitch, in uneven clusters with gaps. Dense for a sizzle, sparse for a fire. |
| Scrapes, creaks, and rubbing | A fast, uneven row of tiny knocks on the same material. |
| Leaves, straw, paper, and grain | Many separate, short ticks and flicks with gaps. |
| Breath, wind, wings, and steam | The only place for noise. Filter it steeply on both sides (24 dB per octave or more), leave nothing above 6 kHz, let its loudness move all the time, and keep it at least 12 dB below the main sound. Most sounds need none. |

Don't make anything louder by distorting it, such as with `tanh`. That adds hiss too.

**Look at every file before you call it done:**

```sh
ffmpeg -y -i boil1.ogg -lavfi "aformat=channel_layouts=mono,showspectrumpic=s=840x400:legend=0:fscale=lin:stop=12000:drange=70" /tmp/boil1.png
```

Time runs from left to right, and pitch from bottom to top. A clean sound has lines, dots, and curves on black. Static is an even haze from bottom to top that lasts longer than a moment. `brick_oven/done1.ogg` is a clean example, and the first `skillet/done1.ogg` was nothing but haze. If you see haze, take the sound apart and build it differently. Turning it down or filtering it isn't enough.

### Where sounds come from

There are two ways, and they can be mixed. Use whichever sounds better.

- **Made with a script.** Synthesize them with Python and `ffmpeg`. Use only Python's standard library. This suits bells, bubbles, taps, and other simple sounds.
- **Cut from a real recording,** if it is **CC0** (public domain). This is the better choice for animal voices, and for anything that still sounds artificial after an honest try.

Either way, save the script that makes the final files as `art/sounds/<group>.py`, so that a sound can be changed later.

For recordings:

- **CC0 only.** Read the license on the recording's own page, because search filters and collections can be wrong. CC BY, CC BY-NC, "royalty-free", "free for personal use", and no license at all are not allowed. Neither is anything that was clearly taken from a game, a film, or a TV show, even if its page says CC0. If you aren't sure, leave it.
- **Write it down.** Add a row to `art/sounds/SOURCES.md` before you use a recording. Save the part that you cut from as `art/sounds/recordings/<group>_<number>.flac`, no more than a few seconds long.
- **Make it ours.** Cut it tightly, take out hum, wind, and background hiss, and match its loudness and tone to our other sounds. A recording may have a little more haze in its picture than a script does, but you shouldn't hear any static in the quiet parts.
- **No accounts.** If a site only gives the file to people who are logged in, mark the task `[!]` and put the links in its Notes. The user can download them.

Never copy vanilla's sound files into the mod, or anything from another mod. Vanilla's are in `art/reference/assets/minecraft/sounds/` for comparing length, loudness, and tone only.

If neither way works, mark the task `[!]` and say what is missing.

### Checking them

Measure each file with `ffprobe` and `ffmpeg -af volumedetect`, and compare it with the vanilla sound that it replaces. Look at the picture of each file too, as described in [No static](#no-static). Be honest in Notes about anything you couldn't judge by listening. The user listens to every sound in the gallery before it is accepted.
