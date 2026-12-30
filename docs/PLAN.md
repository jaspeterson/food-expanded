# Plan

Pasture & Pantry started as a Farmer's Delight expansion. It is becoming a mod of its own that needs only Fabric API, so it never has to wait for another mod to update.

## Ground rules

- **Inspired by, not copied from.** We credit Farmer's Delight as the inspiration. All code, art, text, and recipes are our own. Don't look things up in its files, or in any other food mod's.
- **Different where it counts.** If Farmer's Delight does something in a menu, ours should be something you do in the world.
- **Gets along with others.** Ingredients use the shared `c:` tags, so our tomatoes work in other mods' recipes and theirs work in ours.
- **Always playable.** Every phase ends with a build worth playing.

## What still depends on Farmer's Delight

| Used today | Replaced by | Phase |
| --- | --- | --- |
| Cooking pot | Our stockpot | 2 |
| Rice, tomato, onion, cabbage | Our own crops | 2 |
| Wheat dough, raw pasta, tomato sauce, pumpkin slice, milk bottle | Made by hand on our kitchen counter, or at the stockpot | 2 |
| Nourishment effect and the food value tiers | Our own meal effect and balance | 2 |
| `ConsumableItem` (returns bowls, shows effects) | A small item class of our own | 2 |
| Item tags such as `farmersdelight:meals` | `c:` tags and our own | 2 |

New code must not add to this table. Until phase 2 is done, the mod still needs Farmer's Delight to run.

## Phases

### 1. The table (in progress)

Food you can set out and share.

- [x] Plate: holds one of almost anything. Food is eaten straight from it, and an empty bowl stays behind.
- [x] Serving platter: four piles of up to eight servings that anyone can take from.
- [x] Any item works right away: flat items lie down, and 3D ones stand up.
- [ ] 3D placed models for our dishes. Reef Paella is done and set the style; nine are in the art queue.
- [ ] More tableware: bowls, mugs, a cake stand, a big roast dish.
- [ ] A dining table and chairs that connect.

### 2. Standing on our own

Everything in the table above, then the Farmer's Delight requirement goes away.

- [ ] Crops: tomato, onion, cabbage, rice, garlic, corn. Each has a wild version to find first.
- [ ] Kitchen counter and knife: put food down, then chop, slice, or knead it with a few clicks.
- [ ] Stockpot: sits over a fire, takes ingredients by hand, needs a stir, and is served with a bowl. No menu.
- [ ] Our own meal effect and food values.
- [ ] The ten dishes, with new recipes for these tools.
- [ ] Remove the dependency from the build and `fabric.mod.json`.

### 3. The hearth

- [ ] Brick oven: stack wood, light it, slide food in, and take it out when it browns. A golden bake earns a bonus.
- [ ] Skillet and grill: flip food when it sizzles.
- [ ] Millstone, turned by hand or by an animal. Butter churn. Cheese press and aging shelf.
- [ ] Bread, pies, roasts, butter, and cheese.

### 4. Butchery

- [ ] A cleaver gives a carcass instead of the usual drops. Kills without one don't change.
- [ ] Hanging hook and butcher's block: each cut is made with the right knife. Never gory.
- [ ] Cuts, fat, bones, and hides, with a use for each.
- [ ] Smoker and drying rack: ham, bacon, sausage, jerky.

### 5. The pasture

- [ ] One new animal first, to learn how models, animation, and behavior work: a duck.
- [ ] Then turkeys, deer, and quail, with crabs and shrimp caught in traps.
- [ ] Troughs, nests, and better ways to care for animals.

### 6. The fields

- [ ] More crops: chili peppers, soybeans, grapes, strawberries.
- [ ] Olive and lemon trees, and grafting.
- [ ] Crop rotation, trellises, sprinklers, greenhouses, scarecrows.
- [ ] Fermenting crock and preserves.

### 7. The feast

- [ ] A bonus for everyone at the table that grows with the variety on it.
- [ ] Centerpiece feasts, and rewards for a varied diet.
- [ ] A guide in game, then the first public release.
