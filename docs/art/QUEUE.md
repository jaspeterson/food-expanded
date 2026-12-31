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

- [ ] **ART-084: Doe**
  - **Make:** The female of the deer in ART-078, which is now the *buck* only. She gets a model, animations, and a texture of her own, so that she looks like a doe and not like a buck without antlers. Start from your deer and keep the family likeness, but make her a little smaller and slimmer, with a thinner neck, a finer, narrower head, and large, soft eyes and ears. Her coat is lighter and warmer than the buck's, with the same pale belly and white under the tail. No antlers, and nothing on her head where they would have been. She is the one players see most, often with a fawn beside her, so she should look gentle and alert. She needs the same animations as the buck:
    - `idle`: always playing, under everything else. Breathing, and an ear that flicks now and then.
    - `walk`: one full step with each foot, 1 second long. The game plays it much faster when she runs, so make sure it also looks right at three times the speed.
    - `graze`: plays once, and is **exactly 4 seconds** long. It starts and ends in the normal pose, and the mouth reaches the grass.
  - **Files:** `assets/pasture_pantry/animals/doe.geo.json`, `assets/pasture_pantry/animals/doe.animation.json`, `assets/pasture_pantry/textures/entity/doe.png`
  - **Source:** `art/blockbench/doe.bbmodel`
  - **Size:** Her body and head should fit in 14×20×14 pixels. The head and tail may stick out. The texture is 64×64.
  - **Reference:** `assets/pasture_pantry/animals/deer.geo.json` and `assets/pasture_pantry/animals/fawn.geo.json`. She belongs between the two. Don't change either of them.
  - **Done when:** The gallery shows her with no red problems, every animation plays without parts coming loose, and looped ones have no jump. A buck, a doe, and a fawn side by side look like one family, and she can be told from the buck by her shape and color alone.
  - **Notes:**

- [x] **ART-027: Hearty effect icon**
  - **Make:** The heart is approved, so keep its shape, color, and highlight. Only the utensils need work, because you can't tell what they are: the spoon is a brown lump, and the fork has no visible prongs. Make the heart one or two pixels smaller if that gives them room. The *fork* sticks out at the top right in bright iron, with three separate prongs pointing up and out, and at least one transparent pixel between them. The *spoon* sticks out at the top left in light, warm wood, with a clear oval bowl about 4 pixels wide that is darker in the hollow middle. Their thin, straight handles come out at the bottom, opposite their heads. No steam.
  - **Files:** `assets/pasture_pantry/textures/mob_effect/hearty.png`
  - **Size:** 18×18, with a 1-pixel empty border.
  - **Reference:** `textures/mob_effect/health_boost.png`. Ours must look clearly different from it.
  - **Done when:** At its real size, anyone would say "a heart with a fork and a spoon". The heart is still the first thing you see.
  - **Notes:** Kept the red palette and cream glint. Lowered the lobes to clear three separate tines and a hollow wooden bowl.

- [x] **ART-052: Grilled Cheese**
  - **Make:** Keep the colors, the melted cheese, and the toasted bread, because they work. The two halves run together into one shape, so make them clearly two pieces. Each half is its own triangle with crust along its two short sides and melted cheese along the cut side. Lay one half flat in front, and lean the other against it from behind, turned so that its point faces a different way. Put a full dark outline around each half where they overlap, or a gap of at least one transparent pixel. The one short drip of cheese stays on the front half.
  - **Files:** `assets/pasture_pantry/textures/item/grilled_cheese.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/bread.png` for the bread colors.
  - **Done when:** You can count two triangles at inventory size, the melted cheese is still the first thing you see, and it can't be mistaken for vanilla's bread.
  - **Notes:** The rear wedge stands on end with a vertical cheese seam. The flat wedge carries the drip.

- [x] **ART-070: Hanging Hook, inventory picture**
  - **Make:** The hook from ART-054 as a sprite, because in the inventory the 3D model is seen from above and looks like a nail. Show it straight from the side: the small round plate at the top, two chain links, and the blunt S-shaped hook, which is the biggest part. Fill the height of the sprite.
  - **Files:** `assets/pasture_pantry/textures/item/hanging_hook.png`
  - **Size:** 16×16
  - **Reference:** `textures/item/iron_chain.png` and `textures/item/lantern.png`, which vanilla draws for the same reason. Use the iron colors.
  - **Done when:** It is obviously a hook at inventory size, and can't be mistaken for vanilla's chain or fishing rod.
  - **Notes:** Side view with a low mounting plate, two links and a wide S bend. Use the sprite for inventory.

- [x] **ART-072: Duck items**
  - **Make:** Five sprites, matching the duck from ART-071, so do that one first. *Duck Egg:* larger and rounder than vanilla's egg, in a pale blue-green. *Raw Duck:* two pieces or one plump breast, darker and redder than raw chicken, with a thick edge of cream fat. *Cooked Duck:* the same cut roasted deep golden brown, with crisp, glossy, scored skin. *Duck Carcass:* the same cream paper bundle tied with twine as our chicken's, with a plump, slightly darker breast showing, and a feather in the duck's own colors under the twine. No head or feet. *Duck Spawn Egg:* a spawn egg like vanilla's, in the duck's colors, with one feature that says duck, such as its bill.
  - **Files:** `assets/pasture_pantry/textures/item/duck_egg.png`, `assets/pasture_pantry/textures/item/raw_duck.png`, `assets/pasture_pantry/textures/item/cooked_duck.png`, `assets/pasture_pantry/textures/item/duck_carcass.png`, `assets/pasture_pantry/textures/item/duck_spawn_egg.png`
  - **Size:** 16×16. The meat also lies flat in a skillet and on a plate, and the carcass on a butcher's block.
  - **Reference:** `textures/item/egg.png`, `textures/item/blue_egg.png`, `textures/item/chicken.png`, `textures/item/chicken_spawn_egg.png`, and `assets/pasture_pantry/textures/item/chicken_carcass.png`, which is ours.
  - **Done when:** None of them can be confused with vanilla's or our own chicken version at inventory size, and the egg isn't mistaken for vanilla's blue egg.
  - **Notes:** Pale jade egg, paired breast cuts, cream parcel with a teal feather, and a mallard spawn egg with a gold bill.

- [x] **ART-074: Turkey items**
  - **Make:** Five sprites, matching the turkey from ART-073, so do that one first. *Raw Turkey:* a thick, pale pink drumstick, bigger than anything chicken has. *Cooked Turkey:* the same drumstick roasted a deep golden brown, with a glossy highlight and a clean bone end. *Turkey Carcass:* the same cream paper bundle tied with twine as our chicken's, but filling the whole sprite, with a banded tail feather under the twine. No head or feet. *Uncooked Turkey:* a whole pale bird in a shallow roasting pan, legs tied together with twine, with bread stuffing and a bit of green showing. *Turkey Spawn Egg:* a spawn egg like vanilla's, in the tom's colors, with one feature that says turkey, such as its fan.
  - **Files:** `assets/pasture_pantry/textures/item/raw_turkey.png`, `assets/pasture_pantry/textures/item/cooked_turkey.png`, `assets/pasture_pantry/textures/item/turkey_carcass.png`, `assets/pasture_pantry/textures/item/uncooked_turkey.png`, `assets/pasture_pantry/textures/item/turkey_spawn_egg.png`
  - **Size:** 16×16. The meat also lies flat in a skillet and on a plate, the carcass on a butcher's block, and the pan in the brick oven.
  - **Reference:** `textures/item/chicken.png`, `textures/item/cooked_chicken.png`, `textures/item/chicken_spawn_egg.png`, and `assets/pasture_pantry/textures/item/chicken_carcass.png`, which is ours.
  - **Done when:** None of them can be confused with a chicken or duck version at inventory size, and raw and cooked can be told apart at a glance.
  - **Notes:** Used the tom’s copper tail bands on the parcel and spawn egg. Drumsticks share a silhouette and the tied whole bird sits in a dark iron pan.

- [x] **ART-075: Roast Turkey**
  - **Make:** One serving from a big roast bird, as a model for plates and platters, and a sprite. Two or three thick slices of white meat with crisp golden skin along one edge lean on each other, next to a small mound of herby bread stuffing. No gravy, plate, or bones. It should look like the best meal of the year.
  - **Files:** `assets/pasture_pantry/models/block/roast_turkey.json`, `assets/pasture_pantry/textures/block/roast_turkey.png`, `assets/pasture_pantry/textures/item/roast_turkey.png`
  - **Source:** `art/blockbench/roast_turkey.bbmodel`
  - **Size:** The model fits in 10×6×10 pixels, sits on Y 0, and is centered. The texture is 32×32, and the sprite 16×16.
  - **Reference:** `assets/pasture_pantry/models/block/glazed_ham.json`, which is ours, for the size and style of a serving.
  - **Done when:** The skin, meat, and stuffing can be told apart on a plate, up to eight of them look good in a pile on a platter, and it isn't mistaken for the Glazed Ham.
  - **Notes:** Three leaning white slices with separate crisp skin caps and a sage-flecked stuffing mound. Checked oblique and overhead views. Eight-serving stack still needs in-game review.

- [x] **ART-077: Quail items**
  - **Make:** Four sprites, matching the quail from ART-076, so do that one first. *Quail Egg:* clearly smaller than vanilla's egg, cream with bold, dark brown speckles. *Raw Quail:* one tiny whole bird, pale pink, with its legs tucked in. *Cooked Quail:* the same little bird roasted golden brown and glossy. *Quail Spawn Egg:* a spawn egg like vanilla's, in the quail's colors, with one feature that says quail, such as its plume.
  - **Files:** `assets/pasture_pantry/textures/item/quail_egg.png`, `assets/pasture_pantry/textures/item/raw_quail.png`, `assets/pasture_pantry/textures/item/cooked_quail.png`, `assets/pasture_pantry/textures/item/quail_spawn_egg.png`
  - **Size:** 16×16. The meat also lies flat in a skillet and on a plate.
  - **Reference:** `textures/item/egg.png`, `textures/item/brown_egg.png`, `textures/item/chicken.png`, and `textures/item/chicken_spawn_egg.png`.
  - **Done when:** The egg stands out from every other egg by its size and speckles, and the meat is obviously a whole, small bird, not a chicken.
  - **Notes:** Small speckled egg, tucked whole birds and a curled plume on the spawn egg.

- [x] **ART-079: Venison and deer spawn egg**
  - **Make:** Three sprites. *Raw Venison:* a lean, thick, round-cut steak, a deeper, darker red than beef, with only a thin edge of fat. *Cooked Venison:* the same steak, seared dark brown with two grill marks and a glossy highlight. *Deer Spawn Egg:* a spawn egg like vanilla's, in the deer's colors, with one feature that says deer, such as its antlers.
  - **Files:** `assets/pasture_pantry/textures/item/raw_venison.png`, `assets/pasture_pantry/textures/item/cooked_venison.png`, `assets/pasture_pantry/textures/item/deer_spawn_egg.png`
  - **Size:** 16×16. The meat also lies flat in a skillet and on a plate.
  - **Reference:** `textures/item/beef.png`, `textures/item/cooked_beef.png`, `textures/item/mutton.png`, and `textures/item/cow_spawn_egg.png`.
  - **Done when:** Raw and cooked venison can't be confused with beef or mutton at inventory size.
  - **Notes:** Paired round cuts in dark red and seared brown with two grill marks. Forked antlers distinguish the spawn egg.

- [x] **ART-080: Deer Carcass and Side of Venison**
  - **Make:** The same kind of bundles as ART-057 and ART-058, for a deer. Never gory: no head, face, antlers, hooves, or blood. *Deer Carcass:* a long, slim bundle in the deer's brown hide with a pale belly, tied with twine at the top, which hangs on the hanging hook. *Side of Venison:* the same shape without its hide: clean, dark red meat with a little cream fat, tied with twine. Each needs a model and a sprite.
  - **Files:** `assets/pasture_pantry/models/block/deer_carcass.json`, `assets/pasture_pantry/textures/block/deer_carcass.png`, `assets/pasture_pantry/textures/item/deer_carcass.png`, `assets/pasture_pantry/models/block/side_of_venison.json`, `assets/pasture_pantry/textures/block/side_of_venison.png`, `assets/pasture_pantry/textures/item/side_of_venison.png`
  - **Source:** `art/blockbench/deer_carcass.bbmodel`, `art/blockbench/side_of_venison.bbmodel`
  - **Size:** The same position and texture size as `cow_carcass.json` and `side_of_beef.json`, which are ours, but a little slimmer. Sprites are 16×16.
  - **Reference:** `assets/pasture_pantry/models/block/cow_carcass.json` and `assets/pasture_pantry/models/block/side_of_beef.json`.
  - **Done when:** Both hang on the hook in the same place as the cow's, they can be told from the cow's by shape and color, and they are neat enough for a cozy kitchen.
  - **Notes:** Same Y 1–14 range and loop as cow. Slimmer waist, tawny coat, dark meat and matching gold cord.

- [x] **ART-082: Crab, shrimp, and crab spawn egg**
  - **Make:** Five sprites. *Raw Crab:* a whole crab from above, with a dull, dark blue-green shell and its claws folded in. *Cooked Crab:* the same shape in bright orange-red with a glossy highlight. *Raw Shrimp:* one curled shrimp, gray and slightly see-through in feeling, drawn with solid pixels. *Cooked Shrimp:* the same curl in pink and cream stripes. *Crab Spawn Egg:* a spawn egg like vanilla's, in the colors of the crab in ART-081, with one feature that says crab, such as its claws.
  - **Files:** `assets/pasture_pantry/textures/item/raw_crab.png`, `assets/pasture_pantry/textures/item/cooked_crab.png`, `assets/pasture_pantry/textures/item/raw_shrimp.png`, `assets/pasture_pantry/textures/item/cooked_shrimp.png`, `assets/pasture_pantry/textures/item/crab_spawn_egg.png`
  - **Size:** 16×16. The food also lies flat in a skillet and on a plate.
  - **Reference:** `textures/item/cod.png`, `textures/item/cooked_cod.png`, `textures/item/tropical_fish.png`, and `textures/item/turtle_spawn_egg.png`.
  - **Done when:** Raw and cooked can be told apart at inventory size by color alone, and the shrimp can't be mistaken for a tropical fish or a prawn cracker.
  - **Notes:** Matched silhouettes for the two cooking states. Cool slate shells turn orange and the curled shrimp gains cream bands.

- [x] **ART-083: Crab Trap**
  - **Make:** A low, handmade trap that stands on the bottom of the sea: a frame of thin sticks with a net of twine around it, a funnel-shaped opening on the front that crabs climb in through, and a loop of rope on top to lift it by. You can see inside through the net. It comes as three models that share one texture and are the same apart from what is inside: *empty*; *baited*, with a small lump of meat hanging in the middle; and *with a catch*, with a crab and a shrimp or two sitting on the bottom.
  - **Files:** `assets/pasture_pantry/models/block/crab_trap.json`, `assets/pasture_pantry/models/block/crab_trap_bait.json`, `assets/pasture_pantry/models/block/crab_trap_catch.json`, `assets/pasture_pantry/textures/block/crab_trap.png`
  - **Source:** `art/blockbench/crab_trap.bbmodel`, `art/blockbench/crab_trap_bait.bbmodel`, `art/blockbench/crab_trap_catch.bbmodel`
  - **Size:** 14×10×14 pixels, from X and Z 1 to 15 and Y 0 to 10. The rope loop may stick out above. The texture is 64×64. The front faces north.
  - **Reference:** `assets/pasture_pantry/models/block/drying_rack.json`, which is made of the same wood and twine.
  - **Done when:** The three states can be told apart from a few blocks away under water, and it looks right from every side. The net's holes are fully clear.
  - **Notes:** All states share crab_trap.png. Use a cutout render layer for the open mesh. Checked the north funnel and catch through the top and sides in the gallery.

- [ ] **ART-085: Trough**
  - **Make:** A long, low feeding trough made of thick, worn planks on short legs, the kind every old farm has. It comes as four models that share one texture and differ only in the feed: *empty*, *a little*, *half*, and *full*. The feed is a loose, golden mix of straw and grain that suits wheat, seeds, and carrots alike. Several troughs in a row should look like one long one, so the short ends are plain and flush.
  - **Files:** `assets/pasture_pantry/models/block/trough0.json`, `assets/pasture_pantry/models/block/trough1.json`, `assets/pasture_pantry/models/block/trough2.json`, `assets/pasture_pantry/models/block/trough3.json`, `assets/pasture_pantry/textures/block/trough.png`
  - **Source:** `art/blockbench/trough.bbmodel`
  - **Size:** 16×9×10 pixels: X 0 to 16, Y 0 to 9, Z 3 to 13. The texture is 64×64.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/trough3.json` shows the space. `assets/pasture_pantry/models/block/drying_rack.json` is made of the same wood.
  - **Done when:** The four fills can be told apart from ten blocks away, and three in a row have no visible seams.
  - **Notes:**

- [ ] **ART-086: Nest Box**
  - **Make:** A cozy, shallow wooden tray with a round nest of straw inside, hollow in the middle, with a few straws sticking out over the edge. It comes as four models that share one texture: *no eggs*, *one*, *two*, and *three eggs*. The eggs are cream with faint speckles, so that they can stand for a chicken's, a duck's, or a quail's. A bird stands on top while it lays.
  - **Files:** `assets/pasture_pantry/models/block/nest_box0.json`, `assets/pasture_pantry/models/block/nest_box1.json`, `assets/pasture_pantry/models/block/nest_box2.json`, `assets/pasture_pantry/models/block/nest_box3.json`, `assets/pasture_pantry/textures/block/nest_box.png`
  - **Source:** `art/blockbench/nest_box.bbmodel`
  - **Size:** 14×6×14 pixels, X and Z 1 to 15. Loose straws may stick out by 1. Eggs are about 3×4×3. The texture is 64×64.
  - **Reference:** `models/block/turtle_egg.json` for how vanilla shows eggs on the ground.
  - **Done when:** The number of eggs can be counted from above, and it looks soft enough to sit in.
  - **Notes:**

- [ ] **ART-087: Grooming Brush**
  - **Make:** A sprite of an old-fashioned stable brush: an oval wooden back with a leather strap across it, and thick straw bristles. It must not look like vanilla's archaeology brush, which is long and thin.
  - **Files:** `assets/pasture_pantry/textures/item/grooming_brush.png`
  - **Size:** 16×16.
  - **Reference:** `textures/item/brush.png`, to be different from it.
  - **Done when:** Anyone would say it is for a horse, not for paint.
  - **Notes:**

- [ ] **ART-088: Chili Peppers**
  - **Make:** A low, bushy plant with narrow, dark green leaves that is picked by hand and keeps growing. Seven sprites. *Stage 0:* two small sprouts. *Stage 1:* a leafy little bush. *Stage 2:* the full bush with a few white flowers and small green peppers. *Stage 3:* the same bush with many slim, shiny red peppers that point down. After picking it goes back to stage 2, so the leaves of those two must match exactly. *Wild:* a looser, scruffier plant with two or three red peppers. *Chili Pepper:* one curved red pepper with a green stem and a small highlight. *Seeds:* a few flat, pale yellow seeds.
  - **Files:** `assets/pasture_pantry/textures/block/chili_peppers_stage0.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage1.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage2.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage3.png`, `assets/pasture_pantry/textures/block/wild_chili_peppers.png`, `assets/pasture_pantry/textures/item/chili_pepper.png`, `assets/pasture_pantry/textures/item/chili_pepper_seeds.png`
  - **Size:** 16×16 each, with a transparent background. The crop textures are drawn on vanilla's crop shape, four upright planes, so they must look right when repeated side by side. The wild plant is drawn on two crossed planes.
  - **Reference:** `textures/block/carrots_stage0.png` to `carrots_stage3.png` for how vanilla draws crops, and our own `assets/pasture_pantry/textures/block/tomatoes_stage3.png` for our style.
  - **Done when:** A ripe field is clearly red from ten blocks away, and can't be mistaken for tomatoes or sweet berries. The pepper can't be mistaken for a carrot.
  - **Notes:**

- [ ] **ART-089: Strawberries**
  - **Make:** A plant that stays low to the ground, with round leaves in threes, and is picked by hand. Seven sprites. *Stage 0:* one or two tiny leaves. *Stage 1:* a small mound of leaves. *Stage 2:* the full mound with white flowers that have yellow middles, and a few pale green berries. *Stage 3:* the same mound with plump red berries that hang over the edge. After picking it goes back to stage 2, so the leaves must match exactly. Keep all stages in the lower 9 pixels. *Wild:* a smaller, looser plant with a few little berries. *Strawberry:* one big heart-shaped berry with seeds and a green cap. *Seeds:* a few tiny tan seeds.
  - **Files:** `assets/pasture_pantry/textures/block/strawberries_stage0.png`, `assets/pasture_pantry/textures/block/strawberries_stage1.png`, `assets/pasture_pantry/textures/block/strawberries_stage2.png`, `assets/pasture_pantry/textures/block/strawberries_stage3.png`, `assets/pasture_pantry/textures/block/wild_strawberries.png`, `assets/pasture_pantry/textures/item/strawberry.png`, `assets/pasture_pantry/textures/item/strawberry_seeds.png`
  - **Size:** 16×16 each, with a transparent background. The crop textures are drawn on vanilla's crop shape, four upright planes, so they must look right when repeated side by side. The wild plant is drawn on two crossed planes.
  - **Reference:** `textures/block/carrots_stage0.png` to `carrots_stage3.png` for how vanilla draws crops, and our own `assets/pasture_pantry/textures/block/tomatoes_stage3.png` for our style. `textures/item/sweet_berries.png` shows what the berry must not look like.
  - **Done when:** It reads as strawberries at a glance, both in the field and in the inventory, and not as sweet berries.
  - **Notes:**

- [ ] **ART-090: Soybeans**
  - **Make:** A knee-high plant with soft, oval leaves in threes. It is broken to harvest it. Six sprites. *Stage 0:* two sprouts. *Stage 1:* a small leafy plant. *Stage 2:* a full, green plant with a few fuzzy green pods. *Stage 3:* the leaves have turned golden yellow, and the plant is full of plump, tan pods. *Wild:* a thinner plant, half green and half yellow, with a few pods. *Soybeans:* a small handful of round, cream-colored beans, with one open pod. They are also what you plant.
  - **Files:** `assets/pasture_pantry/textures/block/soybean_crop_stage0.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage1.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage2.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage3.png`, `assets/pasture_pantry/textures/block/wild_soybeans.png`, `assets/pasture_pantry/textures/item/soybeans.png`
  - **Size:** 16×16 each, with a transparent background. The crop textures are drawn on vanilla's crop shape, four upright planes, so they must look right when repeated side by side. The wild plant is drawn on two crossed planes.
  - **Reference:** `textures/block/carrots_stage0.png` to `carrots_stage3.png` for how vanilla draws crops, and our own `assets/pasture_pantry/textures/block/tomatoes_stage3.png` for our style.
  - **Done when:** You can tell a ripe plant from an unripe one by color alone, and a ripe field can't be mistaken for wheat.
  - **Notes:**

- [ ] **ART-091: Grapes**
  - **Make:** Three sprites. *Wild Grapes:* a small, tangled vine that sprawls over the ground, with a bunch or two of purple grapes. It is drawn on two crossed planes. *Grapes:* one full bunch of round purple grapes with a short stem and one leaf. *Grape Seeds:* a few small, brown, teardrop-shaped seeds.
  - **Files:** `assets/pasture_pantry/textures/block/wild_grapes.png`, `assets/pasture_pantry/textures/item/grapes.png`, `assets/pasture_pantry/textures/item/grape_seeds.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** `textures/item/glow_berries.png` and `textures/item/sweet_berries.png` for how vanilla draws small fruit.
  - **Done when:** The bunch reads as grapes at inventory size, and can't be mistaken for chorus fruit.
  - **Notes:**

- [ ] **ART-092: Trellis**
  - **Make:** A light wooden lattice that a grapevine climbs, as in a small vineyard: two or three thin upright poles and a few crossbars tied with string. It comes as five models that share one texture. *0:* bare. *1:* a young vine winds up the lowest third. *2:* leaves cover most of it. *3:* the same, with small, pale green bunches. *4:* the same, with full purple bunches of the grapes in ART-091. The bunches hang on both sides. After picking it goes back to 2, so the leaves in 2, 3, and 4 must be the same. Players put many together, both next to and on top of each other, so the lattice and the leaves have to continue across the edges without a visible seam.
  - **Files:** `assets/pasture_pantry/models/block/trellis0.json`, `assets/pasture_pantry/models/block/trellis1.json`, `assets/pasture_pantry/models/block/trellis2.json`, `assets/pasture_pantry/models/block/trellis3.json`, `assets/pasture_pantry/models/block/trellis4.json`, `assets/pasture_pantry/textures/block/trellis.png`
  - **Source:** `art/blockbench/trellis.bbmodel`
  - **Size:** 16×16 pixels wide and tall, and at most 8 deep: Z 4 to 12. It runs along X. The texture is 64×64. At most 40 cubes in the fullest model, because vineyards can be big.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/trellis4.json` shows the space. `textures/block/ladder.png` for thin wood, and `textures/block/vine.png` for leaves.
  - **Done when:** A wall of 3×3 trellises looks like one vine, all five can be told apart from ten blocks away, and you can still see through the bare one.
  - **Notes:**

- [ ] **ART-093: Olive Tree**
  - **Make:** Leaves, a sapling, and two items. The trunk uses vanilla's logs. *Leaves:* small, narrow, silvery gray-green leaves. Four textures for whole blocks of leaves, which are the same except for what grows on them: *plain*, *in bloom*, *with unripe fruit*, and *with ripe fruit*. In bloom it has tiny cream flowers. Unripe olives are pale green, and ripe ones are deep green with a few that turn purple. The leaves themselves must not change between the four, because one block goes through all of them. Leaves have see-through gaps, as in vanilla, and are drawn in their final color, because the game doesn't tint them. *Sapling:* a small, slightly crooked tree with silvery leaves. *Olives:* three plump green olives on a short stem with two narrow leaves. *Cutting:* a short twig with narrow, silvery leaves and one cream flower. The lower end is cut at an angle.
  - **Files:** `assets/pasture_pantry/textures/block/olive_leaves.png`, `assets/pasture_pantry/textures/block/olive_leaves_bloom.png`, `assets/pasture_pantry/textures/block/olive_leaves_unripe.png`, `assets/pasture_pantry/textures/block/olive_leaves_ripe.png`, `assets/pasture_pantry/textures/block/olive_sapling.png`, `assets/pasture_pantry/textures/item/olive_sapling.png`, `assets/pasture_pantry/textures/item/olives.png`, `assets/pasture_pantry/textures/item/olive_cutting.png`
  - **Size:** 16×16 each. The leaves must repeat without a visible seam. `textures/item/olive_sapling.png` can be the same picture as the block's.
  - **Reference:** `textures/block/cherry_leaves.png` and `textures/block/flowering_azalea_leaves.png` for leaves in their final color, and `textures/block/oak_sapling.png`.
  - **Done when:** A tree with ripe fruit stands out from the oaks and acacias around it, the four stages can be told apart from ten blocks away, and the cutting looks like a twig and not like a sapling.
  - **Notes:**

- [ ] **ART-094: Lemon Tree**
  - **Make:** Leaves, a sapling, and two items. The trunk uses vanilla's logs. *Leaves:* broad, glossy, fresh green leaves. Four textures for whole blocks of leaves, which are the same except for what grows on them: *plain*, *in bloom*, *with unripe fruit*, and *with ripe fruit*. In bloom it has white, star-shaped flowers. Unripe lemons are small and lime green, and ripe ones are big and bright yellow. The leaves themselves must not change between the four, because one block goes through all of them. Leaves have see-through gaps, as in vanilla, and are drawn in their final color, because the game doesn't tint them. *Sapling:* a small, round tree with glossy leaves. *Lemon:* one bright yellow lemon with a pointed end, a highlight, and a small leaf. *Cutting:* a short twig with glossy green leaves and one white flower. The lower end is cut at an angle.
  - **Files:** `assets/pasture_pantry/textures/block/lemon_leaves.png`, `assets/pasture_pantry/textures/block/lemon_leaves_bloom.png`, `assets/pasture_pantry/textures/block/lemon_leaves_unripe.png`, `assets/pasture_pantry/textures/block/lemon_leaves_ripe.png`, `assets/pasture_pantry/textures/block/lemon_sapling.png`, `assets/pasture_pantry/textures/item/lemon_sapling.png`, `assets/pasture_pantry/textures/item/lemon.png`, `assets/pasture_pantry/textures/item/lemon_cutting.png`
  - **Size:** 16×16 each. The leaves must repeat without a visible seam. `textures/item/lemon_sapling.png` can be the same picture as the block's.
  - **Reference:** `textures/block/cherry_leaves.png` and `textures/block/flowering_azalea_leaves.png` for leaves in their final color, and `textures/block/oak_sapling.png`.
  - **Done when:** A tree with ripe fruit stands out from the oaks and acacias around it, the four stages can be told apart from ten blocks away, and the cutting looks like a twig and not like a sapling.
  - **Notes:**

- [ ] **ART-095: Ripe tomatoes in 3D, a test**
  - **Make:** The first crop with a harvest that becomes solid as it ripens. This is a test with tomatoes only: we compare the frame rate of a big field before any other crop is drawn. Keep the flat crossed planes with the leaves and stake from your textures for ART-028, and add round tomatoes as small cubes. *Stage 2:* two small, green tomatoes. *Stage 3:* four red tomatoes, each 3 to 4 pixels wide, hanging at different heights and sides, with a tiny green cap in the texture. Paint out the flat tomatoes on the planes, so that they aren't there twice. Stages 0 and 1 stay as they are.
  - **Files:** `assets/pasture_pantry/models/block/tomatoes_3d_stage2.json`, `assets/pasture_pantry/models/block/tomatoes_3d_stage3.json`, `assets/pasture_pantry/textures/block/tomatoes_3d.png`. These are new files. Don't change the ones from ART-028, which stay in use until the test is done.
  - **Source:** `art/blockbench/tomatoes_3d.bbmodel`
  - **Size:** The planes keep the size of vanilla's crop shape. At most 6 cubes for each model, and leave out every face that can't be seen. The texture is 32×32 or 64×64.
  - **Reference:** `assets/pasture_pantry/textures/block/tomatoes_stage2.png` and `tomatoes_stage3.png`.
  - **Done when:** The plant looks like the flat one from ten blocks away, and clearly better up close. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-096: Sprinkler**
  - **Make:** A small copper garden sprinkler that stands in the middle of a field: a round foot, a short pipe, and a head with four little arms that end in nozzles. Warm, bright copper with a few darker seams, and one small iron ring. The game adds the water drops, so don't draw any.
  - **Files:** `assets/pasture_pantry/models/block/sprinkler.json`, `assets/pasture_pantry/textures/block/sprinkler.png`
  - **Source:** `art/blockbench/sprinkler.bbmodel`
  - **Size:** At most 12×12×12 pixels, centered, standing on the ground. The texture is 32×32 or 64×64.
  - **Reference:** `textures/block/copper_block.png` and `textures/block/lightning_rod.png` for the copper. `assets/pasture_pantry/models/block/placeholder/sprinkler.json` shows the space.
  - **Done when:** It reads as a sprinkler from five blocks away and can't be mistaken for a lightning rod.
  - **Notes:**

- [ ] **ART-097: Scarecrow**
  - **Make:** A friendly scarecrow, two blocks tall, that a farmer made from what was lying around. It stands on a wooden pole with its arms stretched out to both sides. It has a pumpkin or sackcloth head with a crooked, kind smile, a floppy straw hat, a patched old shirt in faded red or blue, and straw sticking out of the sleeves, the collar, and under the hat. Cozy and a little silly, never creepy. The whole figure is one model that starts at the ground and reaches into the block above.
  - **Files:** `assets/pasture_pantry/models/block/scarecrow.json`, `assets/pasture_pantry/textures/block/scarecrow.png`, `assets/pasture_pantry/textures/item/scarecrow.png`. The last one is a flat 16×16 picture for the inventory, because the model is too tall for it.
  - **Source:** `art/blockbench/scarecrow.bbmodel`
  - **Size:** Up to 32 pixels tall: Y 0 to 32. The arms may reach from X -6 to 22. The front faces north. The texture is 64×64.
  - **Reference:** `textures/block/hay_block_side.png` for the straw. `assets/pasture_pantry/models/block/placeholder/scarecrow.json` shows the space.
  - **Done when:** It is clearly a scarecrow from 20 blocks away, and nobody would be scared to have it next to their house.
  - **Notes:**

- [ ] **ART-098: Fermenting Crock**
  - **Make:** A round, heavy stoneware crock with a warm, salt-glazed brown body, a darker band around the shoulder, and two small ear handles, the kind a grandmother keeps in the cellar. It comes as three models that share one texture. *Open:* no lid, and empty inside. The game draws the vegetables in it. *Closed:* a stoneware lid with a knob sits on top, held down by a smooth stone. *Ready:* the lid leans against the side, and the crock is full to just below the rim with pale green, bubbly vegetables.
  - **Files:** `assets/pasture_pantry/models/block/fermenting_crock_open.json`, `assets/pasture_pantry/models/block/fermenting_crock_closed.json`, `assets/pasture_pantry/models/block/fermenting_crock_ready.json`, `assets/pasture_pantry/textures/block/fermenting_crock.png`
  - **Source:** `art/blockbench/fermenting_crock.bbmodel`
  - **Size:** 12 pixels wide and 14 tall: X and Z 2 to 14, Y 0 to 14. The hollow inside starts at Y 2, and the rim is at Y 12. The front faces north. The texture is 64×64.
  - **Reference:** `textures/block/decorated_pot_base.png` for fired clay. `assets/pasture_pantry/models/block/placeholder/fermenting_crock_closed.json` shows the space.
  - **Done when:** The three can be told apart from ten blocks away, and it can't be mistaken for a decorated pot or a flower pot.
  - **Notes:**

- [ ] **ART-099: From the crock**
  - **Make:** Four sprites. *Sauerkraut:* a small pile of pale, fine, glossy cabbage shreds. *Kimchi:* folded cabbage leaves covered in red chili paste, with bits of green. *Soy Sauce:* a glass bottle of nearly black, reddish brown sauce with a cork, clearly different from cooking oil and honey. *Cured Olives:* three dark, glossy olives with a sprig, darker and shinier than the fresh ones in ART-093.
  - **Files:** `assets/pasture_pantry/textures/item/sauerkraut.png`, `assets/pasture_pantry/textures/item/kimchi.png`, `assets/pasture_pantry/textures/item/soy_sauce.png`, `assets/pasture_pantry/textures/item/cured_olives.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** `textures/item/honey_bottle.png` for the bottle, and our own `assets/pasture_pantry/textures/item/cooking_oil.png`.
  - **Done when:** All four can be named at inventory size without reading the label.
  - **Notes:**

- [ ] **ART-100: Preserves**
  - **Make:** Three sprites of the same small, round glass jar with a cloth cover tied on with string. *Strawberry Jam:* deep red with bits of berry, and a red checkered cloth. *Grape Jelly:* clear, dark purple, and a purple checkered cloth. *Lemon Marmalade:* golden yellow with strips of peel, and a yellow checkered cloth.
  - **Files:** `assets/pasture_pantry/textures/item/strawberry_jam.png`, `assets/pasture_pantry/textures/item/grape_jelly.png`, `assets/pasture_pantry/textures/item/lemon_marmalade.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** `textures/item/honey_bottle.png` for how vanilla draws something thick in glass.
  - **Done when:** They look like a set and are told apart by color alone, and none looks like a potion.
  - **Notes:**

- [ ] **ART-101: Dishes from the fields**
  - **Make:** Nine sprites. *Farmhouse Chili:* a wooden bowl of thick, red-brown chili with beans and a slice of red pepper on top. *Lemon Shrimp Pasta:* a bowl of pale noodles with two pink shrimp and a lemon wedge. *Kimchi Fried Rice:* a bowl of orange-red rice with a fried egg on top. *Teriyaki Duck:* slices of dark, shiny glazed duck. *Sausage and Sauerkraut:* two browned sausages on a bed of pale sauerkraut. *Olive Focaccia:* a square of golden flatbread with dimples and dark olives. *Jam Toast:* a slice of toast with a thick layer of red jam. *Fruit Salad:* a wooden bowl with grapes, strawberries, apple, and melon. *Lemonade:* a glass bottle of pale yellow lemonade with a slice of lemon.
  - **Files:** `assets/pasture_pantry/textures/item/farmhouse_chili.png`, `assets/pasture_pantry/textures/item/lemon_shrimp_pasta.png`, `assets/pasture_pantry/textures/item/kimchi_fried_rice.png`, `assets/pasture_pantry/textures/item/teriyaki_duck.png`, `assets/pasture_pantry/textures/item/sausage_and_sauerkraut.png`, `assets/pasture_pantry/textures/item/olive_focaccia.png`, `assets/pasture_pantry/textures/item/jam_toast.png`, `assets/pasture_pantry/textures/item/fruit_salad.png`, `assets/pasture_pantry/textures/item/lemonade.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/borscht.png`, `garden_pizza.png`, and `sausage_hash.png` for the bowls and the style.
  - **Done when:** Each can be told apart at inventory size, also from the older dishes: the chili from borscht, the lemon pasta from Rabbit Ragù, the fried rice from Reef Paella, and the focaccia from Garden Pizza.
  - **Notes:**

- [ ] **ART-102: Strawberry Shortcake, and two things to bake**
  - **Make:** Three sprites. *Strawberry Shortcake:* a round biscuit cut in half, with whipped cream and strawberries in the middle and one berry on top. *Unbaked Shortcake:* a pale round of dough with pieces of strawberry pressed into it. *Unbaked Focaccia:* a pale, flat square of dough with dimples, oil, and olives, the raw version of the one in ART-101.
  - **Files:** `assets/pasture_pantry/textures/item/strawberry_shortcake.png`, `assets/pasture_pantry/textures/item/unbaked_shortcake.png`, `assets/pasture_pantry/textures/item/unbaked_focaccia.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/unbaked_pizza.png` and `unbaked_cobbler.png`.
  - **Done when:** Baked and unbaked can be told apart by color alone, and the shortcake looks like a treat.
  - **Notes:**

- [ ] **ART-103: Farmhouse Chili, placed**
  - **Make:** The dish from ART-101 as a small 3D model for plates and platters: a wooden bowl of thick, red-brown chili, with a few raised beans, chunks of meat, and a slice of red pepper.
  - **Files:** `assets/pasture_pantry/models/block/farmhouse_chili.json`, `assets/pasture_pantry/textures/block/farmhouse_chili.png`
  - **Source:** `art/blockbench/farmhouse_chili.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `reef_paella.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-104: Lemon Shrimp Pasta, placed**
  - **Make:** The dish from ART-101 as a small 3D model: a bowl with a loose heap of pale noodles, two curled pink shrimp on top, and a lemon wedge stuck in the side.
  - **Files:** `assets/pasture_pantry/models/block/lemon_shrimp_pasta.json`, `assets/pasture_pantry/textures/block/lemon_shrimp_pasta.png`
  - **Source:** `art/blockbench/lemon_shrimp_pasta.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `reef_paella.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-105: Kimchi Fried Rice, placed**
  - **Make:** The dish from ART-101 as a small 3D model: a bowl with a mound of orange-red rice and bits of kimchi, with a fried egg draped over the top.
  - **Files:** `assets/pasture_pantry/models/block/kimchi_fried_rice.json`, `assets/pasture_pantry/textures/block/kimchi_fried_rice.png`
  - **Source:** `art/blockbench/kimchi_fried_rice.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `reef_paella.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-106: Strawberry Shortcake, placed**
  - **Make:** The cake from ART-102 as a small 3D model: two round biscuit halves with cream and strawberries between them, and one berry on top. It stands on the plate without a dish of its own.
  - **Files:** `assets/pasture_pantry/models/block/strawberry_shortcake.json`, `assets/pasture_pantry/textures/block/strawberry_shortcake.png`
  - **Source:** `art/blockbench/strawberry_shortcake.bbmodel`
  - **Size:** About 9×8×9 pixels, standing on the ground in the middle of the block, like Cactus Beef Wrap from ART-019. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `reef_paella.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-107: Serving Bowl**
  - **Make:** A wide, open bowl for the middle of the table, in the same pottery and colors as the Plate from ART-012, so that they look like one set. It has a small foot and a slightly flared rim. It is empty, because the game puts the food in it.
  - **Files:** `assets/pasture_pantry/models/block/serving_bowl.json`, `assets/pasture_pantry/textures/block/serving_bowl.png`
  - **Source:** `art/blockbench/serving_bowl.bbmodel`
  - **Size:** At most 12×6×12 pixels, centered, standing on the ground. The hollow is about 10 pixels wide, and its floor is at Y 3. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/plate.json`, which it stands next to. `assets/pasture_pantry/models/block/placeholder/serving_bowl.json` shows the space.
  - **Done when:** It is clearly a bowl and clearly from the same set as the plate.
  - **Notes:**

- [ ] **ART-108: Cake Stand**
  - **Make:** A round cake stand on a slim foot, in the same pottery as the Plate from ART-012, with a gently scalloped edge. It lifts a cake above everything else on the table.
  - **Files:** `assets/pasture_pantry/models/block/cake_stand.json`, `assets/pasture_pantry/textures/block/cake_stand.png`
  - **Source:** `art/blockbench/cake_stand.bbmodel`
  - **Size:** At most 14×8×14 pixels, centered. The top is flat, at Y 8. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/plate.json`, which it stands next to. `assets/pasture_pantry/models/block/placeholder/cake_stand.json` shows the space.
  - **Done when:** It looks light and a little fancy, and a vanilla cake sits well on it.
  - **Notes:**

- [ ] **ART-109: Roasting Dish**
  - **Make:** A big, oval copper roasting dish with low sides and a handle at each end, for a whole turkey or ham. Warm, polished copper on the outside, darker and a little worn on the inside.
  - **Files:** `assets/pasture_pantry/models/block/roasting_dish.json`, `assets/pasture_pantry/textures/block/roasting_dish.png`
  - **Source:** `art/blockbench/roasting_dish.bbmodel`
  - **Size:** At most 16×4×12 pixels, centered. The floor inside is at Y 2. The handles are on the east and west sides. The texture is 64×64.
  - **Reference:** `textures/block/copper_block.png`. `assets/pasture_pantry/models/block/placeholder/roasting_dish.json` shows the space.
  - **Done when:** The Roast Turkey from ART-075 looks at home in it, and it can't be mistaken for the skillet.
  - **Notes:**

- [ ] **ART-110: Mug**
  - **Make:** A chunky, cozy mug with a handle, in the same pottery as the Plate from ART-012. It comes as two models that share one texture: *empty*, and *filled* with a warm brown drink just below the rim. The drink stands for any kind, so make it look like hot chocolate, and never like coffee.
  - **Files:** `assets/pasture_pantry/models/block/mug.json`, `assets/pasture_pantry/models/block/mug_filled.json`, `assets/pasture_pantry/textures/block/mug.png`
  - **Source:** `art/blockbench/mug.bbmodel`
  - **Size:** At most 6×7×6 pixels, centered, plus the handle, which may stick out 2 pixels to the east. The texture is 32×32.
  - **Reference:** Our own `assets/pasture_pantry/models/block/plate.json`, which it stands next to. `assets/pasture_pantry/models/block/placeholder/mug_filled.json` shows the space.
  - **Done when:** You can see whether it is full while standing at the table.
  - **Notes:**

- [ ] **ART-111: Dining Table**
  - **Make:** A sturdy farmhouse table of warm, well-used wood. Tables next to each other join into one big table, so it comes in parts: *the top*, a full block wide, whose planks continue across the edges on all four sides without a visible seam; *one leg*, which the game turns and puts only at the outer corners; and *the item*, one whole table with a top and four legs for the inventory.
  - **Files:** `assets/pasture_pantry/models/block/dining_table.json`, `assets/pasture_pantry/models/block/dining_table_leg.json`, `assets/pasture_pantry/models/block/dining_table_item.json`, `assets/pasture_pantry/textures/block/dining_table.png`
  - **Source:** `art/blockbench/dining_table.bbmodel`
  - **Size:** The top is 16×3×16, from Y 13 to 16. The leg goes at the north-east corner: X 12 to 15, Y 0 to 13, Z 1 to 4. The texture is 64×64. The planks run from west to east.
  - **Reference:** `textures/block/spruce_planks.png`, and our own `assets/pasture_pantry/models/block/kitchen_counter.json` for wood that it goes with. `assets/pasture_pantry/models/block/placeholder/dining_table_item.json` shows the space.
  - **Done when:** A table of 4×2 looks like one big table, and food on it stands out from the wood.
  - **Notes:**

- [ ] **ART-112: Chair**
  - **Make:** A simple farmhouse chair that belongs to the table from ART-111: the same wood, four legs, a seat with a soft cushion in a warm, faded red, and a back with two crossbars.
  - **Files:** `assets/pasture_pantry/models/block/chair.json`, `assets/pasture_pantry/textures/block/chair.png`
  - **Source:** `art/blockbench/chair.bbmodel`
  - **Size:** The seat is 12×2×12 pixels with its top at Y 9, where the player sits, so keep that height exactly. The back is on the south side, at Z 12 to 14, and reaches up to Y 20. The front faces north. The texture is 64×64.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/chair.json` shows the space.
  - **Done when:** It looks right next to the table from ART-111, and from behind in a row of six.
  - **Notes:**

- [ ] **ART-113: Crab Boil**
  - **Make:** A generous heap of seafood without a bowl: two orange-red crab claws, a pink shrimp, a piece of corn on the cob, half a red potato, and a lemon wedge.
  - **Files:** `assets/pasture_pantry/textures/item/crab_boil.png`
  - **Size:** 16×16, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/cooked_crab.png` and `cooked_shrimp.png`, which it must match.
  - **Done when:** Claw, corn, and lemon can each be recognized in the inventory, and it isn't mistaken for Cooked Crab.
  - **Notes:**

- [ ] **ART-114: Crab Boil, placed**
  - **Make:** The heap from ART-113 as a 3D model, spread out on a sheet of brown paper: crab claws, shrimp, corn, potatoes, and lemon wedges. It is a centerpiece, so make it the most tempting thing on the table.
  - **Files:** `assets/pasture_pantry/models/block/crab_boil.json`, `assets/pasture_pantry/textures/block/crab_boil.png`
  - **Source:** `art/blockbench/crab_boil.bbmodel`
  - **Size:** About 14×6×14 pixels, standing on the ground in the middle of the block. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/roast_turkey.json`, which is another centerpiece.
  - **Done when:** It matches its sprite, and looks good on a plate, on a serving platter, and extra large in the Roasting Dish from ART-109. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-115: Cookbook**
  - **Make:** A thick, well-used, closed cookbook: a warm red-brown leather cover with a small wooden spoon or a wheat ear on it, cream pages with a few stains, and a ribbon that sticks out at the bottom.
  - **Files:** `assets/pasture_pantry/textures/item/cookbook.png`
  - **Size:** 16×16, with a transparent background.
  - **Reference:** `textures/item/book.png` and `textures/item/enchanted_book.png` for the shape and angle.
  - **Done when:** It can't be mistaken for vanilla's book in a full inventory.
  - **Notes:**

- [ ] **ART-116: Cookbook, open on a counter**
  - **Make:** The book from ART-115 lying open: the leather cover underneath, two thick, slightly curved stacks of cream pages with hints of writing and a small drawing of a dish, and the ribbon hanging out at the front. The writing must not be readable.
  - **Files:** `assets/pasture_pantry/models/block/cookbook.json`, `assets/pasture_pantry/textures/block/cookbook.png`
  - **Source:** `art/blockbench/cookbook.bbmodel`
  - **Size:** 14×3×10 pixels at most, lying on the ground in the middle of the block, with the bottom of the pages toward the north, where the reader stands. The texture is 64×64.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/cookbook.json` shows the space.
  - **Done when:** It is clearly an open book from standing height on a Kitchen Counter, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-117: Cookbook, the pages**
  - **Make:** The background of the cookbook's screen: the open book from ART-116 seen straight from above, with a red-brown leather cover showing 4 pixels all around, two cream pages, and a soft shadow at the fold in the middle. The pages are worn at the edges, with one or two faint stains near the outer corners. Keep the middle of both pages calm and light, because small dark text and food icons are drawn on top. No words, no lines, and no boxes. Until it is accepted the game draws plain rectangles there.
  - **Files:** `assets/pasture_pantry/textures/gui/cookbook.png`
  - **Size:** The texture is 512×256. The book is in the top left corner, 300×188 pixels with its cover. Each page is 146×180, the left one from X 4 and the right one from X 150, both from Y 4. Everything else is transparent.
  - **Reference:** `textures/item/book.png` for the colors. The size and layout above are ours, so nothing in vanilla matches them exactly.
  - **Done when:** Text in `#46301F` and `#8E7656` is easy to read everywhere on both pages, apart from the outer 10 pixels.
  - **Notes:**

## Paused

The user paused all sound work on December 30, 2026, until they are at their regular workstation. Astra skips these, whatever their mark says, and changes nothing about them. The marks stay as they were, and vanilla stand-ins or drafts are used until then. New sound tasks go here too. Opus moves them back to **To do** when the user says so.

- [x] **SND-001: Skillet and grill**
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
  - **Notes:** 31 takes. Ten-trigger tests use 1.68 s beds over 1.5 s spacing. Reduced codec peaks and rechecked. Please confirm the skillet and grill contrast in game.

- [x] **SND-002: Stockpot**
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
  - **Notes:** 18 takes. Simmer lasts 2.77 s. Boil packs rapid bubbles and lid taps into 0.98 s. Checked files and levels, with in-game balance still to hear.

- [x] **SND-003: Brick oven**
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
  - **Notes:** Six fire beds with short brick reflections and a single brass bell for done. Checked a short sequence, not a full six-minute burn.

- [x] **SND-004: Counter and knife**
  - **Make:** Preparing food on a stone counter.
  - **Events:**
    - `kitchen_counter.cut`: one confident chop through something crisp, ending in a knock on the board. Players chop two to four times in a row.
    - `kitchen_counter.knead`: one push into soft dough: a low, dull press with a little stretch and no squelch. Players knead four times in a row.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/kitchen_counter/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/kitchen_counter.py`
  - **Reference:** `sounds/block/pumpkin/` and `sounds/block/honeyblock/`.
  - **Done when:** Four chops in a row sound like someone cooking, not like one recording repeated.
  - **Notes:** Five crisp board cuts and four soft presses. Checked a four-cut sequence. Please review the dough texture by ear.

- [x] **SND-005: Millstone, churn, and press**
  - **Make:** Simple wooden and stone machines worked by hand. Players hold the button, so each stroke plays up to five times a second and must blend into the next.
  - **Events:**
    - `millstone.turn`: a quarter turn: stone rolls on stone with grain crunching between. About 0.4 seconds.
    - `butter_churn.stroke`: one stroke of the plunger: a wooden knock and a thick slosh. About 0.3 seconds.
    - `cheese_press.turn`: one turn of a wooden screw: a short, dry creak that ends in a soft squeeze. About 0.4 seconds.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/millstone/`, `assets/pasture_pantry/sounds/butter_churn/`, and `assets/pasture_pantry/sounds/cheese_press/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/machines.py`
  - **Reference:** `sounds/block/grindstone/` and `sounds/block/barrel/`.
  - **Done when:** Playing one five times a second for ten seconds sounds like steady work, not like a machine gun.
  - **Notes:** Five takes per machine. Tested 50 triggers each at 200 ms spacing for overlap levels. Sustained listening comfort needs review.

- [x] **SND-006: Everyday kitchen sounds**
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
  - **Notes:** Short, lower put and higher take. Two rising wooden tones for perfect. Checked levels and lengths. Please audition over a simultaneous flip or stir.

- [x] **SND-007: Butchery**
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
  - **Notes:** Dry chain, leather, paper and wood. The cleaver uses a 107–135 Hz block resonance below the knife. Repetition levels checked, timbre needs listening review.

- [x] **SND-008: Ducks**
  - **Make:** Calm farm ducks on a pond. Several may live next to a player's kitchen, so they should be pleasant all day long: soft and low rather than loud and comical.
  - **Events:**
    - `duck.ambient`: a quiet quack or a short, contented mutter. Each duck makes one every 10 seconds or so. Make at least four, and only one of them a full quack. Under 0.8 seconds.
    - `duck.hurt`: one short, startled quack.
    - `duck.death`: a low quack that trails off. Sad, but gentle.
    - `duck.step`: a soft, flat, webbed foot on the ground. Very quiet, and played with every step.
    - `duck.lay_egg`: a small pop with a pleased mutter.
    - `duck.dabble`: the head dips under water: a small plop and a few bubbles. No big splash.
    - `duckling.ambient`: a tiny, high peep, or two. Every 10 seconds or so for each duckling, and they come in groups, so make at least four and keep them quiet.
    - `duckling.hurt`: a short, surprised peep.
    - `duckling.death`: a fading peep.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/duck/` and `assets/pasture_pantry/sounds/duckling/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/duck.py`
  - **Reference:** `sounds/mob/chicken/`.
  - **Done when:** It is obviously a duck and not a chicken with eyes closed, and six ducks at once aren't annoying. Voices are hard to make with a script, so if they don't sound alive, mark this `[!]` and say so instead of settling.
  - **Notes:** Five adult ambient takes with one full quack, four duckling calls and a separate dabble plop. Tested a six-duck overlap. Please review the short mutters in game.

- [!] **SND-009: Turkeys**
  - **Make:** A small flock of turkeys in a quiet forest. Lower and rounder than chickens or ducks.
  - **Events:**
    - `turkey.ambient`: a soft cluck or purr. Each turkey makes one every 10 seconds or so. Make at least four, none of them a gobble. Under 0.6 seconds.
    - `turkey.gobble`: the famous one: a quick, rolling, falling gobble. It plays when a tom fans its tail, so it should be proud and a little funny. 1 to 1.5 seconds. Make three.
    - `turkey.hurt`: one short, sharp cluck.
    - `turkey.death`: a low cluck that sinks and fades. Gentle.
    - `turkey.step`: a dry, light step of a clawed foot in leaves. Very quiet, and played with every step.
    - `poult.ambient`: a thin, wavering whistle of a peep. Make at least four and keep them quiet.
    - `poult.hurt`: a short, surprised peep.
    - `poult.death`: a fading peep.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/turkey/` and `assets/pasture_pantry/sounds/poult/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/turkey.py`
  - **Reference:** `sounds/mob/chicken/`.
  - **Done when:** The gobble is recognized at once with eyes closed, and the quiet sounds could go on all day. If the gobble doesn't sound alive when made with a script, mark this `[!]` and say so instead of settling.
  - **Notes:** Three measured gobble drafts are in the gallery. The falling roll still sounds mechanical after two passes. Can we get an original close recording of a tom gobbling without other birds or wind?

- [x] **SND-010: Quail**
  - **Make:** Small, shy birds in dry grass, light and clear.
  - **Events:**
    - `quail.ambient`: a soft, liquid call of two or three notes, or a tiny chuckle. Each quail makes one every 10 seconds or so, and they live in groups, so make at least four and keep them quiet. Under 0.8 seconds.
    - `quail.flush`: a sudden whir of small wings as it bursts out of the grass, which makes the player jump a little, and then fades as it gets away. Up to six play within half a second. About 0.8 seconds. Make three.
    - `quail.hurt`: a short, thin chirp.
    - `quail.death`: a chirp that falls and fades. Gentle.
    - `quail.step`: tiny feet in dry grass. Barely there, and played with every step.
    - `quail.lay_egg`: a very small pop with a content chuckle.
    - `quail_chick.ambient`: the tiniest peep in the mod. Make at least four.
    - `quail_chick.hurt`: a short, surprised peep.
    - `quail_chick.death`: a fading peep.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/quail/` and `assets/pasture_pantry/sounds/quail_chick/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/quail.py`
  - **Reference:** `sounds/mob/chicken/` and `sounds/mob/parrot/`.
  - **Done when:** Six flushes at once sound like a covey taking off and not like noise, and a farm full of quail is pleasant to stand in. If the voices don't sound alive when made with a script, mark this `[!]` and say so instead of settling.
  - **Notes:** Five adult calls, four chick calls and three wing rushes. Reduced the hiss after testing six overlapping flushes. Please check the flock outdoors.

- [!] **SND-011: Deer**
  - **Make:** Shy animals in a quiet forest. They are heard rarely, so each sound should feel like a small discovery.
  - **Events:**
    - `deer.ambient`: a soft, low, breathy bleat. Each deer makes one every 25 seconds or so. Make at least three.
    - `deer.alarm`: a sharp snort through the nose as it starts to run, which tells the player that they have been noticed. Under 0.5 seconds. Up to four play at once. Make three.
    - `deer.graze`: grass being torn and slowly chewed. It plays once at the start of a 4-second animation, so 2 to 3 seconds. Quiet.
    - `deer.hurt`: a short, startled bleat.
    - `deer.death`: a bleat that sinks and fades. Sad, but gentle.
    - `deer.step`: a light hoof on soft forest ground. Quiet, played with every step, and very fast when it runs.
    - `fawn.ambient`: a tiny, high, questioning bleat. Make at least three.
    - `fawn.hurt`: a short, surprised bleat.
    - `fawn.death`: a fading bleat.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/deer/` and `assets/pasture_pantry/sounds/fawn/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/deer.py`
  - **Reference:** `sounds/mob/goat/` and `sounds/mob/sheep/`.
  - **Done when:** It can't be mistaken for a goat or a sheep, and the snort makes the player freeze. If the voices don't sound alive when made with a script, mark this `[!]` and say so instead of settling.
  - **Notes:** The bleats still have a synthetic buzz after trying nasal resonances. Can we get clean original adult and fawn contact calls? The gallery includes drafts, hoofsteps, alarm and grazing. The vanilla sheep eat event had no local clip for comparison.

- [x] **SND-012: Crab**
  - **Make:** Small, dry, clicking sounds. A crab has no voice, so everything comes from its shell, claws, and feet. Crabs also walk under water, but the same sounds are used there.
  - **Events:**
    - `crab.ambient`: a few soft clicks and a tiny bubble. Each crab makes one every 15 seconds or so. Make at least three.
    - `crab.snap`: two or three quick, hollow snaps of the claws. It plays once at the start of the 2-second `snap` animation, so it must match when the claws close in ART-081. Make two.
    - `crab.hurt`: a sharp crack on a shell.
    - `crab.death`: a crack, and legs that go limp with a little rattle. Not gross.
    - `crab.step`: many tiny taps on sand. Very quiet, played with every step.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/crab/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/crab.py`
  - **Reference:** `sounds/mob/turtle/` and `sounds/mob/silverfish/`.
  - **Done when:** It sounds like a small, grumpy crab and not like an insect or a skeleton.
  - **Notes:** Both snap takes close at 0.42, 0.87 and 1.34 s to match ART-081. The file starts with the scuff as the crab rears. Check underwater playback and game pitch variation.

- [x] **SND-013: Crab trap**
  - **Make:** Sounds of a wooden trap in shallow water. The player stands above the water when they hear them.
  - **Events:**
    - `crab_trap.bait`: something soft goes through the net, with a small plop. Up to four in a row, so keep it short. Make two.
    - `crab_trap.catch`: a quick splash and a rattle of the frame, which tells a player nearby that something went in. It happens every few minutes, so it should be nice to notice but never startling. Make two.
    - `crab_trap.take`: the trap is lifted, water runs out, and wet things tumble into your hands. A small reward. Under 1 second.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/crab_trap/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/crab_trap.py`
  - **Reference:** `sounds/entity/bobber/` and `sounds/item/bucket/`.
  - **Done when:** You can tell with your eyes closed whether bait went in or something was caught.
  - **Notes:** Three bait plops, two splash and frame rattles, three draining takes. Reviewed the three actions in sequence. Underwater balance needs in-game review.

- [ ] **SND-014: Caring for animals**
  - **Make:** Warm, quiet barn sounds of straw, wood, and grain.
  - **Events:**
    - `trough.fill`: grain and hay poured into a wooden trough. Under 1 second. Make two.
    - `trough.eat`: an animal of any size munching something dry. Under 1 second, and heard often, so keep it quiet. Make at least three.
    - `nest_box.lay`: a soft plop into straw. Every few minutes. Make two.
    - `nest_box.take`: straw rustles as eggs are picked up, with a tiny clink. Make two.
    - `grooming_brush.use`: two or three long strokes of a stiff brush through fur. About 1 second. Make three.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/trough/`, `assets/pasture_pantry/sounds/nest_box/`, and `assets/pasture_pantry/sounds/grooming_brush/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/care.py`
  - **Reference:** `sounds/mob/sheep/` and `sounds/item/`.
  - **Done when:** They fit under the voices of the animals without covering them.
  - **Notes:**

- [ ] **SND-015: Vines, fruit trees, and the sprinkler**
  - **Make:** Light, leafy garden sounds. They sit next to `crop.pick`, which is also used for picking grapes, olives, and lemons.
  - **Events:**
    - `trellis.plant`: a seed is pressed into soil at the foot of a wooden trellis. Under 0.6 seconds. Make two.
    - `tree.cut`: garden shears snip a thin green twig, with a small rustle. Under 0.5 seconds. Make two.
    - `tree.graft`: a twig is pushed into a slit in a sapling and tied tight. Under 0.8 seconds. Make two.
    - `sprinkler.spray`: a soft, steady spray of water. It plays every 2 seconds for as long as the sprinkler runs, so it has to be exactly 2 seconds long, without a clear start or end, and very quiet. Make at least three.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/trellis/`, `assets/pasture_pantry/sounds/tree/`, and `assets/pasture_pantry/sounds/sprinkler/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/orchard.py`
  - **Reference:** `sounds/item/` and `sounds/block/`.
  - **Done when:** Cutting and grafting can be told apart with eyes closed, and both sound like something small and green.
  - **Notes:**

- [ ] **SND-016: Fermenting crock**
  - **Make:** Cool, heavy, and a little wet: stoneware in a cellar.
  - **Events:**
    - `fermenting_crock.pack`: vegetables are pressed down into a crock. A wet crunch, under 0.6 seconds. Make three.
    - `fermenting_crock.close`: the last handful, and then a stoneware lid settles into place. Under 1 second. Make two.
    - `fermenting_crock.done`: a few lazy bubbles, and the lid shifts. About 1 second. Heard once a day, and players should come to like it. Make two.
    - `fermenting_crock.take`: something wet is lifted out of a crock. Under 0.6 seconds. Make two.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/fermenting_crock/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/fermenting_crock.py`
  - **Reference:** `sounds/block/decorated_pot/`.
  - **Done when:** The lid sounds like stone and not like wood or glass, and `done` makes you want to look inside.
  - **Notes:**

- [ ] **SND-017: The feast and the cookbook**
  - **Make:** Warmth and company: a wooden table, good dishes, and friends. The first three are rewards, so they should feel related, each one a bit grander than the last.
  - **Events:**
    - `table.shared`: somebody eats at a table with a good variety on it. It plays with every such meal, so keep it small and soft: a gentle clink of dishes with a warm note. Under 1 second. Make three.
    - `table.feast`: the same at a table with a real feast. Fuller and happier, such as mugs that meet. Under 1.5 seconds. Make two.
    - `tasted.heart`: a player has tasted ten more dishes and gets a heart for good. This happens four times at most, so it may be special: a short, rising, homely tune. 1.5 to 2 seconds. Make one.
    - `cookbook.open`: a thick book is opened and a page turns. Under 0.7 seconds. Make two.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/table/`, `sounds/tasted/`, and `sounds/cookbook/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/feast.py`
  - **Reference:** `sounds/block/amethyst/`, `sounds/random/levelup.ogg`, and `sounds/item/book/`.
  - **Done when:** The three rewards clearly belong together, and `table.shared` is still pleasant the tenth time in a row.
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
- **ART-044: Cheese Wheels** `assets/pasture_pantry/models/block/fresh_cheese_wheel.json`, `assets/pasture_pantry/textures/block/fresh_cheese_wheel.png`, `assets/pasture_pantry/models/block/aged_cheese_wheel.json`, `assets/pasture_pantry/textures/block/aged_cheese_wheel.png`, `assets/pasture_pantry/textures/item/fresh_cheese_wheel.png`, `assets/pasture_pantry/textures/item/aged_cheese_wheel.png`
- **ART-045: Dairy ingredients** `assets/pasture_pantry/textures/item/butter.png`, `assets/pasture_pantry/textures/item/cheese_curds.png`, `assets/pasture_pantry/textures/item/fresh_cheese.png`, `assets/pasture_pantry/textures/item/aged_cheese.png`
- **ART-046: Flour** `assets/pasture_pantry/textures/item/flour.png`
- **ART-047: Garden Skewer** `assets/pasture_pantry/textures/item/raw_garden_skewer.png`, `assets/pasture_pantry/textures/item/garden_skewer.png`
- **ART-048: Unbaked dishes** `assets/pasture_pantry/textures/item/unbaked_cobbler.png`, `assets/pasture_pantry/textures/item/unbaked_pot_pie.png`, `assets/pasture_pantry/textures/item/unbaked_pizza.png`, `assets/pasture_pantry/textures/item/uncooked_roast.png`
- **ART-049: Harvest Pot Pie** `assets/pasture_pantry/models/block/harvest_pot_pie.json`, `assets/pasture_pantry/textures/block/harvest_pot_pie.png`, `assets/pasture_pantry/textures/item/harvest_pot_pie.png`
- **ART-050: Sunday Roast** `assets/pasture_pantry/textures/item/sunday_roast.png`, `assets/pasture_pantry/models/block/sunday_roast.json`, `assets/pasture_pantry/textures/block/sunday_roast.png`
- **ART-051: Garden Pizza** `assets/pasture_pantry/models/block/garden_pizza.json`, `assets/pasture_pantry/textures/block/garden_pizza.png`, `assets/pasture_pantry/textures/item/garden_pizza.png`
- **ART-053: Cleaver** `assets/pasture_pantry/textures/item/cleaver.png`
- **ART-054: Hanging Hook** `assets/pasture_pantry/models/block/hanging_hook.json`, `assets/pasture_pantry/textures/block/hanging_hook.png`
- **ART-055: Butcher's Block** `assets/pasture_pantry/models/block/butchers_block.json`, `assets/pasture_pantry/textures/block/butchers_block.png`
- **ART-056: Drying Rack** `assets/pasture_pantry/models/block/drying_rack.json`, `assets/pasture_pantry/textures/block/drying_rack.png`
- **ART-057: Whole carcasses** `assets/pasture_pantry/models/block/cow_carcass.json`, `assets/pasture_pantry/textures/block/cow_carcass.png`, `assets/pasture_pantry/models/block/pig_carcass.json`, `assets/pasture_pantry/textures/block/pig_carcass.png`, `assets/pasture_pantry/models/block/sheep_carcass.json`, `assets/pasture_pantry/textures/block/sheep_carcass.png`, `assets/pasture_pantry/textures/item/cow_carcass.png`, `assets/pasture_pantry/textures/item/pig_carcass.png`, `assets/pasture_pantry/textures/item/sheep_carcass.png`
- **ART-058: Sides of meat** `assets/pasture_pantry/models/block/side_of_beef.json`, `assets/pasture_pantry/textures/block/side_of_beef.png`, `assets/pasture_pantry/models/block/side_of_pork.json`, `assets/pasture_pantry/textures/block/side_of_pork.png`, `assets/pasture_pantry/models/block/side_of_lamb.json`, `assets/pasture_pantry/textures/block/side_of_lamb.png`, `assets/pasture_pantry/textures/item/side_of_beef.png`, `assets/pasture_pantry/textures/item/side_of_pork.png`, `assets/pasture_pantry/textures/item/side_of_lamb.png`
- **ART-059: Chicken and rabbit bundles** `assets/pasture_pantry/textures/item/chicken_carcass.png`, `assets/pasture_pantry/textures/item/rabbit_carcass.png`
- **ART-060: Hide, fat, and lard** `assets/pasture_pantry/textures/item/raw_hide.png`, `assets/pasture_pantry/textures/item/animal_fat.png`, `assets/pasture_pantry/textures/item/lard.png`
- **ART-061: Ribs** `assets/pasture_pantry/textures/item/raw_ribs.png`, `assets/pasture_pantry/textures/item/grilled_ribs.png`
- **ART-062: Bacon** `assets/pasture_pantry/textures/item/pork_belly.png`, `assets/pasture_pantry/textures/item/bacon.png`, `assets/pasture_pantry/textures/item/crispy_bacon.png`
- **ART-063: Ham** `assets/pasture_pantry/textures/item/raw_ham.png`, `assets/pasture_pantry/textures/item/smoked_ham.png`, `assets/pasture_pantry/textures/item/ham_slice.png`
- **ART-064: Sausages** `assets/pasture_pantry/textures/item/raw_sausage.png`, `assets/pasture_pantry/textures/item/sausage.png`, `assets/pasture_pantry/textures/item/smoked_sausage.png`
- **ART-065: Jerky** `assets/pasture_pantry/textures/item/jerky.png`
- **ART-066: Glazed Ham** `assets/pasture_pantry/models/block/glazed_ham.json`, `assets/pasture_pantry/textures/block/glazed_ham.png`, `assets/pasture_pantry/textures/item/unbaked_glazed_ham.png`, `assets/pasture_pantry/textures/item/glazed_ham.png`
- **ART-067: Bacon and Eggs** `assets/pasture_pantry/models/block/bacon_and_eggs.json`, `assets/pasture_pantry/textures/block/bacon_and_eggs.png`, `assets/pasture_pantry/textures/item/bacon_and_eggs.png`
- **ART-068: Bone Broth** `assets/pasture_pantry/models/block/bone_broth.json`, `assets/pasture_pantry/textures/block/bone_broth.png`, `assets/pasture_pantry/textures/item/bone_broth.png`
- **ART-069: Sausage Hash** `assets/pasture_pantry/textures/item/sausage_hash.png`
- **ART-071: Duck and duckling** `assets/pasture_pantry/animals/duck.geo.json`, `assets/pasture_pantry/animals/duck.animation.json`, `assets/pasture_pantry/textures/entity/duck.png`, `assets/pasture_pantry/animals/duckling.geo.json`, `assets/pasture_pantry/animals/duckling.animation.json`, `assets/pasture_pantry/textures/entity/duckling.png`
- **ART-073: Turkey and poult** `assets/pasture_pantry/animals/turkey.geo.json`, `assets/pasture_pantry/animals/turkey.animation.json`, `assets/pasture_pantry/textures/entity/turkey_tom.png`, `assets/pasture_pantry/textures/entity/turkey_hen.png`, `assets/pasture_pantry/animals/poult.geo.json`, `assets/pasture_pantry/animals/poult.animation.json`, `assets/pasture_pantry/textures/entity/poult.png`
- **ART-076: Quail and chick** `assets/pasture_pantry/animals/quail.geo.json`, `assets/pasture_pantry/animals/quail.animation.json`, `assets/pasture_pantry/textures/entity/quail.png`, `assets/pasture_pantry/animals/quail_chick.geo.json`, `assets/pasture_pantry/animals/quail_chick.animation.json`, `assets/pasture_pantry/textures/entity/quail_chick.png`
- **ART-078: Deer and fawn** `assets/pasture_pantry/animals/deer.geo.json`, `assets/pasture_pantry/animals/deer.animation.json`, `assets/pasture_pantry/textures/entity/deer.png`, `assets/pasture_pantry/animals/fawn.geo.json`, `assets/pasture_pantry/animals/fawn.animation.json`, `assets/pasture_pantry/textures/entity/fawn.png`
- **ART-081: Crab** `assets/pasture_pantry/animals/crab.geo.json`, `assets/pasture_pantry/animals/crab.animation.json`, `assets/pasture_pantry/textures/entity/crab.png`
- **ART-036: Fried Egg** `assets/pasture_pantry/textures/item/fried_egg.png`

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
