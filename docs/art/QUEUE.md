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

### Changes

- [ ] **ART-010: Chorus Sorbet**
  - **Make:** The same sorbet, now served like a classic ice cream sundae. Replace the wooden bowl with a clear, footed sundae glass: a flared, tulip-shaped cup with a scalloped rim, a short stem, and a round base. Draw the glass like the mug in `pumpkin_spice_hot_chocolate.png`, with the same pale blue-gray edges and white highlights, and let some of the purple sorbet show through the cup. Three lavender scoops are piled above the rim, with a wedge of darker chorus fruit on top.
  - **Files:** `assets/pasture_pantry/textures/item/chorus_sorbet.png`
  - **Size:** 16×16. Use the full height, since the glass is tall.
  - **Done when:** It reads as an ice cream sundae in a glass at inventory size, with no wooden bowl, and matches the hot chocolate's glass.
  - **Notes:**

### Placed dishes

The 3D versions that players see on plates and platters. ART-014, the placed Reef Paella, is approved and sets the style. Open `art/blockbench/reef_paella.bbmodel` first and match its bowl, chunkiness, and level of detail. For every one:

- **Source** is `art/blockbench/<name>.bbmodel`, with the same name as the files.
- **Size** is a 32×32 texture. The model is centered on X and Z and sits on Y 0. Unless the task says otherwise, it is about 12 wide and no taller than 10.
- Use the same colors as the dish's approved sprite in `assets/pasture_pantry/textures/item/`.
- **Done when** it is recognizable as the same dish as its sprite, still reads clearly at half size, and has no more than about 15 cubes.

- [ ] **ART-015: Rabbit Ragù, placed**
  - **Make:** A wooden bowl with loops of pale noodles around the edge and a chunky mound of dark red-brown sauce on top. A few diced rabbit pieces and one brown mushroom cap stick up out of it.
  - **Files:** `assets/pasture_pantry/models/block/rabbit_ragu.json`, `assets/pasture_pantry/textures/block/rabbit_ragu.png`
  - **Notes:**

- [ ] **ART-016: Crimson Curry, placed**
  - **Make:** A wooden bowl split diagonally: a raised mound of white rice on one side and lower crimson sauce on the other, with chicken pieces and one or two small orange fungus bits standing out of the sauce.
  - **Files:** `assets/pasture_pantry/models/block/crimson_curry.json`, `assets/pasture_pantry/textures/block/crimson_curry.png`
  - **Notes:**

- [ ] **ART-017: Bamboo Pork Stir-Fry, placed**
  - **Make:** A wooden bowl with a loose pile of strips lying at different angles: browned pork, pale bamboo, orange carrot, and dark kelp.
  - **Files:** `assets/pasture_pantry/models/block/bamboo_pork_stir_fry.json`, `assets/pasture_pantry/textures/block/bamboo_pork_stir_fry.png`
  - **Notes:**

- [ ] **ART-018: Borscht, placed**
  - **Make:** A wooden bowl of flat, bright magenta soup just below the rim, with a raised white dollop of cream in the middle and a few potato and cabbage cubes breaking the surface.
  - **Files:** `assets/pasture_pantry/models/block/borscht.json`, `assets/pasture_pantry/textures/block/borscht.png`
  - **Notes:**

- [ ] **ART-019: Cactus Beef Wrap, placed**
  - **Make:** The wrap lying on its side with no bowl: a thick rolled flatbread, closed at one end, with cactus strips, diced beef, and tomato showing at the open end.
  - **Files:** `assets/pasture_pantry/models/block/cactus_beef_wrap.json`, `assets/pasture_pantry/textures/block/cactus_beef_wrap.png`
  - **Size:** About 13 long, 6 wide, and no taller than 6.
  - **Notes:**

- [ ] **ART-020: Potato Pancakes, placed**
  - **Make:** Three thin fritters with no bowl, overlapping in a loose, tilted stack, with uneven edges, pale shreds, and green onion flecks.
  - **Files:** `assets/pasture_pantry/models/block/potato_pancakes.json`, `assets/pasture_pantry/textures/block/potato_pancakes.png`
  - **Size:** About 11 wide and no taller than 5.
  - **Notes:**

- [ ] **ART-021: Apple Berry Cobbler, placed**
  - **Make:** A wooden bowl of red berry filling with three lumpy golden biscuit clusters raised above it, and pale apple pieces showing in the gaps.
  - **Files:** `assets/pasture_pantry/models/block/apple_berry_cobbler.json`, `assets/pasture_pantry/textures/block/apple_berry_cobbler.png`
  - **Notes:**

- [ ] **ART-022: Chorus Sorbet, placed**
  - **Make:** The 3D version of ART-010: a footed sundae glass with three scoops of lavender sorbet and a wedge of chorus fruit on top. Draw the glass as solid pale-blue edges and highlights with open gaps between them, because see-through pixels don't work here.
  - **Files:** `assets/pasture_pantry/models/block/chorus_sorbet.json`, `assets/pasture_pantry/textures/block/chorus_sorbet.png`
  - **Size:** About 9 wide and no taller than 14.
  - **Notes:**

- [ ] **ART-023: Pumpkin Spice Hot Chocolate, placed**
  - **Make:** A clear glass mug with a handle, dark chocolate below an orange pumpkin layer, and a swirl of whipped cream with spice specks on top. Draw the glass as solid pale-blue edges and highlights around the drink, because see-through pixels don't work here.
  - **Files:** `assets/pasture_pantry/models/block/pumpkin_spice_hot_chocolate.json`, `assets/pasture_pantry/textures/block/pumpkin_spice_hot_chocolate.png`
  - **Size:** About 9 wide without the handle, and no taller than 12.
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
