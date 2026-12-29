# Art style and technical rules

New art should look like it shipped with Farmer's Delight. When in doubt, open the closest existing asset and match it.

## Reference assets

`./gradlew artReference` unpacks Farmer's Delight's textures and models into `art/reference/`. Git ignores that folder. Use it to compare palette, shading, and proportions. Don't edit those files, and don't copy their pixels into ours.

## Textures

- 16×16 PNG with transparency, unless the task gives another size.
- Hard pixel edges: no anti-aliasing, blur, or gradients. Item sprites have no semi-transparent pixels.
- Light comes from the top left.
- Use a small set of shades per material, and shift hue as well as brightness between them.
- Item sprites have a darker outline tinted with the food's own color, not pure black.
- The food must be recognizable at normal inventory size.

## Block models

- Use Blockbench's **Java Block/Item** format.
- One block is 16×16×16 units. Stay within the bounds given in the task.
- Use as few cubes as the shape allows, and remove faces that can never be seen.
- The front of the model faces north.
- Set a `particle` texture on every model.
- Texture references use our namespace, such as `food_expanded:block/example`. Check this after each export, because Blockbench can leave out the namespace.
- Foods served in portions get one model per stage, named like Farmer's Delight's: `<name>_stage0` is full, higher numbers have more eaten, and `<name>_leftovers` is empty.

## Names and locations

Use lowercase `snake_case`.

| What | Where |
| --- | --- |
| Blockbench source (3D models only) | `art/blockbench/<name>.bbmodel` |
| Item texture | `src/main/resources/assets/food_expanded/textures/item/<name>.png` |
| Block texture | `src/main/resources/assets/food_expanded/textures/block/<name>.png` |
| Block model | `src/main/resources/assets/food_expanded/models/block/<name>.json` |

Opus writes the JSON for flat item sprites, so those tasks need only a texture.
