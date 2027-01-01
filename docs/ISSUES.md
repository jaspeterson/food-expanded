# Issues

Anything that doesn't work as it should, feels clunky, looks out of place, or hasn't been tested. Opus adds to this while working. Nothing here gets fixed until the user picks it.

Numbers are never reused. When something is settled, move it to [Settled](#settled) with a few words on what was decided.

## Doesn't work as it should

| # | What happens | Possible fix |
| --- | --- | --- |
| 1 | Putting the egg in first for Potato Pancakes starts frying it as a Fried Egg. Raw duck does the same in Teriyaki Duck, and sausages in Sausage and Sauerkraut. If the other ingredients take more than 8 seconds, the next click flips the egg instead of adding food, and the pancakes can't be finished. | Let food that still leads to another recipe go in until the flip. |
| 2 | Breaking a brick oven while the bread is golden drops plain bread. | Apply the bonus to what drops. |
| 3 | Clicking a full grill with more food does nothing and doesn't say why. The oven says there is no room. | Add a message. |
| 4 | The grill says "A perfect flip!" even for things that can't get the bonus because they aren't eaten. This could only come up with another mod's campfire recipe. | Only say so for food. |
| 33 | Looting and Fire Aspect on a cleaver do nothing for carcasses. There is always one, and it is always raw. | Let Looting add an extra cut when it is chopped. |

## Clunky

| # | What happens | Possible fix |
| --- | --- | --- |
| 64 | The cookbook doesn't say where wild crops grow, which animals give what, or how to make the tools and cookware. | Pages for crops, animals, and tools. |
| 65 | The cookbook has no search. It shows 36 foods at a time, so finding one means turning pages and reading tooltips. | A search box, or tabs for meals, snacks, sweets, and ingredients. |
| 6 | Adding another steak to a skillet starts that side over for all of them. | Keep the progress, or let each piece cook separately as on the grill. |
| 7 | A lit oven keeps burning wood when it is empty, for up to 6 minutes, and can't be put out. | Put it out with a shovel or water bucket, as with a campfire. |
| 8 | When food in the oven stops sparkling, the steam looks the same as while baking. Only the food's own look says it is done. | Give finished food its own sign. |
| 9 | You can't tell whether there is milk or butter in the churn by looking at it. | Show it in the model, or say so on a click. |
| 10 | The aging shelf doesn't show how far along the cheese is, and doesn't explain why it refuses other food. | Say the time left on a click, and add a message. |
| 11 | Cheese ages by time played, so sleeping through the night doesn't speed it up. "One day" really means 20 minutes. | Count nights that were slept through, or leave it. |
| 12 | To get an animal's lead back from the millstone by hand, you have to empty the millstone first. | Untie on a different click, or show a message. |
| 13 | Milk buckets don't stack, and the churn takes one at a time, so making a lot of butter or cheese is slow. | Let the churn hold several buckets. |
| 14 | Hoppers work with the millstone, churn, and press, but not with the stockpot, skillet, grill, oven, or shelf. | Decide whether cooking should be automatic at all. |
| 15 | Golden Brown and Flame-Grilled food doesn't stack with plain food, which can fill up an inventory. | Accept it, or make the bonus an effect given when the food is taken. |
| 16 | Cheese curds come out of the stockpot one click at a time. | Take them all at once when no bowl is needed. |
| 34 | Ham, bacon, and sausages only smoke while somebody is near enough to keep the area loaded, but cheese ages without that. | Make the rack remember the time, like the aging shelf. |
| 35 | A plain click on a drying rack takes the nearest finished piece, which may not be the one you aimed at. The grill does the same. | Only take the piece aimed at. |

## Looks out of place

| # | What happens | Possible fix |
| --- | --- | --- |
| 17 | Campfire smoke drifts up through skillets and grills, and partly hides the food. | Stop the smoke when there is cookware above the fire. |
| 18 | The lead comes out of the middle of the millstone, and its knot is hidden inside the stone. | Draw the knot on the outside, or design the model around it. |
| 19 | Nether brick fences probably connect to a millstone, because it counts as a fence so that leads can be tied to it. Not checked in game. | Tie leads in our own code instead. |
| 20 | The inventory picture of Apple Berry Cobbler has no ice cream, but the placed one was redesigned. | Ask Astra for a matching sprite. |
| 72 | Six of Astra's leaf textures for olives and lemons, with painted blossoms and fruit, are no longer used. | Delete them once the hanging fruit is approved. |
| 76 | Until ART-134 is done, extra hearts are as golden as those from a golden apple, and the frame for a lost extra heart can't be seen. | Solved by the art. |
| 78 | Until ART-135 to ART-140 are done, the carcasses of other kinds are the plain ones in another color, twine included, or made of vanilla blocks. | Solved by the art. |

## Balance and early game

| # | Concern | Possible fix |
| --- | --- | --- |
| 21 | The first loaf of bread needs a millstone and a kitchen counter, and the counter needs smooth stone, which is smelted twice. | A cheaper counter, or bring back the wheat recipe. |
| 22 | Farmer villagers probably still turn wheat straight into bread. Not checked in game. | Leave it, or teach them to use dough. |
| 23 | Cooking oil needs sunflowers, which only grow wild in sunflower plains. Olives now make oil too, but the trees have to be found first. Butter is easier to get and lasts twice as long, so there may be no reason to make oil. | A second source of oil, such as seeds, or a different strength. |
| 24 | The millstone gives twice the sugar from sugar cane and more bone meal from bones. This might be too generous with an animal and hoppers. | Lower the amounts. |
| 25 | Rice can't be eaten or cooked by itself, though it is a main crop. | A simple bowl of rice. |
| 26 | Aged cheese isn't needed for any dish. Fresh cheese works just as well everywhere. | A dish that needs aged cheese. |
| 37 | Cow, deer, and pig hides give more leather than a normal kill: two for each cow or deer, and one for each pig, which normally has none. | Two hides for one leather. |
| 38 | Lard is easy to get and as good as cooking oil, which makes oil even less useful (see 23). | Settle it together with 23. |
| 43 | Duck now has Teriyaki Duck, but Harvest Pot Pie and Crimson Curry only take chicken, not duck or turkey. | Let both take any poultry. |
| 44 | A quail egg is worth as much as a chicken or duck egg, though it is much smaller. | Leave it, or give quail eggs a dish of their own, such as Scotch eggs. |
| 46 | Venison can replace beef in Farmhouse Chili, but has no dish of its own. | A venison stew, or leave it. |
| 60 | "Chairs that connect" in the plan could also mean benches. Only the tables join for now. | A bench, or chairs that join when they stand side by side. |
| 59 | Clay is easier to get than anything else in the kitchen, so the crock is available very early. That may be good, because fermenting takes a day. | Fired bricks instead of clay. |
| 49 | Rotten flesh works as bait, so a crab trap turns something worthless into good food without any effort. | Leave it as a use for rotten flesh, or only take meat and fish. |
| 58 | A sprinkler reaches farther than its drops show, and nothing shows the range of a scarecrow. | Particles at the edge when it is placed. |
| 54 | Fruit trees and trellises grow at a guessed pace: about 20 minutes from bloom to ripe fruit. A vineyard or orchard might give too much or too little. | Change the pace after playing with it. |
| 70 | Fruit hangs from about every other free spot under the leaves, and each spot gives one or two. How much that is for a small tree is a guess. | Count a harvest while playing, then change the chance. |
| 69 | A fruit tree only gives sticks when it is felled, no logs, and its trunk can't be picked up to build with. | Let silk touch give the trunk, or let players craft it. |
| 53 | A trough with a hopper-fed farm next to it can't be filled by a hopper. | Decide together with 14. |
| 73 | A player with a full variety and a feast has 18 hearts for a while. The times and hearts of a varied diet are also guesses. | Play for a few evenings, then change the hearts or the seconds per point of hunger. |
| 63 | One of everything is enough for the table bonus, so one person with eight leftovers on plates gets a feast without any company. | Count the people at the table too. |
| 39 | Smoking needs no attention and has no bonus for good timing, unlike the skillet, grill, and oven. | Leave it as the relaxed way to cook, or add a small bonus. |

## Not tested

| # | What | How to check |
| --- | --- | --- |
| 27 | An animal turning the millstone, other than one cow on flat ground: horses, large animals, small spaces, uneven ground, and after leaving and coming back. | Try it in the game. |
| 28 | How often wild crops appear in a new world. | Explore a few new worlds. |
| 29 | Anything with more than one player, such as two people using the same skillet or oven. | Play on a server together. |
| 30 | How the timing feels in real play. The tests skip ahead, so nobody has judged whether the flips and stirs are too fast or too slow. | Cook a few meals. |
| 31 | Other food mods installed next to ours, such as whether their tomatoes and flour work in our recipes. | Try it with one or two. |
| 32 | How the sounds feel together. They were vanilla stand-ins picked by name, and neither Opus nor Astra can listen the way a person can. | Listen in the gallery and in the game. |
| 40 | Animals killed with a cleaver by something other than a direct hit, such as sweeping or thorns, and animals from other mods. | Try it in the game. |
| 41 | How often our animals appear in a new world, and whether ducks stay near the water over time. | Explore some rivers, swamps, forests, plains, and savannas. |
| 42 | A duck's behavior over a long time: swimming in currents and waterfalls, getting out of deep pools with high walls, and ducklings keeping up on water. | Watch some ducks for a while. |
| 45 | How startled quail feel in real play: whether four blocks is the right distance, and whether they get stuck in trees, fences, or water when they come down. | Walk through a savanna. |
| 47 | How hard deer are to catch in real play, and whether they run too far, get stuck between trees, or clog up a forest over time, since they can't be farmed. | Go hunting with a bow and by sneaking. |
| 50 | Whether a wait of 3 to 6 minutes for each catch feels right, and what a crab trap does after its chunk was unloaded for a long time. The tests only skip ahead in time. | Set a few traps, go away, and come back. |
| 51 | How crabs move in real play: whether walking sideways looks right around corners, and what they do in deep water. | Watch some on a beach. |
| 52 | Whether animals reach a trough or nest box in a real farm, with fences, doors, and other animals in the way, and whether calling them every second looks natural. | Build a small farm. |
| 71 | Whether cherry trees with white flowers stand out in a cherry grove, where everything is pink. | Look at one in a new world. |
| 55 | How often the four wild fruit trees and the new wild crops appear in a new world, and whether such small trees look right among vanilla's. | Explore a savanna, a jungle, a birch forest, and a taiga. |
| 56 | Rabbits near a scarecrow. The test covers trampling, but no test watches a rabbit walk past carrots. | Put a rabbit in a carrot field with a scarecrow. |
| 57 | Whether a large field with sprinklers, scarecrows, and a glass roof slows the game down. | Build one and watch the frame rate. |
| 61 | Sitting in a chair in real play: getting up between tables and walls, and sitting while the server restarts. | Sit down at a full table. |
| 66 | The cookbook on a real server, with recipes from data packs, and in other languages, where names may be too long for the page. | Open it on a server, and switch the language. |
| 75 | The folded health bar in hardcore worlds, with frozen hearts, and together with other mods that change the health bar. The other cases were checked in pictures. | Try a hardcore world and powder snow, and add a popular mod that changes the hearts. |
| 74 | Whether players notice what Wholesome depends on. A message says how many different dishes it was, but nothing shows the last 12. | Ask somebody who hasn't read about it. The cookbook could show them. |
| 67 | Whether players understand the table bonus without reading about it. Only the message and the sparkle explain it. | Have a meal with somebody who hasn't seen it. |

## Settled

| # | What it was | Outcome |
| --- | --- | --- |
| 5 | Nothing in the game showed our recipes. | Phase 7 added the cookbook. |
| 48 | Crab had no dish of its own. | Phase 7 added Crab Boil. |
| 68 | Olives were dark on the tree but green in the inventory. | The hanging olives in ART-126 are drawn as they turn from green to dark. |
| 62 | Hearts from a varied diet stayed for good, which could make vanilla's fights too easy. | They are an effect with a timer now, and dying ends it. |
| 36 | A chicken or rabbit carcass lay flat on the butcher's block, but the big ones were solid. | All carcasses get 3D models, with stand-ins until ART-138 to ART-140 are done. |
| 77 | Carcasses of different kinds don't stack, so a mixed hunt fills up the inventory. | Meant to be: big carcasses don't stack at all, and small ones only up to 2. |
