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

`python3 tools/art_reference.py` unpacks vanilla's textures and models into `art/reference/`. Git ignores that folder. Use it to compare shading, outlines, and proportions. Don't copy its pixels.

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

## Names and locations

Use lowercase `snake_case`.

| What | Where |
| --- | --- |
| Blockbench source (3D models only) | `art/blockbench/<name>.bbmodel` |
| Item texture | `src/main/resources/assets/pasture_pantry/textures/item/<name>.png` |
| Block or placed food texture | `src/main/resources/assets/pasture_pantry/textures/block/<name>.png` |
| Block or placed food model | `src/main/resources/assets/pasture_pantry/models/block/<name>.json` |

Models in `models/block/placeholder/` are Opus's temporary stand-ins. Leave them alone; Opus swaps them for yours.

Opus writes the JSON for flat item sprites, so those tasks need only a texture.
