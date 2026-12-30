# Art and sound queue

Opus adds, orders, and removes tasks. Astra works them top to bottom and changes only the checkbox and the Notes line.

| Mark | Meaning |
| --- | --- |
| `[ ]` | Ready to work on |
| `[!]` | Blocked; the question is in Notes |
| `[x]` | Finished by Astra, waiting for review |

Paths starting with `assets/` are inside `src/main/resources/`.

`ART` tasks are pictures and models, and `SND` tasks are sounds. To see and hear everything so far, run `make gallery`.

## To do

- [ ] **ART-027: Hearty effect icon**
  - **Make:** The heart is approved, so keep its shape, color, and highlight. Only the utensils need work, because you can't tell what they are: the spoon is a brown lump, and the fork has no visible prongs. Make the heart one or two pixels smaller if that gives them room. The *fork* sticks out at the top right in bright iron, with three separate prongs pointing up and out, and at least one transparent pixel between them. The *spoon* sticks out at the top left in light, warm wood, with a clear oval bowl about 4 pixels wide that is darker in the hollow middle. Their thin, straight handles come out at the bottom, opposite their heads. No steam.
  - **Files:** `assets/pasture_pantry/textures/mob_effect/hearty.png`
  - **Size:** 18×18, with a 1-pixel empty border.
  - **Reference:** `textures/mob_effect/health_boost.png`. Ours must look clearly different from it.
  - **Done when:** At its real size, anyone would say "a heart with a fork and a spoon". The heart is still the first thing you see.
  - **Notes:**

- [ ] **ART-052: Grilled Cheese**
  - **Make:** Keep the colors, the melted cheese, and the toasted bread, because they work. The two halves run together into one shape, so make them clearly two pieces. Each half is its own triangle with crust along its two short sides and melted cheese along the cut side. Lay one half flat in front, and lean the other against it from behind, turned so that its point faces a different way. Put a full dark outline around each half where they overlap, or a gap of at least one transparent pixel. The one short drip of cheese stays on the front half.
  - **Files:** `assets/pasture_pantry/textures/item/grilled_cheese.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/bread.png` for the bread colors.
  - **Done when:** You can count two triangles at inventory size, the melted cheese is still the first thing you see, and it can't be mistaken for vanilla's bread.
  - **Notes:**

- [ ] **ART-070: Hanging Hook, inventory picture**
  - **Make:** The hook from ART-054 as a sprite, because in the inventory the 3D model is seen from above and looks like a nail. Show it straight from the side: the small round plate at the top, two chain links, and the blunt S-shaped hook, which is the biggest part. Fill the height of the sprite.
  - **Files:** `assets/pasture_pantry/textures/item/hanging_hook.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/iron_chain.png` and `textures/item/lantern.png`, which vanilla draws for the same reason. Use the iron colors.
  - **Done when:** It is obviously a hook at inventory size, and can't be mistaken for vanilla's chain or fishing rod.
  - **Notes:**

- [x] **ART-036: Fried Egg**
  - **Make:** One sunny-side-up egg seen from above at a slight angle: a soft, uneven white with a thin, crisp golden-brown edge, and a round, bright yolk a little off center with one highlight. No plate or pan. It is also drawn lying flat in the skillet and on plates, so it should look right from straight above.
  - **Files:** `assets/pasture_pantry/textures/item/fried_egg.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/egg.png` for the outline weight.
  - **Done when:** It is obviously a fried egg at inventory size, and the white is still easy to see on the cream plate.
  - **Notes:** The white has a toasted outline for contrast on cream plates. The yolk is slightly off center.

- [x] **ART-044: Cheese Wheels**
  - **Make:** Two whole wheels of cheese, each as a sprite and as a 3D model for shelves and plates. The *fresh* wheel is soft and pale cream, with rounded edges and the faint weave of cheesecloth on its sides. The *aged* wheel is deep golden yellow with a darker, firm amber rind, sharper edges, and a few specks. Both are round-looking and low, like a cake. The sprites show the same wheels from the front and slightly above.
  - **Files:** `assets/pasture_pantry/textures/item/fresh_cheese_wheel.png`, `assets/pasture_pantry/textures/item/aged_cheese_wheel.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and about 6 tall, and has no more than about 15 cubes.
  - **Reference:** `textures/item/honeycomb.png` for warm yellows.
  - **Done when:** You can tell fresh from aged at a glance on a shelf across the room, and neither looks like a cake.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. Both wheels are 12 wide and 6 tall. The fresh wheel has inset shoulders and a woven side. Checked both colors on stacked shelves.

- [x] **ART-049: Harvest Pot Pie**
  - **Make:** The baked version of the Unbaked Pot Pie, as a sprite and as a 3D model for plates. A small, deep, round pie with a golden, crimped crust that is darkest at the edges. The lid has a leaf-shaped cut, and creamy filling with orange carrot and bits of potato bubbles up through it. There is no dish around it.
  - **Files:** `assets/pasture_pantry/textures/item/harvest_pot_pie.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 10, and has no more than about 15 cubes.
  - **Reference:** `textures/item/pumpkin_pie.png`. Ours must look clearly different from it.
  - **Done when:** It is clearly savory, and can't be mistaken for vanilla's pumpkin pie.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. The 13-cube pie has a crimped overhang and raised filling with carrot and potato. It sits at Y 0 and reaches Y 6.625.

- [x] **ART-051: Garden Pizza**
  - **Make:** The baked version of the Unbaked Pizza, as a sprite and as a 3D model for plates. A small, whole, rustic pizza with a puffy golden crust that has a few darker blisters, red tomato, melted cheese in uneven white and gold patches, and bits of golden garlic. The model is low and wide, with a raised crust.
  - **Files:** `assets/pasture_pantry/textures/item/garden_pizza.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 3, and has no more than about 15 cubes.
  - **Done when:** It is obviously a pizza at inventory size.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. The whole pizza is 12 wide and 2.375 tall. Raised crust, tomato and garlic bring the model to 15 cubes.

- [x] **ART-057: Whole carcasses**
  - **Make:** Three neat bundles: a cow, a pig, and a sheep, each rolled up in its own hide and tied with twine, like a parcel from a farm shop. There is **no head, face, legs, hooves, tail, or blood**. You can only tell the animal from the hide: brown and white patches for the cow, smooth pink for the pig, and thick curly cream wool for the sheep. Two rounds of twine squeeze each bundle slightly, and a loop of twine at the top goes over a hook. Each one is a sprite and a 3D model.
  - **Files:** `assets/pasture_pantry/textures/item/cow_carcass.png`, `assets/pasture_pantry/textures/item/pig_carcass.png`, `assets/pasture_pantry/textures/item/sheep_carcass.png`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each model hangs upright and is centered on X 8 and Z 8. The bundle is about 10 wide and exactly 8 deep (Z 4–12), from Y 1 to Y 12, with the loop up to Y 14. On a butcher's block it lies on its back, so the front (north) must look good from above. No more than about 12 cubes each.
  - **Reference:** The hides in `textures/entity/cow/cow_temperate.png`, `textures/entity/pig/pig_temperate.png`, and `textures/entity/sheep/sheep_wool.png`, for colors only.
  - **Done when:** A child could look at them and only see tidy parcels, and you can still tell the three apart across a room.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. Each parcel has 12 cubes, two recessed ties and a loop at Y 14. The 8-unit depth matches the butcher’s block renderer. Checked both orientations.

- [x] **ART-058: Sides of meat**
  - **Make:** The same three after the hide is off: a Side of Beef, a Side of Pork, and a Side of Lamb. Each is a clean, simple slab in a net of twine, as in an old butcher's window, with a smooth layer of cream fat along one side. *Beef* is the biggest, deep red with marbling. *Pork* is pale pink with the thickest fat. *Lamb* is the smallest and slimmest, rosy with a thin layer of fat. There are no bones sticking out and nothing wet or dripping. Each one is a sprite and a 3D model, with a loop of twine at the top.
  - **Files:** `assets/pasture_pantry/textures/item/side_of_beef.png`, `assets/pasture_pantry/textures/item/side_of_pork.png`, `assets/pasture_pantry/textures/item/side_of_lamb.png`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each hangs upright, is centered on X 8 and Z 8, is 8 to 10 wide and no more than 8 deep, from Y 1 to Y 12, with the loop up to Y 14. The front (north) must look good from above. No more than about 10 cubes each.
  - **Reference:** `textures/item/beef.png`, `textures/item/porkchop.png`, and `textures/item/mutton.png` for the colors of the meat.
  - **Done when:** They look like something from a good butcher's shop, match the bundles in ART-057 in size, and the three are easy to tell apart.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. The beef, pork and lamb are 10, 9 and 8 units wide. Each uses 10 cubes and spans Z 4–12 to sit flush on the block. Pork has the broadest fat cap.

- [x] **ART-066: Glazed Ham**
  - **Make:** A holiday ham, before and after baking. *Unbaked Glazed Ham*, a sprite: the Smoked Ham from ART-063, lying down, scored in a diamond pattern and brushed with honey, with raw red apple slices around it. It also lies flat inside the oven. *Glazed Ham*, a sprite and a 3D model for plates: one generous serving on its own, two thick rosy slices leaning on each other with a dark, sticky, diamond-patterned crust along the top edge, and golden baked apple slices next to them.
  - **Files:** `assets/pasture_pantry/textures/item/unbaked_glazed_ham.png`, `assets/pasture_pantry/textures/item/glazed_ham.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 8, and has no more than about 15 cubes.
  - **Reference:** `assets/pasture_pantry/models/block/sunday_roast.json` for the level of detail.
  - **Done when:** The shiny glaze is the first thing you see, and the serving looks festive.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. The unbaked ham has raw red apple wedges. The 12-cube serving has two slices tilted 22.5° with honey scoring and baked apples. Both slices rest on Y 0.

- [x] **ART-067: Bacon and Eggs**
  - **Make:** A farmhouse breakfast, as a sprite and as a 3D model for plates: a thick slice of toast with a fried egg on top, the yolk bright and slightly off center, and two crispy, wavy strips of bacon crossed next to it or over the edge. There is no plate in it, because it is placed on ours.
  - **Files:** `assets/pasture_pantry/textures/item/bacon_and_eggs.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 6, and has no more than about 15 cubes.
  - **Reference:** `assets/pasture_pantry/textures/item/fried_egg.png` for the egg, and the Crispy Bacon from ART-062.
  - **Done when:** You can pick out the egg, bacon, and toast at inventory size.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. The serving has 15 cubes, with a raised yolk and two strips crossed over the toast edge. Checked at plate and inventory scale.

- [x] **ART-068: Bone Broth**
  - **Make:** A warm, clear soup, as a sprite and as a 3D model for plates: our wooden bowl full of glossy, golden brown broth, with a few slices of orange carrot, bits of green, small round spots of shining fat, and one clean, pale bone leaning on the rim.
  - **Files:** `assets/pasture_pantry/textures/item/bone_broth.png`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 10, and has no more than about 15 cubes.
  - **Reference:** The wooden bowl from `assets/pasture_pantry/models/block/borscht.json`.
  - **Done when:** It is clearly a thin broth, not a stew, and can't be mistaken for vanilla's rabbit stew or mushroom stew.
  - **Notes:** The 3D models are accepted. Only the inventory pictures are waiting, because the gallery didn't show them. A mostly open broth surface carries small highlights, greens and two carrot coins. The bone leans at 45° over the wooden rim. The serving uses 13 cubes.

- [ ] **SND-001: Skillet and grill**
  - **Make:** Frying on iron over a campfire. The skillet is hot fat in a heavy pan. The grill is drier and more open, with drips hissing on the coals.
  - **Events:**
    - `skillet.sizzle`: a gentle, steady sizzle. It plays every 1.5 seconds while food fries, for up to 8 seconds at a time, so each one should be about 1.5 seconds long and fade in and out softly enough that several in a row sound like one long sizzle. Very quiet.
    - `skillet.spit`: the pan is asking for a flip: louder crackling and popping that is clearly different from the sizzle, even without looking. It plays twice a second until the player flips, so keep it under half a second.
    - `skillet.flip`: a spatula scrapes, then the food slaps back down with a short hiss.
    - `skillet.done`: a last soft hiss as the food comes off the heat.
    - `skillet.pour_oil`: a short glug of oil from a bottle into the pan.
    - `skillet.butter`: a pat of butter lands softly and starts to foam.
    - `grill.sizzle`: like the skillet's sizzle, with the same length and spacing, but drier and airier.
    - `grill.flare`: the grill is asking for a flip: fat drips and the flames flare up. The same length and spacing as `skillet.spit`.
    - `grill.flip`: tongs click, then the food lands on the bars with a hiss.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/skillet/` and `assets/pasture_pantry/sounds/grill/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/cooking.py`
  - **Reference:** `sounds/block/campfire/` and `sounds/random/fizz.ogg`.
  - **Done when:** With eyes closed, you can tell cooking from asking for a flip, and the skillet from the grill. Ten sizzles in a row have no obvious seams.
  - **Notes:**

- [ ] **SND-002: Stockpot**
  - **Make:** A heavy iron pot of soup.
  - **Events:**
    - `stockpot.add`: an ingredient plops into thick broth. No big splash.
    - `stockpot.simmer`: low, lazy bubbling. It plays every 3 seconds while cooking, so make it 2 to 3 seconds long with soft ends. Quiet.
    - `stockpot.boil`: the pot is asking for a stir: a fast, rolling boil with the lid-rattling energy of a pot about to boil over. It plays once a second until the player stirs, so keep it to about 1 second.
    - `stockpot.stir`: a wooden spoon goes once around the inside of the pot, knocking softly against the iron.
    - `stockpot.done`: one deep, content blub and a breath of steam. It says that dinner is ready.
    - `stockpot.serve`: a ladle fills a bowl. The same sound plays for bottles.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/stockpot/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/stockpot.py`
  - **Reference:** `sounds/liquid/` and `sounds/block/brewing_stand/`.
  - **Done when:** With eyes closed, a simmer and a hard boil can't be confused.
  - **Notes:**

- [ ] **SND-003: Brick oven**
  - **Make:** A small wood fire inside thick brick walls, so everything is a little muffled and echoes slightly.
  - **Events:**
    - `brick_oven.add_wood`: a split log knocks onto the others in the firebox.
    - `brick_oven.light`: a spark, then the wood catches with a soft whoomp.
    - `brick_oven.crackle`: a calm wood fire. It plays about every 1.25 seconds for as long as the oven is lit, which can be 6 minutes, so make at least five and keep them quiet and uneven.
    - `brick_oven.done`: the food has just turned golden, and the player has 6 seconds to take it out. Clear and friendly enough to notice from across a kitchen, such as a small, warm bell or a crust crackling. Not an alarm.
    - `brick_oven.go_out`: the last embers settle and sigh.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/brick_oven/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/brick_oven.py`
  - **Reference:** `sounds/block/campfire/`.
  - **Done when:** The fire can be left on for minutes without becoming annoying, and `brick_oven.done` still stands out over it.
  - **Notes:**

- [ ] **SND-004: Counter and knife**
  - **Make:** Preparing food on a stone counter.
  - **Events:**
    - `kitchen_counter.cut`: one confident chop through something crisp, ending in a knock on the board. Players chop two to four times in a row.
    - `kitchen_counter.knead`: one push into soft dough: a low, dull press with a little stretch and no squelch. Players knead four times in a row.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/kitchen_counter/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/kitchen_counter.py`
  - **Reference:** `sounds/block/pumpkin/` and `sounds/block/honeyblock/`.
  - **Done when:** Four chops in a row sound like someone cooking, not like one recording repeated.
  - **Notes:**

- [ ] **SND-005: Millstone, churn, and press**
  - **Make:** Simple wooden and stone machines worked by hand. Players hold the button, so each stroke plays up to five times a second and must blend into the next.
  - **Events:**
    - `millstone.turn`: a quarter turn: stone rolls on stone with grain crunching between. About 0.4 seconds.
    - `butter_churn.stroke`: one stroke of the plunger: a wooden knock and a thick slosh. About 0.3 seconds.
    - `cheese_press.turn`: one turn of a wooden screw: a short, dry creak that ends in a soft squeeze. About 0.4 seconds.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/millstone/`, `assets/pasture_pantry/sounds/butter_churn/`, and `assets/pasture_pantry/sounds/cheese_press/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/machines.py`
  - **Reference:** `sounds/block/grindstone/` and `sounds/block/barrel/`.
  - **Done when:** Playing one five times a second for ten seconds sounds like steady work, not like a machine gun.
  - **Notes:**

- [ ] **SND-006: Everyday kitchen sounds**
  - **Make:** The small sounds heard all the time, on plates, platters, counters, cookware, and shelves.
  - **Events:**
    - `kitchen.put`: something small is set down. It has to suit stoneware, wood, and iron, so keep it soft and neutral. Very short.
    - `kitchen.take`: the same thing is picked up again. Lighter and a little higher than `kitchen.put`.
    - `kitchen.perfect`: the reward for perfect timing, when food turns golden brown or the soup is stirred in time. A tiny, warm flourish, such as two or three wooden or bell-like notes going up, under 0.7 seconds. It often plays at the same moment as a flip or a stir, so leave room for those. It should feel lovely the hundredth time.
    - `crop.pick`: a ripe tomato is twisted off the vine: a small snap and a rustle of leaves.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/kitchen/` and `assets/pasture_pantry/sounds/crop/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/kitchen.py`
  - **Reference:** `sounds/entity/itemframe/` and `sounds/random/orb.ogg`.
  - **Done when:** Putting something down and picking it up are easy to tell apart, and `kitchen.perfect` can't be mistaken for vanilla's experience orbs.
  - **Notes:**

- [ ] **SND-007: Butchery**
  - **Make:** Quiet, careful work in a clean farmhouse larder: wood, iron, leather, and paper. **Nothing wet, squelching, or crunching, and no sounds from animals.**
  - **Events:**
    - `hanging_hook.hang`: a bundle is hung up: two or three chain links clink, and the hook takes the weight with a soft creak. Under 0.8 seconds.
    - `hanging_hook.skin`: one careful stroke of a knife through leather, like cutting heavy cloth or paper. It plays four times in a row. About 0.4 seconds.
    - `butchers_block.chop`: a heavy cleaver lands on a thick block of wood: a deep, satisfying thunk, lower and heavier than the kitchen knife. It plays two to five times in a row. About 0.4 seconds.
    - `drying_rack.done`: something has finished drying. The player may be busy nearby, so it should be noticeable but gentle: a dry rustle and a small wooden tap. Under 0.8 seconds.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/hanging_hook/`, `assets/pasture_pantry/sounds/butchers_block/`, and `assets/pasture_pantry/sounds/drying_rack/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/butchery.py`
  - **Reference:** `sounds/block/chain/`, `sounds/dig/`, and `sounds/item/armor/`.
  - **Done when:** Nothing about it is unpleasant, and the cleaver can't be confused with the kitchen knife.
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
- **ART-034: Wheat dough and pumpkin slice** `assets/pasture_pantry/textures/item/wheat_dough.png`, `assets/pasture_pantry/textures/item/pumpkin_slice.png`
- **ART-035: Skillet** `assets/pasture_pantry/models/block/skillet.json`, `assets/pasture_pantry/models/block/skillet_greased.json`, `assets/pasture_pantry/textures/block/skillet.png`
- **ART-037: Cooking Oil** `assets/pasture_pantry/textures/item/cooking_oil.png`
- **ART-038: Grill** `assets/pasture_pantry/models/block/grill.json`, `assets/pasture_pantry/textures/block/grill.png`
- **ART-039: Brick Oven** `assets/pasture_pantry/models/block/brick_oven.json`, `assets/pasture_pantry/models/block/brick_oven_wood1.json`, `assets/pasture_pantry/models/block/brick_oven_wood2.json`, `assets/pasture_pantry/models/block/brick_oven_wood3.json`, `assets/pasture_pantry/models/block/brick_oven_fire.json`, `assets/pasture_pantry/textures/block/brick_oven.png`
- **ART-040: Millstone** `assets/pasture_pantry/models/block/millstone.json`, `assets/pasture_pantry/models/block/millstone_full.json`, `assets/pasture_pantry/models/block/millstone_wheel.json`, `assets/pasture_pantry/textures/block/millstone.png`
- **ART-041: Butter Churn** `assets/pasture_pantry/models/block/butter_churn.json`, `assets/pasture_pantry/models/block/butter_churn_plunger.json`, `assets/pasture_pantry/textures/block/butter_churn.png`
- **ART-042: Cheese Press** `assets/pasture_pantry/models/block/cheese_press.json`, `assets/pasture_pantry/models/block/cheese_press_plate.json`, `assets/pasture_pantry/textures/block/cheese_press.png`
- **ART-043: Aging Shelf** `assets/pasture_pantry/models/block/aging_shelf.json`, `assets/pasture_pantry/textures/block/aging_shelf.png`
- **ART-044: Cheese Wheels, placed** `assets/pasture_pantry/models/block/fresh_cheese_wheel.json`, `assets/pasture_pantry/textures/block/fresh_cheese_wheel.png`, `assets/pasture_pantry/models/block/aged_cheese_wheel.json`, `assets/pasture_pantry/textures/block/aged_cheese_wheel.png`
- **ART-045: Dairy ingredients** `assets/pasture_pantry/textures/item/butter.png`, `assets/pasture_pantry/textures/item/cheese_curds.png`, `assets/pasture_pantry/textures/item/fresh_cheese.png`, `assets/pasture_pantry/textures/item/aged_cheese.png`
- **ART-046: Flour** `assets/pasture_pantry/textures/item/flour.png`
- **ART-047: Garden Skewer** `assets/pasture_pantry/textures/item/raw_garden_skewer.png`, `assets/pasture_pantry/textures/item/garden_skewer.png`
- **ART-048: Unbaked dishes** `assets/pasture_pantry/textures/item/unbaked_cobbler.png`, `assets/pasture_pantry/textures/item/unbaked_pot_pie.png`, `assets/pasture_pantry/textures/item/unbaked_pizza.png`, `assets/pasture_pantry/textures/item/uncooked_roast.png`
- **ART-049: Harvest Pot Pie, placed** `assets/pasture_pantry/models/block/harvest_pot_pie.json`, `assets/pasture_pantry/textures/block/harvest_pot_pie.png`
- **ART-050: Sunday Roast** `assets/pasture_pantry/textures/item/sunday_roast.png`, `assets/pasture_pantry/models/block/sunday_roast.json`, `assets/pasture_pantry/textures/block/sunday_roast.png`
- **ART-051: Garden Pizza, placed** `assets/pasture_pantry/models/block/garden_pizza.json`, `assets/pasture_pantry/textures/block/garden_pizza.png`
- **ART-053: Cleaver** `assets/pasture_pantry/textures/item/cleaver.png`
- **ART-054: Hanging Hook** `assets/pasture_pantry/models/block/hanging_hook.json`, `assets/pasture_pantry/textures/block/hanging_hook.png`
- **ART-055: Butcher's Block** `assets/pasture_pantry/models/block/butchers_block.json`, `assets/pasture_pantry/textures/block/butchers_block.png`
- **ART-056: Drying Rack** `assets/pasture_pantry/models/block/drying_rack.json`, `assets/pasture_pantry/textures/block/drying_rack.png`
- **ART-057: Whole carcasses, placed** `assets/pasture_pantry/models/block/cow_carcass.json`, `assets/pasture_pantry/textures/block/cow_carcass.png`, `assets/pasture_pantry/models/block/pig_carcass.json`, `assets/pasture_pantry/textures/block/pig_carcass.png`, `assets/pasture_pantry/models/block/sheep_carcass.json`, `assets/pasture_pantry/textures/block/sheep_carcass.png`
- **ART-058: Sides of meat, placed** `assets/pasture_pantry/models/block/side_of_beef.json`, `assets/pasture_pantry/textures/block/side_of_beef.png`, `assets/pasture_pantry/models/block/side_of_pork.json`, `assets/pasture_pantry/textures/block/side_of_pork.png`, `assets/pasture_pantry/models/block/side_of_lamb.json`, `assets/pasture_pantry/textures/block/side_of_lamb.png`
- **ART-059: Chicken and rabbit bundles** `assets/pasture_pantry/textures/item/chicken_carcass.png`, `assets/pasture_pantry/textures/item/rabbit_carcass.png`
- **ART-060: Hide, fat, and lard** `assets/pasture_pantry/textures/item/raw_hide.png`, `assets/pasture_pantry/textures/item/animal_fat.png`, `assets/pasture_pantry/textures/item/lard.png`
- **ART-061: Ribs** `assets/pasture_pantry/textures/item/raw_ribs.png`, `assets/pasture_pantry/textures/item/grilled_ribs.png`
- **ART-062: Bacon** `assets/pasture_pantry/textures/item/pork_belly.png`, `assets/pasture_pantry/textures/item/bacon.png`, `assets/pasture_pantry/textures/item/crispy_bacon.png`
- **ART-063: Ham** `assets/pasture_pantry/textures/item/raw_ham.png`, `assets/pasture_pantry/textures/item/smoked_ham.png`, `assets/pasture_pantry/textures/item/ham_slice.png`
- **ART-064: Sausages** `assets/pasture_pantry/textures/item/raw_sausage.png`, `assets/pasture_pantry/textures/item/sausage.png`, `assets/pasture_pantry/textures/item/smoked_sausage.png`
- **ART-065: Jerky** `assets/pasture_pantry/textures/item/jerky.png`
- **ART-066: Glazed Ham, placed** `assets/pasture_pantry/models/block/glazed_ham.json`, `assets/pasture_pantry/textures/block/glazed_ham.png`
- **ART-067: Bacon and Eggs, placed** `assets/pasture_pantry/models/block/bacon_and_eggs.json`, `assets/pasture_pantry/textures/block/bacon_and_eggs.png`
- **ART-068: Bone Broth, placed** `assets/pasture_pantry/models/block/bone_broth.json`, `assets/pasture_pantry/textures/block/bone_broth.png`
- **ART-069: Sausage Hash** `assets/pasture_pantry/textures/item/sausage_hash.png`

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

For a sound:

```markdown
- [ ] **SND-000: Name**
  - **Make:** The place, the materials, and the feeling that all of these sounds share.
  - **Events:**
    - `group.name`: When it plays, how often, how long it should be, and what it sounds like.
  - **Files:** Where the recordings go.
  - **Source:** `art/sounds/<group>.py`
  - **Reference:** The closest vanilla sounds, inside `art/reference/assets/minecraft/`.
  - **Done when:** Something that can be checked by listening or measuring.
  - **Notes:**
```
