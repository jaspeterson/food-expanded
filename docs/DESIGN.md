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
| Dependencies | Only Fabric API. Farmer's Delight is still required until [phase 2](PLAN.md#2-standing-on-our-own) is done. |
| Minecraft version | 26.4.1 |
| Name | Pasture & Pantry |
| Credit | The README and mod page say we were inspired by Farmer's Delight. None of its code, art, or text is used. |
| Mod ID | `pasture_pantry` |
| Food spoilage | None. |
| Placeable food | A core feature. Almost anything can go on a plate, and shared dishes can be grabbed from. |
| Hot drinks | No coffee anywhere in the mod: no coffee items, ingredients, names (latte, mocha, espresso), or art. Use hot chocolate instead. |
| Code, design, planning | Opus |
| Models, textures, visuals | Astra, only through the [art queue](art/QUEUE.md) |

## Open

- What our own meal effect does, to replace Nourishment.
- Whether new crops are found wild, traded, or both.

## Balance

These are the values in use today. They follow Farmer's Delight's tiers and will be replaced by our own in phase 2.

| Tier | Hunger / saturation modifier | Nourishment |
| --- | --- | --- |
| Involved meal | 14 / 0.75 | 3 to 5 minutes |
| Simple meal | 12 / 0.8 | 3 minutes |
| Snack | 8 to 10 / 0.8 | none |
| Sweet | 5 to 7 / 0.4 to 0.6 | none; may give a short effect |
| Drink | none | none; gives an effect |

A special effect should come from what the dish is made of, and stay short.

## Content

Every piece of content gets a row here before any code or art is started.

Status: `planned` → `in progress` → `done`. "Done" means the code works, the art is accepted, and it has been checked in game.

### Tableware

| Item | Made from | Holds | Using it with nothing to add | Art | Status |
| --- | --- | --- | --- | --- | --- |
| Plate (×3) | 3 bricks | 1 of anything | Eats the food, or picks up what isn't food | ART-012 | in progress |
| Serving Platter | Any wooden slab between 2 sticks | 4 piles of 8 | Takes one serving | ART-013 | in progress |

Sneaking with empty hands takes a whole pile. Tableware needs something under it, and drops what it holds when broken. A comparator reads how full it is.

### First ten dishes

These still use Farmer's Delight's ingredients and cooking pot. They get new recipes in phase 2.

| Dish | Type | Made in | Ingredients | Effect | Art | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Reef Paella | Meal | Cooking pot | Rice, tropical fish, sea pickle, tomato, onion | Nourishment 5:00 | ART-002, ART-014 | in progress |
| Rabbit Ragù | Meal | Cooking pot | Raw rabbit, raw pasta, tomato sauce, any mushroom | Nourishment 5:00 | ART-003, ART-015 | in progress |
| Crimson Curry | Meal | Cooking pot | Raw chicken, crimson fungus, nether wart, rice, onion | Nourishment 3:00, Fire Resistance 0:30 | ART-004, ART-016 | in progress |
| Bamboo Pork Stir-Fry | Meal | Cooking pot | Raw pork, bamboo, carrot, dried kelp | Nourishment 3:00 | ART-005, ART-017 | in progress |
| Borscht | Meal | Cooking pot | Beetroot, cabbage, potato, raw mutton | Nourishment 3:00 | ART-006, ART-018 | in progress |
| Cactus Beef Wrap | Snack | Crafting | Bread, cooked beef, cactus, tomato | none | ART-007, ART-019 | in progress |
| Potato Pancakes (×2) | Snack | Cooking pot | 2 potatoes, egg, onion | none | ART-008, ART-020 | in progress |
| Apple Berry Cobbler | Sweet | Cooking pot | Apple, any berry, wheat dough, honey bottle | Speed 0:30 | ART-009, ART-021 | in progress |
| Chorus Sorbet | Sweet | Crafting | 2 chorus fruit, 2 snowballs, sugar, glass bottle | Slow Falling 0:10 | ART-010, ART-022 | in progress |
| Pumpkin Spice Hot Chocolate | Drink | Cooking pot | Milk, pumpkin slice, cocoa beans, sugar | Haste 1:00 | ART-011, ART-023 | in progress |
