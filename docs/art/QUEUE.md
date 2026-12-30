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

- [x] **ART-034: Wheat dough and pumpkin slice**
  - **Make:** Two changes. The raw pasta from this task is approved, so leave it alone.
    - *Wheat dough:* keep the shape and the fold, but change the color to a clean off-white to pale butter yellow. The gray-brown shading and outline make it look muddy now. Use `#fff8e0` and `#fbeec2` for most of it, `#ecd796` for the shadows and the fold, and a warm tan such as `#b8924a` for the outline.
    - *Pumpkin slice:* start over, because it reads as an orange segment or a croissant. Show what only a pumpkin has: a tall wedge cut from top to bottom, standing upright and turned slightly, with a short, crooked green-brown stem still attached at the top. The outside edge is deep orange rind with two or three darker vertical ribs, so the outline is bumpy. The cut face is paler yellow-orange, with a hollow in the middle that holds stringy darker orange pulp and three or four large cream seeds.
  - **Files:** `assets/pasture_pantry/textures/item/wheat_dough.png`, `assets/pasture_pantry/textures/item/pumpkin_slice.png`
  - **Size:** 16×16
  - **Reference:** `textures/block/pumpkin_side.png` for the ribs and rind colors.
  - **Done when:** The pumpkin slice is recognizable at inventory size without its name, from its stem, ribs, and seeds. The dough looks fresh and buttery next to `raw_pasta.png`, and still can't be mistaken for a snowball.
  - **Notes:** Kept the dough silhouette and fold. The new upright wedge has a hooked stem, ribbed rind and three seeds. Raw pasta is unchanged.

- [x] **ART-027: Hearty effect icon**
  - **Make:** Start over without the bowl. It hid the point of the heart, so the heart looked like a giant bean. Draw one whole heart, as symmetrical as vanilla's health hearts: two clear round lobes, a deep notch between them, and a sharp point at the bottom. It fills most of the icon and is warm red with a highlight at the top left. To show that it comes from a good meal, cross a small wooden spoon and an iron fork behind it, with the ends sticking out at all four corners. No steam.
  - **Files:** `assets/pasture_pantry/textures/mob_effect/hearty.png`
  - **Size:** 18×18, with a 1-pixel empty border.
  - **Reference:** `textures/mob_effect/health_boost.png`. Ours must look clearly different from it.
  - **Done when:** At actual size, the first thing you see is a heart.
  - **Notes:** The full red heart sits over crossed utensils with a clear point and one transparent pixel around the icon.

- [x] **ART-035: Skillet**
  - **Make:** A heavy cast-iron frying pan that sits on top of a campfire, next to the stockpot (`models/block/stockpot.json`), and looks like part of the same set. The pan is wide, low, and dark, with its corners cut or stepped so that it reads as round. The rim is a little lighter where it has worn. One straight handle sticks out from the middle of the north side: a short iron neck, then a warm wooden grip with an iron cap or hanging hole at the end. The inside is slightly smoother and darker than the outside. There are two versions of the same model. `skillet` is dry. `skillet_greased` adds a thin, shiny film of golden oil over the floor, with two or three small highlights and an uneven edge so that some iron shows around it. The game draws the food, so don't include any.
  - **Files:** `assets/pasture_pantry/models/block/skillet.json`, `assets/pasture_pantry/models/block/skillet_greased.json`, `assets/pasture_pantry/textures/block/skillet.png`
  - **Source:** `art/blockbench/skillet.bbmodel`
  - **Size:** 32×32 texture, shared by both models. The pan fits in X 1–15, Y 0–3, Z 1–15, and the handle reaches north to about Z -5, between Y 1 and Y 3. The top of the inside floor must be at exactly Y 1, and the floor must be at least 10×10 units, because the food is placed there. The oil lies no higher than Y 1.1.
  - **Reference:** `textures/block/cauldron_side.png` for the iron. Use the iron and tool wood colors from the style guide.
  - **Done when:** It reads as a frying pan from above and from the side, it is easy to tell greased from dry while standing in front of it, and it matches the stockpot.
  - **Notes:** Both pans have a 10×10 clear floor at Y 1. The oil group adds only the film at Y 1.0625. The greased JSON includes the pan.

- [x] **ART-036: Fried Egg**
  - **Make:** One sunny-side-up egg seen from above at a slight angle: a soft, uneven white with a thin, crisp golden-brown edge, and a round, bright yolk a little off center with one highlight. No plate or pan. It is also drawn lying flat in the skillet and on plates, so it should look right from straight above.
  - **Files:** `assets/pasture_pantry/textures/item/fried_egg.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/egg.png` for the outline weight.
  - **Done when:** It is obviously a fried egg at inventory size, and the white is still easy to see on the cream plate.
  - **Notes:** The white has a toasted outline for contrast on cream plates. The yolk is slightly off center.

- [x] **ART-037: Cooking Oil**
  - **Make:** A glass bottle of clear, golden sunflower oil with a cork. It must not look like vanilla's honey bottle or a potion: make it taller and slimmer, with a long neck, filled almost to the top with bright yellow oil that is lighter than honey. Put a small cream paper label on the front with a simple yellow sunflower on it.
  - **Files:** `assets/pasture_pantry/textures/item/cooking_oil.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/honey_bottle.png` and `textures/item/potion.png`. Ours must look clearly different from both.
  - **Done when:** Next to those two at inventory size, you can tell which one is cooking oil without reading its name.
  - **Notes:** The narrow corked bottle has a long neck and a cream sunflower label. Checked beside vanilla honey and potion sprites.

- [x] **ART-038: Grill**
  - **Make:** A cast-iron grate that sits on top of a campfire. It is a square iron frame with a small foot under each corner and five thick bars running north to south, with open gaps between them so the fire shows through. The bars are worn lighter along the top. A short wooden handle sticks out of the middle of the north side, and matches the skillet from ART-035. The game draws the food, so don't include any.
  - **Files:** `assets/pasture_pantry/models/block/grill.json`, `assets/pasture_pantry/textures/block/grill.png`
  - **Source:** `art/blockbench/grill.bbmodel`
  - **Size:** 32×32 texture. The frame fills X 0–16 and Z 0–16, from Y 0 to Y 2, and the handle reaches north to about Z -4. The tops of the bars must be at exactly Y 2, because food is placed there.
  - **Reference:** `textures/block/cauldron_side.png` for the iron.
  - **Done when:** You can see through the gaps, and it looks like part of the same set as the skillet and stockpot.
  - **Notes:** Five open bars finish at Y 2. The north grip uses the skillet’s oak, rivet and cap.

- [x] **ART-039: Brick Oven**
  - **Make:** A small, homely wood-fired oven that fills one block. The front (north) has two openings, one above the other. The lower one is the firebox, where the wood goes. The upper one is wider and has a gently arched top, with a flat, pale stone shelf inside where food bakes. The walls are warm, slightly uneven bricks with rounded corners, a thin stone lintel over each opening, and soot above the lower one. A stubby chimney rises a little from the back of the top. Then make five parts that are drawn on top of the oven, each as its own model in the same position: `brick_oven_wood1`, `brick_oven_wood2`, and `brick_oven_wood3` show one, two, and three split logs lying in the firebox with their cut ends facing north; `brick_oven_fire` shows glowing embers and flames among the logs. The game draws the food, so don't include any.
  - **Files:** `assets/pasture_pantry/models/block/brick_oven.json`, `assets/pasture_pantry/models/block/brick_oven_wood1.json`, `assets/pasture_pantry/models/block/brick_oven_wood2.json`, `assets/pasture_pantry/models/block/brick_oven_wood3.json`, `assets/pasture_pantry/models/block/brick_oven_fire.json`, `assets/pasture_pantry/textures/block/brick_oven.png`
  - **Source:** `art/blockbench/brick_oven.bbmodel`, with one group for each part
  - **Size:** 64×64 texture, shared by all five models. The oven fills X 0–16, Y 0–16, Z 0–16. The firebox is about X 2–14, Y 1–5. The top of the shelf must be at exactly Y 6, and the upper opening must be clear from X 2 to X 14, from Y 6 to at least Y 12, and from Z 0 to Z 13. The parts stay inside the firebox.
  - **Reference:** `textures/block/bricks.png` for the brick size. For the flames in `brick_oven_fire`, use vanilla's animated `minecraft:block/campfire_fire` texture directly. This is the one exception to the namespace rule.
  - **Done when:** It clearly reads as an oven from the front, the logs can be counted, a lit oven is obvious from ten blocks away, and nothing flickers where the parts overlap.
  - **Notes:** The baking surface is at Y 6 with 12×6×13 clear above it. Use one wood group at a time and overlay fire when lit. The source links to the unpacked vanilla campfire animation.

- [x] **ART-040: Millstone**
  - **Make:** A small stone grain mill. `millstone` is the round-looking stone base: a wide basin with a raised rim, and a little lip at the middle of the north side where flour would be scooped out. `millstone_full` is the same base with soft white powder filling the channel between the rim and the wheel. `millstone_wheel` is only the part that turns: a thick, round-looking runner stone with worn grooves on its sides, a shallow dip in the middle of the top, and an upright wooden peg near its edge as a handle. The game turns the wheel and draws the grain on top of it.
  - **Files:** `assets/pasture_pantry/models/block/millstone.json`, `assets/pasture_pantry/models/block/millstone_full.json`, `assets/pasture_pantry/models/block/millstone_wheel.json`, `assets/pasture_pantry/textures/block/millstone.png`
  - **Source:** `art/blockbench/millstone.bbmodel`, with one group for each part
  - **Size:** 64×64 texture, shared by all three models. The base fits in X 0–16, Z 0–16, Y 0–7. The wheel is centered on X 8 and Z 8 so that it turns in place, is about 10 wide, and its top is at exactly Y 12. The peg reaches about Y 16.
  - **Reference:** `textures/block/smooth_stone.png` and `textures/block/grindstone_side.png` for the stone. Use the tool wood colors for the peg.
  - **Done when:** The base and wheel look right together at every angle of the wheel, and you can tell from standing height whether there is flour in it.
  - **Notes:** Use the wheel with either base, rotating around X/Z 8. The channel stays clear through a full turn and the flour reaches Y 6.4375.

- [x] **ART-041: Butter Churn**
  - **Make:** A tall, narrow wooden churn, as in an old dairy. `butter_churn` is the barrel: light staves held by two iron bands, slightly wider at the bottom, with a wooden lid that has a round hole in the middle. `butter_churn_plunger` is only the part that moves: a long, straight pole with a short crossbar at the top for a handle. The game moves it down 5 units and up again.
  - **Files:** `assets/pasture_pantry/models/block/butter_churn.json`, `assets/pasture_pantry/models/block/butter_churn_plunger.json`, `assets/pasture_pantry/textures/block/butter_churn.png`
  - **Source:** `art/blockbench/butter_churn.bbmodel`, with one group for each part
  - **Size:** 32×32 texture, shared by both models. The barrel fits in X 3–13, Z 3–13, Y 0–14. The pole is centered on X 8 and Z 8, starts at about Y 8, and its handle is at about Y 21.
  - **Reference:** `textures/block/barrel_side.png`. Ours is paler and cleaner. Use the tool wood and iron colors for the handle and bands.
  - **Done when:** It can't be mistaken for a vanilla barrel, and the pole looks right both at rest and 5 units lower.
  - **Notes:** The centered dasher runs through the lid. At the bottom of the 5-unit stroke the crossbar clears the lid by 1.5 units.

- [x] **ART-042: Cheese Press**
  - **Make:** A sturdy wooden table-top press. `cheese_press` is the frame: a thick board with a shallow round groove for catching whey, an upright post on the east and west sides, and a heavy beam across the top. `cheese_press_plate` is only the part that moves: a round-looking wooden plate, an iron screw going up from it through the beam, and a wooden bar across the top of the screw for turning it. The game lowers it by up to 4 units and draws the cheese on the board.
  - **Files:** `assets/pasture_pantry/models/block/cheese_press.json`, `assets/pasture_pantry/models/block/cheese_press_plate.json`, `assets/pasture_pantry/textures/block/cheese_press.png`
  - **Source:** `art/blockbench/cheese_press.bbmodel`, with one group for each part
  - **Size:** 32×32 texture, shared by both models. The frame fits in X 1–15, Z 1–15, Y 0–15. The top of the board must be at exactly Y 3. The plate is centered on X 8 and Z 8, about 8 wide, with its underside at Y 9.
  - **Reference:** `textures/block/stripped_oak_log.png` for the wood grain. Use the tool wood and iron colors.
  - **Done when:** You can tell what it does by looking at it, and the plate doesn't cut into the frame when it is 4 units lower.
  - **Notes:** The board top is at Y 3. The platen moves from Y 9 to Y 5 with 0.375 units of clearance from each post.

- [x] **ART-043: Aging Shelf**
  - **Make:** An open wooden rack for cheese. A floor of three or four pale planks with thin gaps between them rests on a frame, with a square post at each corner that reaches the top of the block. Racks are stacked on top of each other to make a taller one, so the posts must line up. The wood is dry and rustic. The game draws the cheese.
  - **Files:** `assets/pasture_pantry/models/block/aging_shelf.json`, `assets/pasture_pantry/textures/block/aging_shelf.png`
  - **Source:** `art/blockbench/aging_shelf.bbmodel`
  - **Size:** 32×32 texture. It fills X 0–16, Y 0–16, Z 0–16. The top of the planks must be at exactly Y 2, and the posts are 2×2.
  - **Reference:** `textures/block/spruce_planks.png`.
  - **Done when:** Three stacked on top of each other look like one tall rack.
  - **Notes:** Four slats end at Y 2. Checked all four 2×2 corner posts across three stacked racks.

- [x] **ART-044: Cheese Wheels**
  - **Make:** Two whole wheels of cheese, each as a sprite and as a 3D model for shelves and plates. The *fresh* wheel is soft and pale cream, with rounded edges and the faint weave of cheesecloth on its sides. The *aged* wheel is deep golden yellow with a darker, firm amber rind, sharper edges, and a few specks. Both are round-looking and low, like a cake. The sprites show the same wheels from the front and slightly above.
  - **Files:** `assets/pasture_pantry/textures/item/fresh_cheese_wheel.png`, `assets/pasture_pantry/models/block/fresh_cheese_wheel.json`, `assets/pasture_pantry/textures/block/fresh_cheese_wheel.png`, `assets/pasture_pantry/textures/item/aged_cheese_wheel.png`, `assets/pasture_pantry/models/block/aged_cheese_wheel.json`, `assets/pasture_pantry/textures/block/aged_cheese_wheel.png`
  - **Source:** `art/blockbench/fresh_cheese_wheel.bbmodel`, `art/blockbench/aged_cheese_wheel.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and about 6 tall, and has no more than about 15 cubes.
  - **Reference:** `textures/item/honeycomb.png` for warm yellows.
  - **Done when:** You can tell fresh from aged at a glance on a shelf across the room, and neither looks like a cake.
  - **Notes:** Both wheels are 12 wide and 6 tall. The fresh wheel has inset shoulders and a woven side. Checked both colors on stacked shelves.

- [x] **ART-045: Dairy ingredients**
  - **Make:** Four sprites. *Butter:* a pale yellow stick at an angle, with one pat sliced off the end. *Cheese curds:* a small pile of five or six uneven, off-white lumps with a slight shine. *Fresh cheese:* a soft, creamy white wedge with a smooth cut face and no holes. *Aged cheese:* a golden wedge with an amber rind on its outside edge and two or three small holes.
  - **Files:** `assets/pasture_pantry/textures/item/butter.png`, `assets/pasture_pantry/textures/item/cheese_curds.png`, `assets/pasture_pantry/textures/item/fresh_cheese.png`, `assets/pasture_pantry/textures/item/aged_cheese.png`
  - **Size:** 16×16
  - **Done when:** All four can be told apart from each other, and the curds don't look like popcorn or snowballs. The two wedges match the wheels from ART-044.
  - **Notes:** The two wedges use the wheel palettes. The aged cut face has holes and an amber edge. Butter includes a separate pat.

- [x] **ART-046: Flour**
  - **Make:** A small, open cloth sack of flour, tied loosely, with soft white flour heaped above the opening and a light dusting on the front. The cloth is warm tan.
  - **Files:** `assets/pasture_pantry/textures/item/flour.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/sugar.png` and `textures/item/bone_meal.png`. Ours must look clearly different from both.
  - **Done when:** It can't be mistaken for sugar, bone meal, or a snowball.
  - **Notes:** The tan sack has a loose tie, a heap of flour at the opening and a dusting down the front.

- [x] **ART-047: Garden Skewer**
  - **Make:** Two sprites of the same skewer, running from bottom left to top right like vanilla's stick: cubes of meat between slices of onion and small whole tomatoes, with the wooden stick showing at both ends. The *raw* one has pink meat, white onion, and bright red tomatoes. The *cooked* one has browned meat with dark grill marks, onion with golden edges, and blistered, darker tomatoes. Both have the same outline.
  - **Files:** `assets/pasture_pantry/textures/item/raw_garden_skewer.png`, `assets/pasture_pantry/textures/item/garden_skewer.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/beef.png` and `textures/item/cooked_beef.png` for the change from raw to cooked.
  - **Done when:** You can count the pieces at inventory size, and raw and cooked are easy to tell apart.
  - **Notes:** Both versions have the same silhouette, with two pieces each of meat, onion and tomato. Grill marks and golden onion edges distinguish the cooked sprite.

- [x] **ART-048: Unbaked dishes**
  - **Make:** Four sprites of food that is about to go into the oven. They also lie flat inside it, so they should look right from straight above. Dough is pale cream, the same as in ART-034, with nothing browned yet. *Unbaked Cobbler:* the wooden bowl from the Apple Berry Cobbler, with bright raw berries and apple pieces under three blobs of pale dough. *Unbaked Pot Pie:* a small round pie with a pale, crimped crust and a leaf-shaped cut in the lid. *Unbaked Pizza:* a round of pale dough with red tomato, white cheese pieces, and bits of garlic. *Uncooked Roast:* a wooden bowl with a pink cut of mutton in the middle, and raw potato, carrot, and onion around it.
  - **Files:** `assets/pasture_pantry/textures/item/unbaked_cobbler.png`, `assets/pasture_pantry/textures/item/unbaked_pot_pie.png`, `assets/pasture_pantry/textures/item/unbaked_pizza.png`, `assets/pasture_pantry/textures/item/uncooked_roast.png`
  - **Size:** 16×16
  - **Reference:** `assets/pasture_pantry/textures/item/apple_berry_cobbler.png` for the bowl. Draw the baked versions in ART-049, ART-050, and ART-051 to match.
  - **Done when:** Each one obviously turns into its baked version, and none looks finished.
  - **Notes:** Used the cobbler bowl colors and pale dough palette. The pie vent, pizza toppings and mutton silhouette carry through to the cooked versions.

- [x] **ART-049: Harvest Pot Pie**
  - **Make:** The baked version of the Unbaked Pot Pie, as a sprite and as a 3D model for plates. A small, deep, round pie with a golden, crimped crust that is darkest at the edges. The lid has a leaf-shaped cut, and creamy filling with orange carrot and bits of potato bubbles up through it. There is no dish around it.
  - **Files:** `assets/pasture_pantry/textures/item/harvest_pot_pie.png`, `assets/pasture_pantry/models/block/harvest_pot_pie.json`, `assets/pasture_pantry/textures/block/harvest_pot_pie.png`
  - **Source:** `art/blockbench/harvest_pot_pie.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 10, and has no more than about 15 cubes.
  - **Reference:** `textures/item/pumpkin_pie.png`. Ours must look clearly different from it.
  - **Done when:** It is clearly savory, and can't be mistaken for vanilla's pumpkin pie.
  - **Notes:** The 13-cube pie has a crimped overhang and raised filling with carrot and potato. It sits at Y 0 and reaches Y 6.625.

- [x] **ART-050: Sunday Roast**
  - **Make:** The cooked version of the Uncooked Roast, as a sprite and as a 3D model for plates. A wooden bowl with a glossy, deep brown roast of mutton in the middle. One end is sliced to show a slightly pink inside. Golden potatoes, carrots, and onion are piled around it with a little gravy.
  - **Files:** `assets/pasture_pantry/textures/item/sunday_roast.png`, `assets/pasture_pantry/models/block/sunday_roast.json`, `assets/pasture_pantry/textures/block/sunday_roast.png`
  - **Source:** `art/blockbench/sunday_roast.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 10, and has no more than about 15 cubes.
  - **Reference:** The wooden bowl from `assets/pasture_pantry/models/block/borscht.json`.
  - **Done when:** The meat is the first thing you see, and the sliced end shows even at inventory size.
  - **Notes:** The 15-cube roast follows the borscht bowl profile. The sliced face points north, with vegetables framing it and the glaze visible from above.

- [x] **ART-051: Garden Pizza**
  - **Make:** The baked version of the Unbaked Pizza, as a sprite and as a 3D model for plates. A small, whole, rustic pizza with a puffy golden crust that has a few darker blisters, red tomato, melted cheese in uneven white and gold patches, and bits of golden garlic. The model is low and wide, with a raised crust.
  - **Files:** `assets/pasture_pantry/textures/item/garden_pizza.png`, `assets/pasture_pantry/models/block/garden_pizza.json`, `assets/pasture_pantry/textures/block/garden_pizza.png`
  - **Source:** `art/blockbench/garden_pizza.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 3, and has no more than about 15 cubes.
  - **Done when:** It is obviously a pizza at inventory size.
  - **Notes:** The whole pizza is 12 wide and 2.375 tall. Raised crust, tomato and garlic bring the model to 15 cubes.

- [x] **ART-052: Grilled Cheese**
  - **Make:** A sandwich cut corner to corner, with its two halves stacked slightly apart. The bread is toasted golden with darker marks from the pan, and bright yellow cheese melts out of the cut side with one short drip.
  - **Files:** `assets/pasture_pantry/textures/item/grilled_cheese.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/bread.png` for the bread colors.
  - **Done when:** The melted cheese is the first thing you see, and it can't be mistaken for vanilla's bread.
  - **Notes:** Two offset toast triangles have pan marks and bright melted cheese, with a short drip from the upper half.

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

- [ ] **ART-053: Cleaver**
  - **Make:** A butcher's cleaver, held diagonally with the handle at the bottom left, like vanilla's tools. The blade is a wide, heavy rectangle of dark iron with a bright cutting edge and a small hanging hole in the far top corner. The handle is short warm wood with two rivets, matching the kitchen knife.
  - **Files:** `assets/pasture_pantry/textures/item/cleaver.png`
  - **Size:** 16×16
  - **Reference:** `assets/pasture_pantry/textures/item/kitchen_knife.png` for the materials. Use the tool wood and iron colors.
  - **Done when:** It can't be mistaken for the kitchen knife or for vanilla's iron axe.
  - **Notes:**

- [ ] **ART-054: Hanging Hook**
  - **Make:** An iron hook that hangs from a ceiling: a small round plate against the ceiling, two or three chain links, and a sturdy, blunt S-shaped hook. It should look like something for hanging pots or hams in a farmhouse, not like a weapon. The game hangs a bundle from it.
  - **Files:** `assets/pasture_pantry/models/block/hanging_hook.json`, `assets/pasture_pantry/textures/block/hanging_hook.png`
  - **Source:** `art/blockbench/hanging_hook.bbmodel`
  - **Size:** 16×16 texture. The plate touches Y 16. The hook is centered on X 8 and Z 8, its lowest point is at about Y 11, and all of it fits in X 5–11, Z 5–11.
  - **Reference:** `textures/block/iron_chain.png`. Use the iron colors.
  - **Done when:** It reads as a hook from the front and from the side, and has no sharp point.
  - **Notes:**

- [ ] **ART-055: Butcher's Block**
  - **Make:** A thick block of pale end-grain wood, like a chessboard of small squares, on four short, sturdy, darker legs. The top is worn slightly lighter in the middle, with a few shallow cut marks. A narrow iron band runs around it. It is clean, with no stains. The game draws the food on top.
  - **Files:** `assets/pasture_pantry/models/block/butchers_block.json`, `assets/pasture_pantry/textures/block/butchers_block.png`
  - **Source:** `art/blockbench/butchers_block.bbmodel`
  - **Size:** 32×32 texture. It fills X 0–16, Z 0–16, Y 0–16, and the top must be flat at exactly Y 16.
  - **Reference:** `textures/block/stripped_oak_log_top.png` for end grain. Use the tool wood and iron colors.
  - **Done when:** Next to a kitchen counter, you can tell at a glance which is which. The top doesn't look like a crafting table.
  - **Notes:**

- [ ] **ART-056: Drying Rack**
  - **Make:** An open wooden frame for hanging food: four thin corner posts joined at the top, and two poles running from left to right that food hangs from, with a little twine wrapped around their ends. You can see through all four sides, and smoke rises through it. Racks are stacked over a campfire, so the posts must line up.
  - **Files:** `assets/pasture_pantry/models/block/drying_rack.json`, `assets/pasture_pantry/textures/block/drying_rack.png`
  - **Source:** `art/blockbench/drying_rack.bbmodel`
  - **Size:** 32×32 texture. The posts are 2×2 and reach from Y 0 to Y 16 in the four corners. The poles run along X at Z 4.8 and Z 11.2, are 1 thick, and have their undersides at Y 13. Leave everything between the posts empty below Y 13.
  - **Reference:** `assets/pasture_pantry/models/block/aging_shelf.json`, which is made of the same dry wood.
  - **Done when:** It can't be confused with the aging shelf, and two stacked on top of each other look like one tall rack.
  - **Notes:**

- [ ] **ART-057: Whole carcasses**
  - **Make:** Three neat bundles: a cow, a pig, and a sheep, each rolled up in its own hide and tied with twine, like a parcel from a farm shop. There is **no head, face, legs, hooves, tail, or blood**. You can only tell the animal from the hide: brown and white patches for the cow, smooth pink for the pig, and thick curly cream wool for the sheep. Two rounds of twine squeeze each bundle slightly, and a loop of twine at the top goes over a hook. Each one is a sprite and a 3D model.
  - **Files:** `assets/pasture_pantry/textures/item/cow_carcass.png`, `assets/pasture_pantry/textures/item/pig_carcass.png`, `assets/pasture_pantry/textures/item/sheep_carcass.png`, `assets/pasture_pantry/models/block/cow_carcass.json`, `assets/pasture_pantry/textures/block/cow_carcass.png`, `assets/pasture_pantry/models/block/pig_carcass.json`, `assets/pasture_pantry/textures/block/pig_carcass.png`, `assets/pasture_pantry/models/block/sheep_carcass.json`, `assets/pasture_pantry/textures/block/sheep_carcass.png`
  - **Source:** `art/blockbench/cow_carcass.bbmodel`, `art/blockbench/pig_carcass.bbmodel`, `art/blockbench/sheep_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each model hangs upright and is centered on X 8 and Z 8. The bundle is about 10 wide and exactly 8 deep (Z 4–12), from Y 1 to Y 12, with the loop up to Y 14. On a butcher's block it lies on its back, so the front (north) must look good from above. No more than about 12 cubes each.
  - **Reference:** The hides in `textures/entity/cow/cow_temperate.png`, `textures/entity/pig/pig_temperate.png`, and `textures/entity/sheep/sheep_wool.png`, for colors only.
  - **Done when:** A child could look at them and only see tidy parcels, and you can still tell the three apart across a room.
  - **Notes:**

- [ ] **ART-058: Sides of meat**
  - **Make:** The same three after the hide is off: a Side of Beef, a Side of Pork, and a Side of Lamb. Each is a clean, simple slab in a net of twine, as in an old butcher's window, with a smooth layer of cream fat along one side. *Beef* is the biggest, deep red with marbling. *Pork* is pale pink with the thickest fat. *Lamb* is the smallest and slimmest, rosy with a thin layer of fat. There are no bones sticking out and nothing wet or dripping. Each one is a sprite and a 3D model, with a loop of twine at the top.
  - **Files:** `assets/pasture_pantry/textures/item/side_of_beef.png`, `assets/pasture_pantry/textures/item/side_of_pork.png`, `assets/pasture_pantry/textures/item/side_of_lamb.png`, `assets/pasture_pantry/models/block/side_of_beef.json`, `assets/pasture_pantry/textures/block/side_of_beef.png`, `assets/pasture_pantry/models/block/side_of_pork.json`, `assets/pasture_pantry/textures/block/side_of_pork.png`, `assets/pasture_pantry/models/block/side_of_lamb.json`, `assets/pasture_pantry/textures/block/side_of_lamb.png`
  - **Source:** `art/blockbench/side_of_beef.bbmodel`, `art/blockbench/side_of_pork.bbmodel`, `art/blockbench/side_of_lamb.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each hangs upright, is centered on X 8 and Z 8, is 8 to 10 wide and no more than 8 deep, from Y 1 to Y 12, with the loop up to Y 14. The front (north) must look good from above. No more than about 10 cubes each.
  - **Reference:** `textures/item/beef.png`, `textures/item/porkchop.png`, and `textures/item/mutton.png` for the colors of the meat.
  - **Done when:** They look like something from a good butcher's shop, match the bundles in ART-057 in size, and the three are easy to tell apart.
  - **Notes:**

- [ ] **ART-059: Chicken and rabbit bundles**
  - **Make:** Two small bundles, drawn as sprites only: a whole chicken and a whole rabbit, plucked or skinned, wrapped in cream paper and tied with twine. The chicken's paper is open at the top to show a plump, pale golden breast, and one white feather is tucked under the twine. The rabbit's is slimmer, showing a little rosy pink, with a sprig of green herbs under the twine. No heads, feet, or ears.
  - **Files:** `assets/pasture_pantry/textures/item/chicken_carcass.png`, `assets/pasture_pantry/textures/item/rabbit_carcass.png`
  - **Size:** 16×16. They also lie flat on a butcher's block, so they should look right from straight above.
  - **Reference:** `textures/item/chicken.png` and `textures/item/rabbit.png`. Ours must look clearly different from both.
  - **Done when:** You can tell them apart from each other and from the raw meat they turn into.
  - **Notes:**

- [ ] **ART-060: Hide, fat, and lard**
  - **Make:** Three sprites. *Raw Hide:* a flat, pale tan hide with soft uneven edges, stretched slightly, and lighter and rougher than leather. *Animal Fat:* two or three smooth, creamy white pieces with a faint pink tint. *Lard:* a small brown stoneware crock with a cloth tied back, full of smooth white lard with one scoop taken out.
  - **Files:** `assets/pasture_pantry/textures/item/raw_hide.png`, `assets/pasture_pantry/textures/item/animal_fat.png`, `assets/pasture_pantry/textures/item/lard.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/leather.png` for the hide, which must be clearly different, and `assets/pasture_pantry/textures/item/butter.png` for the fat and lard, which must not look like butter.
  - **Done when:** None of them can be mistaken for leather, butter, cheese curds, or sugar.
  - **Notes:**

- [ ] **ART-061: Ribs**
  - **Make:** Two sprites of the same rack of four or five ribs at an angle, with pale bone ends in a neat row along one edge. *Raw Ribs:* clean red meat with a little cream fat. *Grilled Ribs:* glossy, dark brown-red, with a sticky glaze, black grill marks, and a bright highlight.
  - **Files:** `assets/pasture_pantry/textures/item/raw_ribs.png`, `assets/pasture_pantry/textures/item/grilled_ribs.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/beef.png` and `textures/item/cooked_beef.png` for the meat colors.
  - **Done when:** The bone ends make it obvious that they are ribs, even at inventory size.
  - **Notes:**

- [ ] **ART-062: Bacon**
  - **Make:** Three sprites. *Pork Belly:* a thick rectangular slab with even stripes of pink meat and cream fat, seen at an angle. *Bacon:* two flat, smoked strips side by side, deep pink and cream, with a darker brown edge. *Crispy Bacon:* two wavy, curled strips, browned and glossy, with golden fat.
  - **Files:** `assets/pasture_pantry/textures/item/pork_belly.png`, `assets/pasture_pantry/textures/item/bacon.png`, `assets/pasture_pantry/textures/item/crispy_bacon.png`
  - **Size:** 16×16. They also lie flat in a skillet and hang on a drying rack.
  - **Reference:** `textures/item/porkchop.png` for the pinks.
  - **Done when:** You can see the same stripes in all three, and tell the smoked bacon from the crispy bacon at a glance.
  - **Notes:**

- [ ] **ART-063: Ham**
  - **Make:** Three sprites. *Raw Ham:* a plump, rounded leg of pork, pale pink with a cap of cream fat, a short end of clean bone, and a loop of twine for hanging. *Smoked Ham:* the same shape, now a deep mahogany brown with a golden shine and a net pattern from the twine. *Ham Slice:* one round slice, rosy pink, with a thin brown edge, a line of fat, and a small ring of bone in the middle.
  - **Files:** `assets/pasture_pantry/textures/item/raw_ham.png`, `assets/pasture_pantry/textures/item/smoked_ham.png`, `assets/pasture_pantry/textures/item/ham_slice.png`
  - **Size:** 16×16. The two whole hams hang upright on a drying rack with the loop at the top.
  - **Reference:** `textures/item/porkchop.png` for the raw pinks.
  - **Done when:** The raw and smoked hams have the same outline. None can be mistaken for a chicken leg.
  - **Notes:**

- [ ] **ART-064: Sausages**
  - **Make:** Three sprites of two plump sausages linked by a twist. *Raw Sausage:* pale pink, with specks of garlic and fat. *Sausage:* fried golden brown, with darker seared stripes and a shine. *Smoked Sausage:* deep red-brown and slightly wrinkled, tied at the ends with twine.
  - **Files:** `assets/pasture_pantry/textures/item/raw_sausage.png`, `assets/pasture_pantry/textures/item/sausage.png`, `assets/pasture_pantry/textures/item/smoked_sausage.png`
  - **Size:** 16×16. They also lie flat in a skillet and hang on a drying rack.
  - **Done when:** The three have the same outline and are easy to tell apart by color.
  - **Notes:**

- [ ] **ART-065: Jerky**
  - **Make:** Three or four thin, twisted strips of dried meat in a loose bunch. They are dark red-brown, leathery, and matte, with rough edges and lighter grain running along them.
  - **Files:** `assets/pasture_pantry/textures/item/jerky.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/rotten_flesh.png` and `textures/item/leather.png`. Ours must look clearly different from both, and tasty.
  - **Done when:** It looks like a snack, and can't be mistaken for bacon.
  - **Notes:**

- [ ] **ART-066: Glazed Ham**
  - **Make:** A holiday ham, before and after baking. *Unbaked Glazed Ham*, a sprite: the Smoked Ham from ART-063, lying down, scored in a diamond pattern and brushed with honey, with raw red apple slices around it. It also lies flat inside the oven. *Glazed Ham*, a sprite and a 3D model for plates: one generous serving on its own, two thick rosy slices leaning on each other with a dark, sticky, diamond-patterned crust along the top edge, and golden baked apple slices next to them.
  - **Files:** `assets/pasture_pantry/textures/item/unbaked_glazed_ham.png`, `assets/pasture_pantry/textures/item/glazed_ham.png`, `assets/pasture_pantry/models/block/glazed_ham.json`, `assets/pasture_pantry/textures/block/glazed_ham.png`
  - **Source:** `art/blockbench/glazed_ham.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 8, and has no more than about 15 cubes.
  - **Reference:** `assets/pasture_pantry/models/block/sunday_roast.json` for the level of detail.
  - **Done when:** The shiny glaze is the first thing you see, and the serving looks festive.
  - **Notes:**

- [ ] **ART-067: Bacon and Eggs**
  - **Make:** A farmhouse breakfast, as a sprite and as a 3D model for plates: a thick slice of toast with a fried egg on top, the yolk bright and slightly off center, and two crispy, wavy strips of bacon crossed next to it or over the edge. There is no plate in it, because it is placed on ours.
  - **Files:** `assets/pasture_pantry/textures/item/bacon_and_eggs.png`, `assets/pasture_pantry/models/block/bacon_and_eggs.json`, `assets/pasture_pantry/textures/block/bacon_and_eggs.png`
  - **Source:** `art/blockbench/bacon_and_eggs.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 6, and has no more than about 15 cubes.
  - **Reference:** `assets/pasture_pantry/textures/item/fried_egg.png` for the egg, and the Crispy Bacon from ART-062.
  - **Done when:** You can pick out the egg, bacon, and toast at inventory size.
  - **Notes:**

- [ ] **ART-068: Bone Broth**
  - **Make:** A warm, clear soup, as a sprite and as a 3D model for plates: our wooden bowl full of glossy, golden brown broth, with a few slices of orange carrot, bits of green, small round spots of shining fat, and one clean, pale bone leaning on the rim.
  - **Files:** `assets/pasture_pantry/textures/item/bone_broth.png`, `assets/pasture_pantry/models/block/bone_broth.json`, `assets/pasture_pantry/textures/block/bone_broth.png`
  - **Source:** `art/blockbench/bone_broth.bbmodel`
  - **Size:** 32×32 texture for the model and 16×16 for the sprite. The model is centered on X and Z, sits on Y 0, is about 12 wide and no taller than 10, and has no more than about 15 cubes.
  - **Reference:** The wooden bowl from `assets/pasture_pantry/models/block/borscht.json`.
  - **Done when:** It is clearly a thin broth, not a stew, and can't be mistaken for vanilla's rabbit stew or mushroom stew.
  - **Notes:**

- [ ] **ART-069: Sausage Hash**
  - **Make:** A rough, generous heap of fried food: golden potato cubes, wilted green cabbage, bits of browned onion, and round slices of red-brown smoked sausage on top. There is no bowl.
  - **Files:** `assets/pasture_pantry/textures/item/sausage_hash.png`
  - **Size:** 16×16. It also lies flat in a skillet and on plates.
  - **Reference:** `assets/pasture_pantry/textures/item/potato_pancakes.png` for the fried gold.
  - **Done when:** The round sausage slices stand out, and it can't be mistaken for the potato pancakes.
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
