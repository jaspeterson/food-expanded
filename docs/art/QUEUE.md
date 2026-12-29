# Art queue

Opus adds, orders, and removes tasks. Astra works them top to bottom and changes only the checkbox and the Notes line.

| Mark | Meaning |
| --- | --- |
| `[ ]` | Ready to work on |
| `[!]` | Blocked; the question is in Notes |
| `[x]` | Finished by Astra, waiting for Opus to review |

Paths starting with `assets/` are inside `src/main/resources/`.

## To do

- [ ] **ART-001: Mod icon**
  - **Make:** The icon shown for the mod in mod lists. A wooden bowl of hearty stew with a few visible vegetable chunks, on a transparent background.
  - **Files:** `assets/food_expanded/icon.png`
  - **Size:** Draw at 32×32, then export at 128×128 with nearest-neighbor scaling.
  - **Done when:** The PNG is exactly 128×128, every drawn pixel is a clean 4×4 block, and the bowl is still readable at 32×32.
  - **Notes:**

### First ten dishes

These are flat inventory sprites. The code already points to these paths, so each one shows up in game as soon as its PNG exists.

For every task in this set:

- **Reference** files are in `art/reference/assets/farmersdelight/textures/item/`. Match their bowl or container shape, outline, and shading.
- **Done when** the PNG is exactly 16×16 with a transparent background, the food is recognizable at normal inventory size, and it can't be mistaken for the reference items or the other dishes here.

- [ ] **ART-002: Reef Paella**
  - **Make:** A wooden bowl of golden-yellow rice topped with a piece of orange-and-white tropical fish, small green sea pickle pieces, and red tomato bits. The rice should be the main color.
  - **Files:** `assets/food_expanded/textures/item/reef_paella.png`
  - **Size:** 16×16
  - **Reference:** `mushroom_rice.png` and `fried_rice.png`
  - **Notes:**

- [ ] **ART-003: Rabbit Ragù**
  - **Make:** A wooden bowl of pale yellow noodles under a dark red-brown meat sauce, with a few chunks of rabbit and brown mushroom on top. It must look different from Farmer's Delight's Pasta with Meatballs: a chunky, spread-out sauce and no round meatballs.
  - **Files:** `assets/food_expanded/textures/item/rabbit_ragu.png`
  - **Size:** 16×16
  - **Reference:** `pasta_with_meatballs.png` and `pasta_with_mutton_chop.png`
  - **Notes:**

- [ ] **ART-004: Crimson Curry**
  - **Make:** A wooden bowl split between white rice on one side and deep crimson curry on the other, with chicken pieces in the sauce and one or two bright orange crimson fungus specks. It should look hot and a little Nether-like.
  - **Files:** `assets/food_expanded/textures/item/crimson_curry.png`
  - **Size:** 16×16
  - **Reference:** `mushroom_rice.png` and `squid_ink_pasta.png`
  - **Notes:**

- [ ] **ART-005: Bamboo Pork Stir-Fry**
  - **Make:** A wooden bowl piled with glossy browned pork strips, pale yellow-green bamboo shoot slices, orange carrot strips, and a few dark green kelp shreds. Keep the pieces separate and chunky, with no broth.
  - **Files:** `assets/food_expanded/textures/item/bamboo_pork_stir_fry.png`
  - **Size:** 16×16
  - **Reference:** `vegetable_noodles.png` and `ratatouille.png`
  - **Notes:**

- [ ] **ART-006: Borscht**
  - **Make:** A wooden bowl of vivid magenta-red beet soup with a small white dollop in the middle and a few potato and cabbage bits. It must be easy to tell from vanilla Beetroot Soup: the white dollop and the chunks do that.
  - **Files:** `assets/food_expanded/textures/item/borscht.png`
  - **Size:** 16×16
  - **Reference:** `beef_stew.png` and `vegetable_soup.png`
  - **Notes:**

- [ ] **ART-007: Cactus Beef Wrap**
  - **Make:** A flatbread wrap held diagonally, open at the top, showing brown beef, bright green cactus strips, and red tomato. No bowl.
  - **Files:** `assets/food_expanded/textures/item/cactus_beef_wrap.png`
  - **Size:** 16×16
  - **Reference:** `mutton_wrap.png`
  - **Notes:**

- [ ] **ART-008: Potato Pancakes**
  - **Make:** A small stack of two or three golden-brown fried potato pancakes with crisp, uneven darker edges and small pale onion flecks. No bowl or plate. It should look savory, not like a cookie.
  - **Files:** `assets/food_expanded/textures/item/potato_pancakes.png`
  - **Size:** 16×16
  - **Reference:** `dumplings.png` and `sweet_berry_cookie.png`
  - **Notes:**

- [ ] **ART-009: Apple Berry Cobbler**
  - **Make:** A wooden bowl of baked fruit with a lumpy golden biscuit crust on top. Red berry filling and pale apple pieces show through gaps in the crust, with a small honey highlight.
  - **Files:** `assets/food_expanded/textures/item/apple_berry_cobbler.png`
  - **Size:** 16×16
  - **Reference:** `glow_berry_custard.png` and `fruit_salad.png`
  - **Notes:**

- [ ] **ART-010: Chorus Sorbet**
  - **Make:** A wooden bowl with two rounded scoops of pale lavender-purple sorbet, with darker purple chorus fruit specks and icy near-white highlights.
  - **Files:** `assets/food_expanded/textures/item/chorus_sorbet.png`
  - **Size:** 16×16
  - **Reference:** `glow_berry_custard.png` and `fruit_salad.png`
  - **Notes:**

- [ ] **ART-011: Pumpkin Spice Hot Chocolate**
  - **Make:** A drink in the same glass container shape as Farmer's Delight's drinks: rich chocolate brown with a clear orange pumpkin tint, a cream-colored whipped top, and a few orange-brown spice specks. It must be clearly more orange than Hot Cocoa, and must read as hot chocolate, not coffee.
  - **Files:** `assets/food_expanded/textures/item/pumpkin_spice_hot_chocolate.png`
  - **Size:** 16×16
  - **Reference:** `hot_cocoa.png` and `apple_cider.png`
  - **Notes:**

## Accepted

Opus moves tasks here, one line each, after checking them in the mod.

_None yet._

## Task template

```markdown
- [ ] **ART-000: Name**
  - **Make:** What it is, what it should look like, and what it sits next to in game.
  - **Files:** Every exported file, with its exact path.
  - **Source:** `art/blockbench/<name>.bbmodel`, for 3D models only.
  - **Size:** Texture size, and model bounds for 3D models.
  - **Reference:** The closest existing Farmer's Delight asset in `art/reference/`.
  - **Done when:** Something that can be checked by looking at the files.
  - **Notes:**
```
