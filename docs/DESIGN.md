# Food Expanded design

## Vision

Food Expanded adds more food to Farmer's Delight. It should feel like a natural part of that mod: its ingredients, cooking pot, cutting board, and art style come first, and new systems are added only when a food needs one.

## Decided

| Decision | Choice |
| --- | --- |
| Loader | Fabric |
| Base mod | Farmer's Delight Refabricated (required) |
| Minecraft version | 26.4.1 |
| Mod ID | `food_expanded` |
| Hot drinks | No coffee anywhere in the mod: no coffee items, ingredients, names (latte, mocha, espresso), or art. Use hot chocolate instead. |
| Code, design, planning | Opus |
| Models, textures, visuals | Astra, only through the [art queue](art/QUEUE.md) |

## Open

- What comes after the first ten dishes: a theme, new crops, more drinks and baking, or feasts.

## Balance

Follow Farmer's Delight's tiers so our dishes are neither better nor worse than its own.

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

### First ten dishes

All use existing Minecraft and Farmer's Delight ingredients.

| Dish | Type | Made in | Ingredients | Effect | Art | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Reef Paella | Meal | Cooking pot | Rice, tropical fish, sea pickle, tomato, onion | Nourishment 5:00 | ART-002 | in progress |
| Rabbit Ragù | Meal | Cooking pot | Raw rabbit, raw pasta, tomato sauce, any mushroom | Nourishment 5:00 | ART-003 | in progress |
| Crimson Curry | Meal | Cooking pot | Raw chicken, crimson fungus, nether wart, rice, onion | Nourishment 3:00, Fire Resistance 0:30 | ART-004 | in progress |
| Bamboo Pork Stir-Fry | Meal | Cooking pot | Raw pork, bamboo, carrot, dried kelp | Nourishment 3:00 | ART-005 | in progress |
| Borscht | Meal | Cooking pot | Beetroot, cabbage, potato, raw mutton | Nourishment 3:00 | ART-006 | in progress |
| Cactus Beef Wrap | Snack | Crafting | Bread, cooked beef, cactus, tomato | none | ART-007 | in progress |
| Potato Pancakes (×2) | Snack | Cooking pot | 2 potatoes, egg, onion | none | ART-008 | in progress |
| Apple Berry Cobbler | Sweet | Cooking pot | Apple, any berry, wheat dough, honey bottle | Speed 0:30 | ART-009 | in progress |
| Chorus Sorbet | Sweet | Crafting | 2 chorus fruit, 2 snowballs, sugar, bowl | Slow Falling 0:10 | ART-010 | in progress |
| Pumpkin Spice Hot Chocolate | Drink | Cooking pot | Milk, pumpkin slice, cocoa beans, sugar | Haste 1:00 | ART-011 | in progress |
