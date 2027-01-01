# Pasture & Pantry

A cozy farming and cooking mod for Minecraft Fabric. Raise it, grow it, prepare it by hand, and set a table full of food.

It is in early development. The [plan](docs/PLAN.md) shows what is done and what comes next.

It requires Minecraft 26.4.1 and Fabric API.

## Getting started

1. Look for wild crops: onions and corn in plains, garlic in forests, tomatoes in savannas and jungles, cabbages in taigas, and rice in swamps and rivers.
2. Make a kitchen counter and a kitchen knife. Put food on the counter, then use the knife to cut it or your empty hands to knead it.
3. Set a stockpot over a campfire and add ingredients one at a time. Stir with an empty hand when it boils hard, and serve it with a bowl.
4. Grind wheat into flour in a millstone. Turn it yourself, or tie an animal to it with a lead. Knead the flour into dough, then bake it into bread. Wheat can't be crafted straight into bread any more.
5. Fry eggs, meat, and potato pancakes in a skillet over a campfire. Grease it with cooking oil and flip the food as soon as it sizzles hard, and it turns golden brown.
6. Grill over a campfire, or bake in a brick oven with logs and flint and steel. Take food out of the oven while it sparkles.
7. Churn milk into butter. For cheese, cook milk into curds, press them, and age the wheel on a shelf.
8. Hang a carcass on a hook, skin it with a knife, and cut it up on a butcher's block. Dry or smoke the meat on a rack.
9. Keep ducks, turkeys, and quail, and give them a trough and nest boxes. Hunt deer, and set crab traps in the water.
10. Change what you plant on a field each time for a bonus. Grow grapes on trellises, and graft olive, lemon, apple, and cherry trees.
11. Ferment vegetables in a crock, and cook fruit into preserves.
12. Put your food on plates and serving dishes, and eat at the table. The more different foods are out, the longer everyone stays Hearty. Eating many different dishes makes you Wholesome, which gives extra hearts for a while.

Craft a cookbook from a book and any crop. It shows every food in the mod, but how to make each one is for you to find out. Once you have made something, the book tells you how you did it.

All the food is in [Foods and recipes](docs/RECIPES.md), and the recipes for tools and cookware are in the [design doc](docs/DESIGN.md#kitchen).

## Inspiration

Pasture & Pantry is inspired by [Farmer's Delight](https://modrinth.com/mod/farmers-delight) by vectorwing. It is a separate project, is not affiliated with Farmer's Delight, and does not include its code or art.

## Building

You need JDK 25 or newer.

```sh
./gradlew build
```

The mod jar is written to `build/libs/`. Run `make` to see shortcuts for common tasks, such as `make gallery` to see all the art and hear the sounds.

## Project docs

- [Plan](docs/PLAN.md)
- [Foods and recipes](docs/RECIPES.md)
- [Design and content list](docs/DESIGN.md)
- [Art and sound queue](docs/art/QUEUE.md) and [style guide](docs/art/STYLE.md)
