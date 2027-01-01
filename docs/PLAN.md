# Plan

Pasture & Pantry started as a Farmer's Delight expansion. It is now a mod of its own that needs only Fabric API, so it never has to wait for another mod to update.

## Ground rules

- **Inspired by, not copied from.** We credit Farmer's Delight as the inspiration. All code, art, text, and recipes are our own. Don't look things up in its files, or in any other food mod's.
- **Different where it counts.** If Farmer's Delight does something in a menu, ours should be something you do in the world.
- **Gets along with others.** Ingredients use the shared `c:` tags, so our tomatoes work in other mods' recipes and theirs work in ours.
- **Always playable.** Every phase ends with a build worth playing.

## Phases

### 1. The table (done)

Food you can set out and share.

- [x] Plate: holds one of almost anything. Food is eaten straight from it, and an empty bowl stays behind.
- [x] Serving platter: four piles of up to eight servings that anyone can take from.
- [x] Any item works right away: flat items lie down, and 3D ones stand up.
- [x] 3D placed models for our dishes.
- [x] More tableware: a serving bowl, mugs, a cake stand, a big roasting dish.
- [x] A dining table that connects, and chairs to sit in.
- [x] Art for the new pieces.

### 2. Standing on our own (done)

The mod no longer uses Farmer's Delight for anything.

- [x] Crops: tomato, onion, cabbage, rice, garlic, corn. Each grows wild somewhere to be found first.
- [x] Kitchen counter and knife: put food down, then cut or knead it with a few clicks.
- [x] Stockpot: sits over a fire, takes ingredients by hand, needs a stir, and is served with a bowl. No menu.
- [x] Our own meal effect and food values.
- [x] The ten dishes, with new recipes for these tools.
- [x] Remove the dependency from the build and `fabric.mod.json`.
- [x] Art for all of it.

### 3. The hearth (waiting for sounds and a little art)

Food never burns: good timing earns a bonus, and being late only loses it.

- [x] **Skillet.** Set it over a fire and fry up to four pieces of food. Flip it when it sizzles hard; a well-timed flip in a greased pan browns it for a bonus. Potato Pancakes moved here from the stockpot, along with eggs, meat, and fish.
- [x] **Grill.** Anything that cooks on a campfire, four pieces at a time, each with its own flip.
- [x] **Brick oven.** Stack logs inside, light them, and slide food in. Taking it out while it sparkles earns a bonus. Apple Berry Cobbler moved here from the stockpot, joined by bread, a pot pie, a pizza, and a roast.
- [x] **Millstone.** Grinds wheat into flour, turned by hand or by an animal on a lead.
- [x] **Flour for dough.** Wheat Dough is made from flour, and bread is baked from dough.
- [x] **Dairy.** A butter churn, a cheese press, and an aging shelf. Butter is the best fat for the skillet.
- [x] Art for all of it.
- [x] Fixes from the user's review of the issues: a churn that holds four buckets and shows its contents, an arm on the millstone for animals, smoke colored by the fat, and food that ages through slept nights.
- [ ] Art for the millstone's arm, the milk and butter on the churn, Cooked Rice, and a new cobbler sprite (ART-141 to ART-144).
- [ ] Our own sounds for everything built so far. Vanilla sounds stand in until then.

### 4. Butchery (waiting for sounds and art for more carcasses)

- [x] **Cleaver.** Gives a carcass instead of the usual drops. Kills without one don't change.
- [x] **Hanging hook and butcher's block.** A knife takes off the hide, and a cleaver makes the cuts. Never gory.
- [x] **A use for everything.** Ribs for the grill, fat for lard and sausages, bones for broth, and hides for leather.
- [x] **Drying rack.** Dries jerky and hides anywhere, and smokes ham, bacon, and sausages over a campfire.
- [x] **Dishes.** Grilled Ribs, Bacon and Eggs, Sausage Hash, Bone Broth, and a Glazed Ham to share.
- [x] Art for all of it.
- [ ] Sounds for all of it.
- [x] **A carcass for every kind of animal.** Warm and cold cows, pigs, and chickens, mooshrooms, sheep in every color, and all the rabbits. See [the list](DESIGN.md#more-carcasses).
- [ ] Art for these carcasses, which have stand-ins until then.

### 5. The pasture (waiting for sounds)

- [x] One new animal first, to learn how models, animation, and behavior work: a duck.
- [x] Art for the animals and their gear.
- [ ] Sounds for them.
- [x] Turkeys, in flocks with toms that show off, and a Roast Turkey to share.
- [x] Quail, which burst into the air when startled, until they are fed.
- [x] Deer, which run from anyone who isn't sneaking.
- [x] Crabs and shrimp, caught in traps. Crabs also walk along beaches.
- [x] Troughs, nest boxes, and a grooming brush to care for animals.

### 6. The fields (waiting for sounds and 3D crops)

- [ ] Crops whose harvest becomes 3D as it ripens. Tomatoes are done, and the others are queued for Astra. The details are in the [design doc](DESIGN.md#3d-crops-planned).
- [x] More crops: chili peppers, soybeans, grapes, strawberries.
- [x] Olive, lemon, apple, and sweet cherry trees, and grafting. They are small, and their fruit hangs below the leaves.
- [ ] Art for the hanging fruit, the trunks, and the two new trees.
- [x] Crop rotation, trellises, sprinklers, greenhouses, scarecrows.
- [x] Fermenting crock and preserves, and dishes that use the new crops.
- [x] Art for all of it.
- [ ] Sounds for all of it.

### 7. The feast (waiting for sounds and a little art)

- [x] A bonus for everyone at the table that grows with the variety on it.
- [x] Centerpiece feasts, and rewards for a varied diet.
- [x] Extra hearts that fit in one row.
- [ ] Art for the Wholesome effect and the extra hearts.
- [x] A cookbook: an item that shows every dish, its ingredients, where it is made, and what it is served in. It can also sit open on a counter.
- [x] Recipes are found out by making them: the cookbook shows every food, but only says how to make those that its reader has made before.
- [x] Six more dishes, which use aged cheese, quail eggs, and venison.
- [ ] Art for these dishes (ART-145 to ART-149).
- [x] Art for all of it.
- [ ] Sounds for all of it.
- [ ] The first public release. The [changelog](../CHANGELOG.md) and README are ready. It waits for the sounds of every phase, a full test run, and the user's go-ahead.
