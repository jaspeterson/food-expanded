# Art queue

Opus adds, orders, and removes tasks. Astra works them top to bottom and changes only the checkbox and the Notes line.

| Mark | Meaning |
| --- | --- |
| `[ ]` | Ready to work on |
| `[!]` | Blocked; the question is in Notes |
| `[x]` | Finished by Astra, waiting for review |

Paths starting with `assets/` are inside `src/main/resources/`.

To see all the art so far, run `make gallery`.

## To do

- [ ] **ART-034: Wheat dough and pumpkin slice**
  - **Make:** Two changes. The raw pasta from this task is approved, so leave it alone.
    - *Wheat dough:* keep the shape and the fold, but change the color to a clean off-white to pale butter yellow. The gray-brown shading and outline make it look muddy now. Use `#fff8e0` and `#fbeec2` for most of it, `#ecd796` for the shadows and the fold, and a warm tan such as `#b8924a` for the outline.
    - *Pumpkin slice:* start over, because it reads as an orange segment or a croissant. Show what only a pumpkin has: a tall wedge cut from top to bottom, standing upright and turned slightly, with a short, crooked green-brown stem still attached at the top. The outside edge is deep orange rind with two or three darker vertical ribs, so the outline is bumpy. The cut face is paler yellow-orange, with a hollow in the middle that holds stringy darker orange pulp and three or four large cream seeds.
  - **Files:** `assets/pasture_pantry/textures/item/wheat_dough.png`, `assets/pasture_pantry/textures/item/pumpkin_slice.png`
  - **Size:** 16×16
  - **Reference:** `textures/block/pumpkin_side.png` for the ribs and rind colors.
  - **Done when:** The pumpkin slice is recognizable at inventory size without its name, from its stem, ribs, and seeds. The dough looks fresh and buttery next to `raw_pasta.png`, and still can't be mistaken for a snowball.
  - **Notes:**

- [ ] **ART-027: Hearty effect icon**
  - **Make:** Start over without the bowl. It hid the point of the heart, so the heart looked like a giant bean. Draw one whole heart, as symmetrical as vanilla's health hearts: two clear round lobes, a deep notch between them, and a sharp point at the bottom. It fills most of the icon and is warm red with a highlight at the top left. To show that it comes from a good meal, cross a small wooden spoon and an iron fork behind it, with the ends sticking out at all four corners. No steam.
  - **Files:** `assets/pasture_pantry/textures/mob_effect/hearty.png`
  - **Size:** 18×18, with a 1-pixel empty border.
  - **Reference:** `textures/mob_effect/health_boost.png`. Ours must look clearly different from it.
  - **Done when:** At actual size, the first thing you see is a heart.
  - **Notes:**

- [ ] **ART-035: Skillet**
  - **Make:** A heavy cast-iron frying pan that sits on top of a campfire, next to the stockpot (`models/block/stockpot.json`), and looks like part of the same set. The pan is wide, low, and dark, with its corners cut or stepped so that it reads as round. The rim is a little lighter where it has worn. One straight handle sticks out from the middle of the north side: a short iron neck, then a warm wooden grip with an iron cap or hanging hole at the end. The inside is slightly smoother and darker than the outside. There are two versions of the same model. `skillet` is dry. `skillet_greased` adds a thin, shiny film of golden oil over the floor, with two or three small highlights and an uneven edge so that some iron shows around it. The game draws the food, so don't include any.
  - **Files:** `assets/pasture_pantry/models/block/skillet.json`, `assets/pasture_pantry/models/block/skillet_greased.json`, `assets/pasture_pantry/textures/block/skillet.png`
  - **Source:** `art/blockbench/skillet.bbmodel`
  - **Size:** 32×32 texture, shared by both models. The pan fits in X 1–15, Y 0–3, Z 1–15, and the handle reaches north to about Z -5, between Y 1 and Y 3. The top of the inside floor must be at exactly Y 1, and the floor must be at least 10×10 units, because the food is placed there. The oil lies no higher than Y 1.1.
  - **Reference:** `textures/block/cauldron_side.png` for the iron. Use the iron and tool wood colors from the style guide.
  - **Done when:** It reads as a frying pan from above and from the side, it is easy to tell greased from dry while standing in front of it, and it matches the stockpot.
  - **Notes:**

- [ ] **ART-036: Fried Egg**
  - **Make:** One sunny-side-up egg seen from above at a slight angle: a soft, uneven white with a thin, crisp golden-brown edge, and a round, bright yolk a little off center with one highlight. No plate or pan. It is also drawn lying flat in the skillet and on plates, so it should look right from straight above.
  - **Files:** `assets/pasture_pantry/textures/item/fried_egg.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/egg.png` for the outline weight.
  - **Done when:** It is obviously a fried egg at inventory size, and the white is still easy to see on the cream plate.
  - **Notes:**

- [ ] **ART-037: Cooking Oil**
  - **Make:** A glass bottle of clear, golden sunflower oil with a cork. It must not look like vanilla's honey bottle or a potion: make it taller and slimmer, with a long neck, filled almost to the top with bright yellow oil that is lighter than honey. Put a small cream paper label on the front with a simple yellow sunflower on it.
  - **Files:** `assets/pasture_pantry/textures/item/cooking_oil.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/honey_bottle.png` and `textures/item/potion.png`. Ours must look clearly different from both.
  - **Done when:** Next to those two at inventory size, you can tell which one is cooking oil without reading its name.
  - **Notes:**

## Accepted

Opus moves tasks here, one line each, after checking them in the mod. Format: `- **ART-000: Name**` followed by its file paths.

- **ART-001: Mod icon** `assets/pasture_pantry/icon.png`
- **ART-002: Reef Paella** `assets/pasture_pantry/textures/item/reef_paella.png`
- **ART-003: Rabbit Ragù** `assets/pasture_pantry/textures/item/rabbit_ragu.png`
- **ART-004: Crimson Curry** `assets/pasture_pantry/textures/item/crimson_curry.png`
- **ART-005: Bamboo Pork Stir-Fry** `assets/pasture_pantry/textures/item/bamboo_pork_stir_fry.png`
- **ART-006: Borscht** `assets/pasture_pantry/textures/item/borscht.png`
- **ART-007: Cactus Beef Wrap** `assets/pasture_pantry/textures/item/cactus_beef_wrap.png`
- **ART-008: Potato Pancakes** `assets/pasture_pantry/textures/item/potato_pancakes.png`
- **ART-009: Apple Berry Cobbler** `assets/pasture_pantry/textures/item/apple_berry_cobbler.png`
- **ART-011: Pumpkin Spice Hot Chocolate** `assets/pasture_pantry/textures/item/pumpkin_spice_hot_chocolate.png`
- **ART-012: Plate** `assets/pasture_pantry/models/block/plate.json`, `assets/pasture_pantry/textures/block/plate.png`
- **ART-013: Serving Platter** `assets/pasture_pantry/models/block/serving_platter.json`, `assets/pasture_pantry/textures/block/serving_platter.png`
- **ART-014: Reef Paella, placed** `assets/pasture_pantry/models/block/reef_paella.json`, `assets/pasture_pantry/textures/block/reef_paella.png`
- **ART-010: Chorus Sorbet** `assets/pasture_pantry/textures/item/chorus_sorbet.png`
- **ART-015: Rabbit Ragù, placed** `assets/pasture_pantry/models/block/rabbit_ragu.json`, `assets/pasture_pantry/textures/block/rabbit_ragu.png`
- **ART-016: Crimson Curry, placed** `assets/pasture_pantry/models/block/crimson_curry.json`, `assets/pasture_pantry/textures/block/crimson_curry.png`
- **ART-017: Bamboo Pork Stir-Fry, placed** `assets/pasture_pantry/models/block/bamboo_pork_stir_fry.json`, `assets/pasture_pantry/textures/block/bamboo_pork_stir_fry.png`
- **ART-018: Borscht, placed** `assets/pasture_pantry/models/block/borscht.json`, `assets/pasture_pantry/textures/block/borscht.png`
- **ART-019: Cactus Beef Wrap, placed** `assets/pasture_pantry/models/block/cactus_beef_wrap.json`, `assets/pasture_pantry/textures/block/cactus_beef_wrap.png`
- **ART-020: Potato Pancakes, placed** `assets/pasture_pantry/models/block/potato_pancakes.json`, `assets/pasture_pantry/textures/block/potato_pancakes.png`
- **ART-022: Chorus Sorbet, placed** `assets/pasture_pantry/models/block/chorus_sorbet.json`, `assets/pasture_pantry/textures/block/chorus_sorbet.png`
- **ART-023: Pumpkin Spice Hot Chocolate, placed** `assets/pasture_pantry/models/block/pumpkin_spice_hot_chocolate.json`, `assets/pasture_pantry/textures/block/pumpkin_spice_hot_chocolate.png`
- **ART-021: Apple Berry Cobbler, placed** `assets/pasture_pantry/models/block/apple_berry_cobbler.json`, `assets/pasture_pantry/textures/block/apple_berry_cobbler.png`
- **ART-024: Kitchen Counter** `assets/pasture_pantry/models/block/kitchen_counter.json`, `assets/pasture_pantry/textures/block/kitchen_counter.png`
- **ART-025: Stockpot** `assets/pasture_pantry/models/block/stockpot.json`, `assets/pasture_pantry/models/block/stockpot_filled.json`, `assets/pasture_pantry/textures/block/stockpot.png`
- **ART-026: Kitchen Knife** `assets/pasture_pantry/textures/item/kitchen_knife.png`
- **ART-028: Tomatoes** `assets/pasture_pantry/textures/item/tomato.png`, `assets/pasture_pantry/textures/item/tomato_seeds.png`, `assets/pasture_pantry/textures/block/tomatoes_stage0.png`, `assets/pasture_pantry/textures/block/tomatoes_stage1.png`, `assets/pasture_pantry/textures/block/tomatoes_stage2.png`, `assets/pasture_pantry/textures/block/tomatoes_stage3.png`, `assets/pasture_pantry/textures/block/wild_tomatoes.png`
- **ART-029: Onions** `assets/pasture_pantry/textures/item/onion.png`, `assets/pasture_pantry/textures/block/onions_stage0.png`, `assets/pasture_pantry/textures/block/onions_stage1.png`, `assets/pasture_pantry/textures/block/onions_stage2.png`, `assets/pasture_pantry/textures/block/onions_stage3.png`, `assets/pasture_pantry/textures/block/wild_onions.png`
- **ART-030: Cabbages** `assets/pasture_pantry/textures/item/cabbage.png`, `assets/pasture_pantry/textures/item/cabbage_seeds.png`, `assets/pasture_pantry/textures/block/cabbages_stage0.png`, `assets/pasture_pantry/textures/block/cabbages_stage1.png`, `assets/pasture_pantry/textures/block/cabbages_stage2.png`, `assets/pasture_pantry/textures/block/cabbages_stage3.png`, `assets/pasture_pantry/textures/block/wild_cabbages.png`
- **ART-031: Garlic** `assets/pasture_pantry/textures/item/garlic.png`, `assets/pasture_pantry/textures/block/garlic_crop_stage0.png`, `assets/pasture_pantry/textures/block/garlic_crop_stage1.png`, `assets/pasture_pantry/textures/block/garlic_crop_stage2.png`, `assets/pasture_pantry/textures/block/garlic_crop_stage3.png`, `assets/pasture_pantry/textures/block/wild_garlic.png`
- **ART-032: Corn** `assets/pasture_pantry/textures/item/corn.png`, `assets/pasture_pantry/textures/item/corn_kernels.png`, `assets/pasture_pantry/textures/item/roasted_corn.png`, `assets/pasture_pantry/textures/block/corn_crop_stage0.png`, `assets/pasture_pantry/textures/block/corn_crop_stage1.png`, `assets/pasture_pantry/textures/block/corn_crop_stage2_bottom.png`, `assets/pasture_pantry/textures/block/corn_crop_stage2_top.png`, `assets/pasture_pantry/textures/block/corn_crop_stage3_bottom.png`, `assets/pasture_pantry/textures/block/corn_crop_stage3_top.png`, `assets/pasture_pantry/textures/block/wild_corn.png`
- **ART-033: Rice** `assets/pasture_pantry/textures/item/rice.png`, `assets/pasture_pantry/textures/block/rice_crop_stage0.png`, `assets/pasture_pantry/textures/block/rice_crop_stage1.png`, `assets/pasture_pantry/textures/block/rice_crop_stage2_bottom.png`, `assets/pasture_pantry/textures/block/rice_crop_stage2_top.png`, `assets/pasture_pantry/textures/block/rice_crop_stage3_bottom.png`, `assets/pasture_pantry/textures/block/rice_crop_stage3_top.png`
- **ART-034: Raw pasta** `assets/pasture_pantry/textures/item/raw_pasta.png`

## Task template

```markdown
- [ ] **ART-000: Name**
  - **Make:** What it is, what it should look like, and what it sits next to in game.
  - **Files:** Every exported file, with its exact path.
  - **Source:** `art/blockbench/<name>.bbmodel`, for 3D models only.
  - **Size:** Texture size, and model bounds for 3D models.
  - **Reference:** The closest vanilla asset, inside `art/reference/assets/minecraft/`.
  - **Done when:** Something that can be checked by looking at the files.
  - **Notes:**
```
