# Pasture & Pantry design

## Vision

A cozy farming and cooking mod that follows food the whole way: raising animals and growing crops, preparing ingredients, cooking them, and setting a table full of food. It is its own mod, inspired by Farmer's Delight. The order we build it in is in the [plan](PLAN.md).

- **Hands-on:** farming, preparing, and cooking are things the player does in the world, not items dropped into a slot to wait on.
- **Cozy:** steps are short and satisfying. Doing well earns a bonus, and a mistake never destroys the food.
- **Made to be shown off:** food can be placed, shared, and laid out as a feast.

## Decided

| Decision | Choice |
| --- | --- |
| Loader | Fabric |
| Dependencies | Only Fabric API. |
| Minecraft version | 26.4.1 |
| Name | Pasture & Pantry |
| Credit | The README and mod page say we were inspired by Farmer's Delight. None of its code, art, or text is used. |
| Mod ID | `pasture_pantry` |
| Food spoilage | None. |
| Meal effect | Hearty: two extra hearts while it lasts. A higher level adds two more, which is saved for shared feasts in phase 7. |
| New crops | Found wild first, then farmed. |
| Crop models | Flat for now. The part you harvest will become 3D as it ripens; see [3D crops](#3d-crops-planned). |
| Burning food | Never happens. Overcooked food is plain and has no bonus. |
| Flour | Required for dough. It is ground in a millstone. |
| Bread | Baked from dough in a brick oven, on a campfire or grill, or in a furnace or smoker. |
| Placeable food | A core feature. Almost anything can go on a plate, and shared dishes can be grabbed from. |
| Hot drinks | No coffee anywhere in the mod: no coffee items, ingredients, names (latte, mocha, espresso), or art. Use hot chocolate instead. |
| Code, design, planning | Opus |
| Models, textures, visuals | Astra, only through the [art queue](art/QUEUE.md) |

## Open

- Whether bread can still be crafted from three wheat. Right now it can't: baking dough replaces vanilla's recipe completely.

## Balance

| Tier | Hunger / saturation modifier | Effect |
| --- | --- | --- |
| Involved meal | 14 / 0.7 | Hearty, 4 to 5 minutes |
| Simple meal | 12 / 0.7 | Hearty, 3 minutes |
| Snack | 6 to 10 / 0.6 to 0.7 | none |
| Sweet | 5 to 7 / 0.4 to 0.5 | none, or a short special effect |
| Drink | none | a special effect |
| Raw produce | 1 to 3 / 0.3 | none |

A special effect should come from what the dish is made of, and stay short.

A stockpot makes two or more servings at once, so cooking for a group is worth it.

## How the kitchen works

**Kitchen counter.** Use food on it to put the whole stack down. Then use a knife to cut, or empty hands to knead, a few times for each piece. The result pops out on top. Sneak with empty hands to take the food back. Only food that can be prepared goes on it, so plates and other blocks can still be placed on top.

**Stockpot.** Put it above a campfire, fire, magma block, or lava.

1. Use ingredients on it one at a time, in any order. It only takes ones that lead to a dish along with what is already inside.
2. It starts simmering when a recipe is complete. After 10 seconds it boils hard and waits for a stir with an empty hand. Stirring within 5 seconds earns one extra serving. Being late costs nothing else.
3. After 10 more seconds it is ready. Use a bowl or bottle on it to take each serving. Buckets and bottles that went in come back.

Sneaking with empty hands takes back the last ingredient until it has been stirred. An empty hand at any other time says what the pot needs. A comparator reads how many servings are left.

**Skillet.** It goes over the same fires as the stockpot.

1. If you like, grease it with cooking oil. One bottle lasts for four rounds of cooking, and the bottle comes back. Butter works too, and lasts for eight.
2. Add food one piece at a time. Simple foods, such as steak, fry up to four at once. Adding or taking back a piece starts that side over.
3. After 8 seconds it spits and steams, and waits to be flipped with a click. Flipping within 4 seconds in a greased pan makes the food golden brown: 2 more hunger and a quarter more saturation. A late flip or a dry pan gives plain food.
4. After 8 more seconds it is ready. Click to take it all.

Flipping and taking food work with anything in hand except oil and butter. Sneaking with empty hands takes back the last piece until the flip. A comparator reads 7 when it is time to flip and 15 when the food is ready.

**Grill.** It goes over the same fires, and cooks anything a campfire can, including food from other mods. It holds four pieces, and each is on its own: click a spot to put food there, click the piece to flip it, and click again to take it. A side takes a quarter of the campfire's time, which is 7.5 seconds for most food. Flipping within 4 seconds makes it Flame-Grilled, worth the same as golden brown. It needs no oil.

**Brick oven.** It has its own fire.

1. Use up to three logs on it, then light them with flint and steel or a fire charge. Each log burns for 2 minutes.
2. Use food on it to slide it in. It holds four pieces, and each takes 20 seconds.
3. The oven sparkles when something is golden. Taking it out within 6 seconds makes it golden brown. After that it is plain, but never burns.

One click takes out everything that is done. Sneaking takes back food that isn't. If the fire goes out, baking waits. A comparator reads 15 when something is done, and otherwise how much wood is left.

**Millstone.** Use grain on it, then turn it with an empty hand; holding the button keeps going. Four turns grind one piece. When there is nothing left to grind, a click takes the flour.

An adult animal can do the work. Lead it to the millstone and click, as with a fence. It walks in circles while there is something to grind, and each quarter turn grinds a whole piece. It needs about two blocks of clear, flat ground all around. Sneaking with empty hands takes the flour, then the grain, and then the animal's lead.

**Butter churn and cheese press.** These work like the millstone. A bucket of milk takes 16 strokes, and four curds take 4 turns of the screw.

Hoppers fill all three from above and empty them from below. A comparator reads how much is finished.

**Aging shelf.** Holds four wheels of cheese, and can be stacked. A fresh wheel is aged after one day, even while nobody is near.

## Content

Every piece of content gets a row here before any code or art is started.

Status: `planned` → `in progress` → `done`. "Done" means the code works, the art is accepted, and it has been checked in game.

### Tableware

| Item | Made from | Holds | Using it with nothing to add | Art | Status |
| --- | --- | --- | --- | --- | --- |
| Plate (×3) | 3 bricks | 1 of anything | Eats the food, or picks up what isn't food | ART-012 | done |
| Serving Platter | Any wooden slab between 2 sticks | 4 piles of 8 | Takes one serving | ART-013 | done |

Sneaking with empty hands takes a whole pile. Tableware needs something under it, and drops what it holds when broken. A comparator reads how full it is.

### Kitchen

| Item | Made from | Use | Art | Status |
| --- | --- | --- | --- | --- |
| Kitchen Counter (×2) | 2 smooth stone slabs over 2 planks | Preparing food | ART-024 | done |
| Kitchen Knife | Iron ingot and stick, placed diagonally | Cutting. Wears by one for each finished piece. Other mods' knives work too. | ART-026 | done |
| Stockpot | 4 iron ingots and 2 sticks | Cooking meals | ART-025 | done |
| Skillet | 4 iron ingots and a stick | Frying | ART-035 | in progress |
| Grill | 3 iron bars over 2 iron ingots | Grilling | ART-038 | in progress |
| Brick Oven | 8 bricks around a campfire | Baking | ART-039 | in progress |
| Millstone | Stick over 3 stone over 3 cobblestone | Grinding | ART-040 | in progress |
| Butter Churn | Stick and 5 planks | Churning | ART-041 | in progress |
| Cheese Press | Iron ingot and 7 planks | Pressing | ART-042 | in progress |
| Aging Shelf | 2 sticks over 3 wooden slabs | Aging | ART-043 | in progress |

### Crops

| Crop | Planted with | Grows on | Found wild in | Special | Art | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Tomato | Seeds | Farmland | Savannas, jungles | Picked by hand, and the plant keeps growing | ART-028 | done |
| Onion | Onion | Farmland | Plains, meadows | | ART-029 | done |
| Cabbage | Seeds | Farmland | Taigas, windswept hills | | ART-030 | done |
| Garlic | Garlic | Farmland | Forests | | ART-031 | done |
| Corn | Kernels | Farmland | Plains, savannas | Two blocks tall | ART-032 | done |
| Rice | Rice | Dirt or mud under one block of still water | Swamps, rivers | Two blocks tall, needs no farmland | ART-033 | done |

#### 3D crops (planned)

Decided, but not started. The flat crop art is finished and stays in use until then. Don't queue any of this for Astra until the user says to begin.

- **Leaves and stems** stay on flat crossed planes, as they are now.
- **The harvest** becomes solid as it ripens, in the third and fourth stages:

| Crop | What becomes 3D |
| --- | --- |
| Tomato | Round fruit hanging on the staked vine |
| Onion, garlic | Bulbs pushing up out of the soil |
| Cabbage | A solid head that swells inside open leaves |
| Corn | Chunky ears on the stalk |
| Rice | Drooping, heavy heads of grain |

- **Sprouts**, the first two stages, stay flat.
- **Limits:** at most 6 cubes for each plant, counting both halves of corn and rice, and no faces that can't be seen.
- **Tomatoes go first, as a test.** Compare the frame rate of a big ripe field with the same size field of vanilla carrots before drawing the rest. By estimate, a ripe plant goes from 8 faces to about 40. If that is noticeably slower, simplify the models first.
- **Code:** the blockstates already name one model for each stage, such as `models/block/tomatoes_stage3.json`. Those files are ours for now and only put a texture on a vanilla shape. Astra's models would replace them.

### Prepared ingredients

| Item | Made in | From | Art | Status |
| --- | --- | --- | --- | --- |
| Flour | Millstone | Wheat | ART-046 | in progress |
| Sugar (×2) | Millstone | Sugar cane | vanilla | done |
| Bone Meal (×4) | Millstone | Bone | vanilla | done |
| Wheat Dough | Counter, by hand | 2 flour | ART-034 | in progress |
| Raw Pasta (×2) | Counter, knife | Dough | ART-034 | done |
| Pumpkin Slice (×4) | Counter, knife | Pumpkin | ART-034 | in progress |
| Corn Kernels (×2) | Counter, knife | Corn | ART-032 | done |
| Melon Slice (×9) | Counter, knife | Melon | vanilla | done |
| Roasted Corn | Campfire, smoker, or furnace | Corn | ART-032 | done |
| Cooking Oil (×3) | Stockpot, glass bottle | 2 sunflowers | ART-037 | in progress |
| Raw Garden Skewer (×2) | Crafting | Any raw meat, onion, tomato, 2 sticks | ART-047 | in progress |
| Unbaked Cobbler (×2) | Crafting | Apple, any berry, dough, honey bottle, 2 bowls | ART-048 | in progress |
| Unbaked Pot Pie (×2) | Crafting | Dough, raw chicken, carrot, potato, onion | ART-048 | in progress |
| Unbaked Pizza (×2) | Crafting | Dough, tomato, any cheese, garlic | ART-048 | in progress |
| Uncooked Roast (×2) | Crafting | Raw mutton, potato, carrot, onion, any cooking fat, 2 bowls | ART-048 | in progress |

### Dairy

| Item | Made in | From | Hunger / saturation modifier | Art | Status |
| --- | --- | --- | --- | --- | --- |
| Butter (×2) | Butter churn | Milk bucket | not eaten | ART-045 | in progress |
| Cheese Curds (×4) | Stockpot | 2 milk buckets | 2 / 0.3 | ART-045 | in progress |
| Fresh Cheese Wheel | Cheese press | 4 curds | not eaten | ART-044 | in progress |
| Aged Cheese Wheel | Aging shelf | Fresh wheel | not eaten | ART-044 | in progress |
| Fresh Cheese (×4) | Counter, knife | Fresh wheel | 3 / 0.6 | ART-045 | in progress |
| Aged Cheese (×4) | Counter, knife | Aged wheel | 5 / 0.8 | ART-045 | in progress |

There is no tomato sauce or milk bottle. Tomatoes and milk buckets go straight into the pot.

### Simple fried foods

Each is one ingredient, fried in the skillet.

| Food | From | Hunger / saturation modifier | Art | Status |
| --- | --- | --- | --- | --- |
| Fried Egg | Any egg | 5 / 0.6 | ART-036 | in progress |
| Cooked beef, pork, mutton, chicken, rabbit, cod, salmon | The raw kind | Vanilla's | vanilla | done |

### First ten dishes

Stockpot servings don't count the extra one for a well-timed stir.

| Dish | Type | Made in | Ingredients | Effect | Art | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Reef Paella (×2) | Meal | Stockpot | Rice, tropical fish, sea pickle, tomato, onion | Hearty 5:00 | ART-002, ART-014 | done |
| Rabbit Ragù (×2) | Meal | Stockpot | Raw rabbit, raw pasta, 2 tomatoes, garlic, any mushroom | Hearty 5:00 | ART-003, ART-015 | done |
| Crimson Curry (×2) | Meal | Stockpot | Raw chicken, crimson fungus, nether wart, rice, onion | Hearty 4:00, Fire Resistance 0:30 | ART-004, ART-016 | done |
| Bamboo Pork Stir-Fry (×2) | Meal | Stockpot | Raw pork, bamboo, carrot, dried kelp, garlic | Hearty 3:00 | ART-005, ART-017 | done |
| Borscht (×2) | Meal | Stockpot | Beetroot, cabbage, potato, raw mutton | Hearty 3:00 | ART-006, ART-018 | done |
| Cactus Beef Wrap | Snack | Crafting | Bread, cooked beef, cactus, tomato | none | ART-007, ART-019 | done |
| Potato Pancakes (×4) | Snack | Skillet | 2 potatoes, egg, onion | none | ART-008, ART-020 | done |
| Apple Berry Cobbler | Sweet | Brick oven | Unbaked Cobbler | Speed 0:30 | ART-009, ART-021 | done |
| Chorus Sorbet | Sweet | Crafting | 2 chorus fruit, 2 snowballs, sugar, glass bottle | Slow Falling 0:10 | ART-010, ART-022 | done |
| Pumpkin Spice Hot Chocolate (×3) | Drink | Stockpot, glass bottle | Milk bucket, pumpkin slice, cocoa beans, sugar | Haste 1:00 | ART-011, ART-023 | done |

### Hearth dishes

| Dish | Type | Made in | Ingredients | Hunger / saturation modifier | Effect | Art | Status |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Garden Skewer | Snack | Grill or campfire | Raw Garden Skewer | 8 / 0.7 | none | ART-047 | in progress |
| Grilled Cheese (×2) | Snack | Skillet | 2 bread, any cheese | 8 / 0.7 | none | ART-052 | in progress |
| Garden Pizza | Snack | Brick oven | Unbaked Pizza | 9 / 0.7 | none | ART-051 | in progress |
| Harvest Pot Pie | Meal | Brick oven | Unbaked Pot Pie | 12 / 0.7 | Hearty 3:00 | ART-049 | in progress |
| Sunday Roast | Meal | Brick oven | Uncooked Roast | 14 / 0.7 | Hearty 5:00 | ART-050 | in progress |
| Bread | Snack | Anything that bakes or grills | Wheat Dough | Vanilla's | none | vanilla | done |
| Baked Potato | Snack | Brick oven, or as in vanilla | Potato | Vanilla's | none | vanilla | done |
