# Plan

Pasture & Pantry started as a Farmer's Delight expansion. It is now a mod of its own that needs only Fabric API, so it never has to wait for another mod to update.

## Ground rules

- **Inspired by, not copied from.** We credit Farmer's Delight as the inspiration. All code, art, text, and recipes are our own. Don't look things up in its files, or in any other food mod's.
- **Different where it counts.** If Farmer's Delight does something in a menu, ours should be something you do in the world.
- **Gets along with others.** Ingredients use the shared `c:` tags, so our tomatoes work in other mods' recipes and theirs work in ours.
- **Always playable.** Every phase ends with a build worth playing.

## Phases

### 1. The table (in progress)

Food you can set out and share.

- [x] Plate: holds one of almost anything. Food is eaten straight from it, and an empty bowl stays behind.
- [x] Serving platter: four piles of up to eight servings that anyone can take from.
- [x] Any item works right away: flat items lie down, and 3D ones stand up.
- [x] 3D placed models for our dishes.
- [ ] More tableware: bowls, mugs, a cake stand, a big roast dish.
- [ ] A dining table and chairs that connect.

### 2. Standing on our own (waiting for art)

The mod no longer uses Farmer's Delight for anything.

- [x] Crops: tomato, onion, cabbage, rice, garlic, corn. Each grows wild somewhere to be found first.
- [x] Kitchen counter and knife: put food down, then cut or knead it with a few clicks.
- [x] Stockpot: sits over a fire, takes ingredients by hand, needs a stir, and is served with a bowl. No menu.
- [x] Our own meal effect and food values.
- [x] The ten dishes, with new recipes for these tools.
- [x] Remove the dependency from the build and `fabric.mod.json`.
- [ ] Art for all of it. Only the wheat dough, pumpkin slice, and Hearty icon are left.

### 3. The hearth

Built in this order, so that each step is playable by itself. Food never burns: good timing earns a bonus, and being late only loses it.

- [ ] **Skillet.** Set it over a fire, add a little fat or oil, and put food in. Flip it when it sizzles; a well-timed flip browns it for a bonus. Potato Pancakes move here from the stockpot, along with simple fried foods such as eggs and steak. It comes first because it is the smallest, and the grill and oven can reuse its timing.
- [ ] **Grill.** Works like the skillet, for food cooked straight over the fire.
- [ ] **Brick oven.** Stack wood inside, light it, and slide food in. It browns where you can see it, and taking it out when it is golden earns a bonus. Apple Berry Cobbler moves here from the stockpot, joined by the first breads, pies, and roasts.
- [ ] **Millstone.** Grinds wheat into flour, turned by hand or by an animal.
- [ ] **Flour for dough.** Wheat Dough is made from flour instead of wheat, and the recipe for bread changes too. Both wait for the millstone, so that dough can always be made.
- [ ] **Dairy.** A butter churn, then a cheese press and an aging shelf. Butter becomes the best fat for the skillet.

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

- [ ] Crops whose harvest becomes 3D as it ripens. The details are in the [design doc](DESIGN.md#3d-crops-planned).
- [ ] More crops: chili peppers, soybeans, grapes, strawberries.
- [ ] Olive and lemon trees, and grafting.
- [ ] Crop rotation, trellises, sprinklers, greenhouses, scarecrows.
- [ ] Fermenting crock and preserves.

### 7. The feast

- [ ] A bonus for everyone at the table that grows with the variety on it.
- [ ] Centerpiece feasts, and rewards for a varied diet.
- [ ] A cookbook: an item that shows every dish, its ingredients, where it is made, and what it is served in. It can also sit open on a counter. It waits until the core mechanics are built; until then, recipes are in the [design doc](DESIGN.md#content).
- [ ] The first public release.
