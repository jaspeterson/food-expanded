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

The mod is now **Pasture & Pantry**, with its own look. The first round of art was made to match another mod, so all of it is being redone. **Start each piece from scratch** and overwrite the old file; don't touch up the old version. Read the new [style guide](STYLE.md) first.

- [ ] **ART-001: Mod icon**
  - **Make:** The icon shown for the mod in mod lists. A set farmhouse table seen slightly from above: one of our cream stoneware plates with a green rim, holding a golden roast or pie, with one or two small vegetables beside it. Transparent background.
  - **Files:** `assets/pasture_pantry/icon.png`
  - **Size:** Draw at 32×32, then export at 128×128 with nearest-neighbor scaling.
  - **Done when:** The PNG is exactly 128×128, every drawn pixel is a clean 4×4 block, and it is still readable at 32×32.
  - **Notes:**

### Tableware

These set the look for everything served on them, so do them before the dishes. Both are 3D models.

- [ ] **ART-012: Plate**
  - **Make:** A round-looking stoneware plate: warm cream glaze with tiny brown speckles and a soft sage-green rim. The rim is slightly raised, and the middle is flat so food can rest on it.
  - **Files:** `assets/pasture_pantry/models/block/plate.json`, `assets/pasture_pantry/textures/block/plate.png`
  - **Source:** `art/blockbench/plate.bbmodel`
  - **Size:** 16×16 texture. Model from 2 to 14 on X and Z, and 0 to 1.5 on Y. The flat middle is exactly 1 high and at least 8×8 wide.
  - **Reference:** `models/block/flower_pot.json` for how simple a small vanilla model is.
  - **Done when:** It reads as a round ceramic plate from above and from the side, and nothing in the middle is higher than 1.
  - **Notes:**

- [ ] **ART-013: Serving Platter**
  - **Make:** A carved wooden serving board in warm brown, with a low raised edge, a handle cut into two opposite sides, and a thin sage-green painted line just inside the edge so it matches the plate.
  - **Files:** `assets/pasture_pantry/models/block/serving_platter.json`, `assets/pasture_pantry/textures/block/serving_platter.png`
  - **Source:** `art/blockbench/serving_platter.bbmodel`
  - **Size:** 16×16 or 32×32 texture. Model from 0 to 16 on X and Z, and 0 to 2 on Y. The flat middle is exactly 1 high and at least 13×13 wide.
  - **Reference:** `textures/block/spruce_planks.png` for how vanilla draws wood grain.
  - **Done when:** Four piles of food fit on it in a two by two layout without touching the edge.
  - **Notes:**

### First ten dishes

These are flat inventory sprites, 16×16. For every one:

- Dishes in a bowl use the vanilla wooden bowl: match the shape in `art/reference/assets/minecraft/textures/item/mushroom_stew.png`, because players craft with that bowl and get it back.
- **Done when** the PNG is exactly 16×16 with a transparent background, the food is recognizable at normal inventory size, and it can't be mistaken for a vanilla food or another dish here.

- [ ] **ART-002: Reef Paella**
  - **Make:** In a wooden bowl. Golden-yellow rice topped with a piece of orange-and-white tropical fish, small green sea pickle pieces, and red tomato bits. The rice should be the main color.
  - **Files:** `assets/pasture_pantry/textures/item/reef_paella.png`
  - **Notes:**

- [ ] **ART-003: Rabbit Ragù**
  - **Make:** In a wooden bowl. Pale yellow noodles under a dark red-brown meat sauce, with a few chunks of rabbit and brown mushroom on top. The sauce is chunky and spread out, with no round meatballs.
  - **Files:** `assets/pasture_pantry/textures/item/rabbit_ragu.png`
  - **Notes:**

- [ ] **ART-004: Crimson Curry**
  - **Make:** In a wooden bowl. White rice on one side and deep crimson curry on the other, with chicken pieces in the sauce and one or two bright orange crimson fungus specks. It should look hot and a little Nether-like.
  - **Files:** `assets/pasture_pantry/textures/item/crimson_curry.png`
  - **Notes:**

- [ ] **ART-005: Bamboo Pork Stir-Fry**
  - **Make:** In a wooden bowl. A pile of glossy browned pork strips, pale yellow-green bamboo shoot slices, orange carrot strips, and a few dark green kelp shreds. The pieces are separate and chunky, with no broth.
  - **Files:** `assets/pasture_pantry/textures/item/bamboo_pork_stir_fry.png`
  - **Notes:**

- [ ] **ART-006: Borscht**
  - **Make:** In a wooden bowl. Vivid magenta-red beet soup with a white dollop in the middle and a few potato and cabbage bits. It must be easy to tell from vanilla Beetroot Soup.
  - **Files:** `assets/pasture_pantry/textures/item/borscht.png`
  - **Notes:**

- [ ] **ART-007: Cactus Beef Wrap**
  - **Make:** A flatbread wrap held diagonally, open at the top, showing brown beef, bright green cactus strips, and red tomato. No bowl.
  - **Files:** `assets/pasture_pantry/textures/item/cactus_beef_wrap.png`
  - **Notes:**

- [ ] **ART-008: Potato Pancakes**
  - **Make:** Two or three flat, thin, golden-brown fried potato pancakes, overlapping rather than neatly stacked. Ragged, crisp, darker edges with visible potato shreds and green onion flecks. No bowl or plate. The first version looked like sweet breakfast pancakes, so make these clearly savory.
  - **Files:** `assets/pasture_pantry/textures/item/potato_pancakes.png`
  - **Notes:**

- [ ] **ART-009: Apple Berry Cobbler**
  - **Make:** In a wooden bowl. Baked fruit with a lumpy golden biscuit crust on top. Red berry filling and pale apple pieces show through gaps in the crust, with a small honey highlight.
  - **Files:** `assets/pasture_pantry/textures/item/apple_berry_cobbler.png`
  - **Notes:**

- [ ] **ART-010: Chorus Sorbet**
  - **Make:** In a wooden bowl. Three scoops of pale lavender-purple sorbet in a small pyramid, with a rough, icy surface and a slice of darker purple chorus fruit on top. The first version's two smooth scoops looked like eggs, so avoid tall ovals.
  - **Files:** `assets/pasture_pantry/textures/item/chorus_sorbet.png`
  - **Notes:**

- [ ] **ART-011: Pumpkin Spice Hot Chocolate**
  - **Make:** A clear glass mug of rich chocolate brown with an orange pumpkin tint, a cream-colored whipped top, and a few orange-brown spice specks. It must read as hot chocolate, not coffee.
  - **Files:** `assets/pasture_pantry/textures/item/pumpkin_spice_hot_chocolate.png`
  - **Notes:**

### First placed dish

- [ ] **ART-014: Reef Paella, placed**
  - **Make:** The 3D version of ART-002 that players see on a plate. A wooden bowl with a mound of golden rice, a piece of tropical fish standing up out of it, and a few raised pickle and tomato pieces. Use the same colors as the sprite. This one sets the style for the other nine, so keep it simple and chunky.
  - **Files:** `assets/pasture_pantry/models/block/reef_paella.json`, `assets/pasture_pantry/textures/block/reef_paella.png`
  - **Source:** `art/blockbench/reef_paella.bbmodel`
  - **Size:** 32×32 texture. Model centered on X and Z, about 12 wide, sitting on Y 0, and no taller than 10. The game shrinks it to about half size on a plate.
  - **Reference:** `models/block/cake.json`
  - **Done when:** It is recognizable as the same dish as the sprite, and has no more than about 15 cubes.
  - **Notes:**

## Accepted

Opus moves tasks here, one line each, after checking them in the mod. Format: `- **ART-000: Name**` followed by its file paths.

_None yet._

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
