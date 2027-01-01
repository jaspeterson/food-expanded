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
| Crop models | The part you harvest becomes 3D as it ripens. Tomatoes do so already, and the others are flat for now; see [3D crops](#3d-crops-planned). |
| Burning food | Never happens. Overcooked food is plain and has no bonus. |
| Flour | Required for dough. It is ground in a millstone. |
| Bread | Baked from dough in a brick oven, on a campfire or grill, or in a furnace or smoker. |
| Butchery | Never gory. Carcasses are neat bundles tied with string, with no heads, faces, or blood. |
| Varied diet | Gives extra hearts for a while, never for good. More variety gives more hearts, and better food makes them last longer. Dying takes them away. |
| Extra hearts on the screen | The health bar stays one row. Hearts 11 to 20 are drawn over the first ten in another color. |
| Smoked food | Made on a drying rack over a campfire. Our block isn't called a smoker, because vanilla has one. |
| Placeable food | A core feature. Almost anything can go on a plate, and shared dishes can be grabbed from. |
| Fruit trees | Small, with slim trunks of their own, and fruit that hangs below the leaves and is picked by hand. |
| Hot drinks | No coffee anywhere in the mod: no coffee items, ingredients, names (latte, mocha, espresso), or art. Use hot chocolate instead. |
| Code, design, planning | Opus |
| Sounds | Made by Astra with scripts, or cut from CC0 (public domain) recordings. Each recording is listed in `art/sounds/SOURCES.md`. |
| Models, textures, visuals, sounds | Astra, only through the [art and sound queue](art/QUEUE.md) |
| Cookbook pages | Every food is shown, but how to make it only once the player has made it. The pictures are the hint, and the rest is theirs to find out. |

## Decided overnight

Opus decided these alone on the night of December 30, 2026, while the user was asleep, so that the work could go on. Each one is easy to change. Move a row to [Decided](#decided) once the user agrees.

| What | Choice |
| --- | --- |
| Trough limit | Animals stop having young once ten of their kind are within eight blocks of the trough. |
| Nests | Birds lay in them, but eggs don't hatch there. Chicks still come from feeding. |
| Brushing | Once a day for each animal. It halves the time until it is grown, can have young again, or lays an egg. |
| Grafting | The only way to farm fruit trees, because their leaves don't drop saplings. Shears take a cutting from a blossom, and it can be grafted onto any sapling. |
| Olives | Too bitter to eat fresh, as in real life. Three make three bottles of cooking oil, the same amount as two sunflowers. |
| Trellis | Only for grapes for now. The vine doesn't need its roots once it has spread. |
| Crop rotation | Only ever a bonus: one extra when the last crop harvested from that farmland was a different one. The same crop again costs nothing. |
| Greenhouse | A roof of glass is enough, with no walls. Crops grow half again as fast under it. |
| Scarecrow | Protects against trampling, also by players, and against rabbits. |
| Crock | Ferments for one day, like the aging shelf, with no skill needed. There is no salt, because it would only be one more thing to collect. |
| Preserves | Cooked in the stockpot and kept in glass bottles, so they need no jar of their own. |
| Dishes | Each new crop is used in at least two foods. Duck, shrimp, venison, and sausage got dishes too. |
| Tableware | One big bowl instead of small soup bowls, because plates already hold food in a bowl. |
| Mug | Holds any drink, also from other mods, and looks the same for all of them. |
| Dining furniture | One kind of wood for now. Tables join, and chairs stay single. Sitting has no bonus until phase 7. |
| Table bonus | Counts how many different foods are out, not how much of each. It works when you eat from a plate, so a set table matters and food from the hand doesn't get it. |
| Centerpieces | Roast Turkey, Glazed Ham, Sunday Roast, Crab Boil, and vanilla's cake. Each counts as three foods. |
| Crab Boil | A new centerpiece, because crab had no dish. It is taken from the pot by hand, without a bowl. |
| Cookbook | It is made from a book and any crop, fruit, vegetable, or bread. |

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

1. If you like, grease it with cooking oil. One bottle lasts for four rounds of cooking, and the bottle comes back. Lard is as good as oil. Butter works too, and lasts for eight.
2. Add food one piece at a time. Simple foods, such as steak, fry up to four at once. Adding or taking back a piece starts that side over.
3. After 8 seconds it spits and steams, and waits to be flipped with a click. Flipping within 4 seconds in a greased pan makes the food golden brown: 2 more hunger and a quarter more saturation. A late flip or a dry pan gives plain food.
4. After 8 more seconds it is ready. Click to take it all.

Flipping and taking food work with anything in hand except oil, lard, and butter. Sneaking with empty hands takes back the last piece until the flip. A comparator reads 7 when it is time to flip and 15 when the food is ready.

The food makes its own smoke, and the color shows the fat in the pan: pale for oil, golden for butter, warm gray-brown for lard, and dark for a dry pan. A campfire's own smoke stops while a skillet, grill, or stockpot stands on it, so that it doesn't hide the food.

**Grill.** It goes over the same fires, and cooks anything a campfire can, including food from other mods. It holds four pieces, and each is on its own: click a spot to put food there, click the piece to flip it, and click again to take it. Only the piece you aim at is flipped or taken. A side takes a quarter of the campfire's time, which is 7.5 seconds for most food. Flipping within 4 seconds makes it Flame-Grilled, worth the same as golden brown. It needs no oil.

**Brick oven.** It has its own fire.

1. Use up to three logs on it, then light them with flint and steel or a fire charge. Each log burns for 2 minutes.
2. Use food on it to slide it in. It holds four pieces, and each takes 20 seconds.
3. The oven sparkles when something is golden. Taking it out within 6 seconds makes it golden brown. After that it is plain, but never burns.

One click takes out everything that is done. Sneaking takes back food that isn't. If the fire goes out, baking waits. A comparator reads 15 when something is done, and otherwise how much wood is left.

**Millstone.** Use grain on it, then turn it with an empty hand; holding the button keeps going. Four turns grind one piece. When there is nothing left to grind, a click takes the flour.

An adult animal can do the work. Lead it to the millstone and click, as with a fence. A wooden arm appears on the millstone, with the lead tied to the ring at its end, and the animal drags it around while there is something to grind. Each quarter turn grinds a whole piece. It needs about two blocks of clear, flat ground all around. Clicking the animal with an empty hand gives the lead back. Sneaking with empty hands takes the flour, then the grain, and then the lead. The millstone doesn't count as a fence, so fences don't connect to it.

**Butter churn and cheese press.** These work like the millstone. A bucket of milk takes 16 strokes, and four curds take 4 turns of the screw. The churn holds four buckets, counting the butter that is still in it as the milk it was made from. Milk on the lid and butter at the rim show what is inside, and sneaking takes back one bucket at a time.

Hoppers fill all three from above and empty them from below. A comparator reads how much is finished.

**Aging shelf.** Holds four wheels of cheese, and can be stacked. A fresh wheel is aged after one day, even while nobody is near. A click says how long it still takes, and sneaking takes it back early. Nights that are slept through count as time for everything that ages, ferments, or dries.

**Fermenting crock.** Pack it with vegetables by hand, in any order. Once a recipe is complete, the lid closes by itself and it ferments for one day, even while nobody is near. An empty hand says about how many hours are left, and sneaking takes back the last thing you put in until it is ready. Then take each serving with an empty hand, or with a bottle for soy sauce. A comparator reads how many servings are left.

**Cleaver.** A cow, mooshroom, pig, sheep, deer, chicken, duck, turkey, or rabbit killed with a cleaver drops its carcass instead of the usual meat, leather, wool, and feathers. The carcass keeps the animal's own hide, so that a cow from a desert looks different from one from the plains. Anything else it drops, such as a rabbit's foot, still drops. Killing them any other way doesn't change. Young animals drop nothing, as always.

**Hanging hook.** It hangs from a ceiling and holds one carcass of a cow, pig, sheep, or deer. Use a knife on it four times to take off the hide or wool. What is left stays on the hook until you take it down with an empty hand.

**Butcher's block.** Works like the kitchen counter, but with a cleaver. It takes skinned sides, and whole chickens, ducks, turkeys, and rabbits. A carcass always gives more than a normal kill would on average, to make the extra work worth it.

**Drying rack.** Hang up four things, and take each one down when it is ready. Hides and jerky dry anywhere in 5 minutes, which is six hours of the game's day. Ham, bacon, and sausages need smoke from a lit campfire up to four blocks below, and take 2 minutes. Both go on while nobody is near. Smoke passes through other racks, so they can be stacked, but not through solid blocks. An empty hand takes the piece you aim at, or says how many hours are left or what is missing. Sneaking takes back something that isn't ready. A comparator reads 15 when something is.

**Crab trap.** Put it in water at a beach, river, swamp, or ocean, and use raw meat, raw fish, animal fat, or rotten flesh on it as bait.

- It holds four pieces of bait of the same kind. Each one becomes a catch after 3 to 6 minutes, even while nobody is near.
- A catch is two or three shrimp, or a crab. Crabs are most likely on beaches.
- It holds four catches, and stops until somebody empties it. An empty hand takes everything out, or says what is missing. Sneaking takes back the bait when nothing is caught yet.
- What is inside can be seen from outside, and a comparator reads how full it is.

## How the animals work

**Duck.** At home on land and on water. Groups of two to four live in rivers and swamps.

- It floats high on the water and paddles around, and mostly stays there. Now and then it tips over to dabble. On land it wanders like a chicken and looks for water nearby.
- It eats seeds, corn, and rice. Feeding two gives a duckling, which follows its parents.
- It lays an egg every 5 to 10 minutes, as a chicken does. Duck eggs work in every recipe that takes an egg. They can't be thrown.
- It flutters down from heights without getting hurt.
- It drops raw duck and up to two feathers. With a cleaver, it leaves a carcass, which also gives fat.

**Turkey.** Roams forests in flocks of three to five, and walks back to the others when it has wandered off.

- Half of them are toms. Now and then a grown tom gobbles, puffs up, and fans its tail for four seconds, but only if a player or another turkey is close enough to see it.
- It eats seeds, corn, and sweet berries. Feeding any two gives a poult. Turkeys don't lay eggs that you can collect.
- It flutters down from heights without getting hurt.
- It drops one or two pieces of raw turkey and up to three feathers. With a cleaver, it leaves a carcass, which can be chopped, or stuffed whole and roasted for the table.

**Quail.** Lives in coveys of four to six on plains and savannas, and stays close to the others.

- A wild one bursts into the air when a player comes within four blocks, and startles the others around it a moment later. They scatter, flutter down, and run on. Sneaking or holding food keeps them on the ground.
- Feeding one calms it for good, and chicks that hatch on a farm are calm from the start.
- It eats seeds, corn kernels, and rice. Feeding two gives a chick.
- It lays an egg every 5 to 10 minutes, which works in every recipe that takes an egg. They can't be thrown.
- It drops one raw quail and up to one feather. It is too small for a carcass, so a cleaver changes nothing.

**Deer.** Lives in herds of two to four in forests and taigas. It is always wild: it can't be fed, led by food, or bred.

- It runs from any player within 12 blocks who isn't sneaking, and gives an alarm call as it goes. Somebody who sneaks can walk right up to it.
- It stops to graze now and then, which doesn't harm the grass.
- Half of them are bucks, which have antlers once they are grown. Does get a look of their own, and are bucks without antlers until it is ready. Some herds have a fawn.
- It drops one to three pieces of raw venison and up to two leather. With a cleaver, it leaves a big carcass, which is skinned on a hanging hook and chopped on a butcher's block.

**Crab.** Scuttles sideways along beaches in groups of two to four. It can also walk under water, and doesn't drown.

- It snaps its claws at any player within five blocks who isn't sneaking, and backs away from anyone within three. It never hurts anybody.
- It is always wild, like the deer. Some groups have a young one, which is just smaller.
- It drops one raw crab. The trap is the better way to get them.

Shrimp only come out of the trap. They aren't animals in the world.

**Trough.** Holds one stack of feed. Animals within eight blocks that like it walk over to eat when they need something:

- Hurt animals eat to heal.
- Grown animals eat to have young, two of a kind at a time, until there are ten of that kind around the trough.
- Wild quail that eat from it become calm.
- A click with an empty hand says what is in it, sneaking takes it all out, and a comparator reads how full it is.
- Hoppers can fill it, but not empty it.

**Nest box.** Chickens, ducks, and quail within eight blocks walk to it shortly before they lay an egg, and lay it there. It holds twelve eggs. An empty hand takes them all, and a comparator reads how many there are.

**Grooming brush.** Works once a day on every animal that lives on a farm, but not on wild deer or crabs. It heals the animal, and halves the time until it is grown up, can have young again, or lays its next egg.

## How the fields work

**Fruit trees.** Olive trees stand alone in savannas and plains, lemon trees in jungles, flower forests, and meadows, apple trees in forests and birch forests, and sweet cherry trees in cherry groves, taigas, and windswept forests. Vanilla's oak and cherry trees stay as they are.

- They are small: five blocks tall, with a slim trunk. Players can walk under the leaves and pick everything from the ground.

- Fruit hangs below the leaves, wherever there is open air and no other fruit around it, not even diagonally. First there is a blossom, then unripe fruit, and then ripe fruit, about a quarter of an hour for each. A click picks ripe fruit and gives one or two. Then a new blossom grows.
- A blossom gives a cutting when clicked with shears, which costs that fruit.
- Cutting the bottom of the trunk brings all of it down, and gives sticks. An axe with Silk Touch gives the trunk piece itself, to build with. Ripe fruit falls when its leaves are gone.
- A cutting used on any sapling turns it into that kind of fruit tree. A sapling that is broken before it has grown can be planted again.

**Trellis.** A thin wall of lattice that can be built as long and high as you like. Grape seeds are planted on one that stands on soil. Once it has leaves, the vine spreads to bare trellises beside and above it. Ripe grapes are picked with a click, one to three at a time, and the vine stays. It grows about as slowly as the fruit trees, and bone meal helps.

**Crop rotation.** Farmland remembers the last ripe crop that was harvested from it. When the next one is different, it gives one extra, with a green sparkle and a message. Picking tomatoes, chilies, and strawberries counts as a harvest, and so does breaking any ripe crop on farmland. Crops harvested by machines don't get it.

**Greenhouse.** Crops grow half again as fast when the first solid thing above them is glass, up to 12 blocks up. Any color works, and so do vanilla's and other mods' crops. Trees and trellises don't get faster.

**Sprinkler.** Put it above or beside water. It keeps all farmland within 8 blocks wet, at its own height and up to 3 blocks lower, which is twice as far as water reaches by itself. Blue dots mark the edge of that square while you hold a sprinkler, and when you place or click one. A redstone signal turns it off.

**Scarecrow.** Within 8 blocks of it, nobody tramples farmland, and rabbits leave the carrots alone. It is two blocks tall.

## How the feast works

**Shared table.** Eating from a plate looks at all the tableware within 5 blocks of it, and up to 2 blocks higher or lower. Each different food or drink counts as one, and a [centerpiece](#decided-overnight) as three.

- From 3 on, the meal makes you Hearty for one minute more per point, 12 at most, on top of what the food gives by itself.
- From 8 on it is a feast, and Hearty is at its second level: four extra hearts instead of two.
- Company makes it better. Each other player within reach of the table adds two minutes, for up to four of them. With at least one, a feast is at the third level: six extra hearts. They don't have to sit or eat.
- What is on the plate you eat from counts too. Everyone who eats gets their own bonus, for what is out at that moment.

**Varied diet.** The game remembers the last 12 of our dishes that each player has eaten, from the hand or from a plate. A good mix makes the player Wholesome, an effect with a timer like any other. Its hearts come on top of those from Hearty.

- Variety decides how many hearts: one for every 3 different dishes among the last 12, so 4 at most.
- Quality decides how long: each different dish adds 10 seconds for every point of hunger it restores. A well-timed flip makes food more filling, so it counts here too. Six snacks make about 8 minutes, and twelve good dishes about 20.
- Every dish works it out again, and the better of the old and the new one stays. Eating the same thing over and over doesn't take the effect away, but it pushes the variety out, so the effect runs out.
- Drinks count as variety, but add no time. Food from vanilla and other mods doesn't count, and doesn't push anything out either.
- Dying ends the effect and starts the diet over. Milk only ends the effect.

The cookbook marks every dish you have ever tasted, also after dying.

**Health bar.** Extra hearts don't take up more of the screen. Hearts 11 to 20 are drawn on top of the first ten in another color, and losing one uncovers the red heart below. A second row only starts at heart 21, which our food alone can't reach.

- This goes for any kind of extra health, also from vanilla's Health Boost and other mods, so that the bar always works the same way.
- The golden hearts of a golden apple keep their own row above, as in vanilla.
- Poisoned, withered, and frozen hearts look as in vanilla, and the extra ones are darker.

**Cookbook.** Click with it in hand to read it, or sneak and click to put it on a counter, where a click opens it for anyone. The left page shows every food, dishes first. Those that the reader hasn't made yet are faded, and their page only says what they are and how filling they are. A count shows how many recipes have been found. A search box below them finds foods by their own name, and ones already made also by an ingredient. The right page shows where the chosen one is made, what goes in, what it is served in, and one tip. Ingredients that can be swapped take turns, and a button leads to other ways to make the same thing. It reads the real recipes, so changes from data packs show up too.

Making something for the first time writes it down, for the player who takes it out or finishes it, and a note in the corner says so. That counts for everything from flour to a feast, at every station, and also at a crafting table, furnace, smoker, or campfire. Tasting a dish that somebody else made doesn't count, and neither does letting a hopper take it. Once a food is known, the book shows every way to make it, and so do the recipe books of crafting tables and furnaces. Before that, those don't show our food at all. Dying doesn't forget anything. Furnaces and smokers aren't listed separately, because they cook the same things as the grill.

## Content

Every piece of content gets a row here before any code or art is started.

Status: `planned` → `in progress` → `done`. "Done" means the code works, the art is accepted, and it has been checked in game.

### Tableware

| Item | Made from | Holds | Using it with nothing to add | Art | Status |
| --- | --- | --- | --- | --- | --- |
| Plate (×3) | 3 bricks | 1 of anything | Eats the food, or picks up what isn't food | ART-012 | done |
| Serving Platter | Any wooden slab between 2 sticks | 4 piles of 8 | Takes one serving | ART-013 | done |
| Serving Bowl | 5 bricks | 1 pile of 16 | Takes one serving | ART-107 | done |
| Cake Stand | Plate over 2 bricks | 1 pile of 8, held up high | Takes one serving | ART-108 | done |
| Roasting Dish | 5 copper ingots | 1 pile of 16, drawn extra large | Takes one serving | ART-109 | done |
| Mug (×2) | 3 bricks | 1 drink | Drinks it. The bottle goes to whoever drank. | ART-110 | done |

Sneaking with empty hands takes a whole pile. Tableware needs something under it, and drops what it holds when broken. A comparator reads how full it is.

### Furniture

| Item | Made from | Use | Art | Status |
| --- | --- | --- | --- | --- |
| Dining Table (×2) | 3 planks over 2 sticks | Tables next to each other join into one, with legs only at the corners. | ART-111 | done |
| Chair (×2) | 4 planks and 2 sticks | A click sits down, and sneaking gets up. One person fits. | ART-112 | done |

### Kitchen

| Item | Made from | Use | Art | Status |
| --- | --- | --- | --- | --- |
| Kitchen Counter (×2) | 2 smooth stone slabs over 2 planks | Preparing food | ART-024 | done |
| Kitchen Knife | Iron ingot and stick, placed diagonally | Cutting. Wears by one for each finished piece. Other mods' knives work too. | ART-026 | done |
| Stockpot | 4 iron ingots and 2 sticks | Cooking meals | ART-025 | done |
| Skillet | 4 iron ingots and a stick | Frying | ART-035 | done |
| Grill | 3 iron bars over 2 iron ingots | Grilling | ART-038 | done |
| Brick Oven | 8 bricks around a campfire | Baking | ART-039 | done |
| Millstone | Stick over 3 stone over 3 cobblestone | Grinding | ART-040, ART-144 | in progress |
| Butter Churn | Stick and 5 planks | Churning | ART-041, ART-143 | in progress |
| Cheese Press | Iron ingot and 7 planks | Pressing | ART-042 | done |
| Aging Shelf | 2 sticks over 3 wooden slabs | Aging | ART-043 | done |
| Fermenting Crock | 7 bricks | Fermenting | ART-098, SND-016 | in progress |
| Cleaver | 2 iron ingots over a stick | Butchering | ART-053 | done |
| Hanging Hook | Any chain over an iron ingot | Skinning | ART-054, ART-070 | done |
| Butcher's Block | 2 logs over 2 planks | Chopping carcasses | ART-055 | done |
| Drying Rack | 5 sticks and 2 string | Drying and smoking | ART-056 | done |
| Crab Trap | 6 sticks and 2 string | Catching crabs and shrimp | ART-083, SND-013 | in progress |
| Trough | 5 planks over 2 sticks | Feeding animals | ART-085, SND-014 | in progress |
| Nest Box | 3 wheat and 2 planks | Gathering eggs | ART-086, SND-014 | in progress |
| Grooming Brush | 3 wheat over a plank | Caring for animals. Lasts 128 uses. | ART-087, SND-014 | in progress |
| Cookbook | Book and any crop, fruit, vegetable, or bread | Looking up recipes | ART-115, ART-116, ART-117, SND-017 | in progress |

### Animals

| Animal | Found in | Gives | Art and sounds | Status |
| --- | --- | --- | --- | --- |
| Duck | Rivers, swamps | Eggs, meat, feathers, fat | ART-071, SND-008 | in progress |
| Turkey | Forests | Meat, feathers, a whole bird to roast | ART-073, SND-009 | in progress |
| Quail | Plains, savannas | Eggs, a little meat, feathers | ART-076, SND-010 | in progress |
| Deer | Forests, taigas | Venison, hides, fat | ART-078, ART-084, SND-011 | in progress |
| Crab | Beaches | Crab meat | ART-081, SND-012 | in progress |

### Crops

| Crop | Planted with | Grows on | Found wild in | Special | Art | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Tomato | Seeds | Farmland | Savannas, jungles | Picked by hand, and the plant keeps growing | ART-028 | done |
| Onion | Onion | Farmland | Plains, meadows | | ART-029 | done |
| Cabbage | Seeds | Farmland | Taigas, windswept hills | | ART-030 | done |
| Garlic | Garlic | Farmland | Forests | | ART-031 | done |
| Corn | Kernels | Farmland | Plains, savannas | Two blocks tall | ART-032 | done |
| Rice | Rice | Dirt or mud under one block of still water | Swamps, rivers | Two blocks tall, needs no farmland | ART-033 | done |
| Chili Pepper | Seeds | Farmland | Savannas, jungles, wooded badlands | Picked by hand, and the plant keeps growing | ART-088 | done |
| Strawberry | Seeds | Farmland | Forests, meadows | Picked by hand, and the plant keeps growing | ART-089 | done |
| Soybeans | Soybeans | Farmland | Plains, savannas | | ART-090 | done |
| Grapes | Seeds | A trellis on soil | Birch and flower forests, plains | Climbs, and is picked by hand | ART-091, ART-092 | done |
| Olives | A cutting on any sapling | Soil | Savannas, plains | A small tree | ART-093, ART-125, ART-126 | in progress |
| Lemon | A cutting on any sapling | Soil | Jungles, flower forests, meadows | A small tree | ART-094, ART-125, ART-127 | in progress |
| Apple | A cutting on any sapling | Soil | Forests, birch forests | A small tree | ART-125, ART-128, ART-130 | in progress |
| Cherries | A cutting on any sapling | Soil | Cherry groves, taigas, windswept forests | A small tree | ART-125, ART-129, ART-130, ART-131 | in progress |

| Item | Made from | Use | Art | Status |
| --- | --- | --- | --- | --- |
| Trellis (×4) | 6 sticks and 3 string | Growing grapes | ART-092, SND-015 | in progress |
| Sprinkler | 3 copper ingots and an iron ingot | Watering a field | ART-096, SND-015 | in progress |
| Scarecrow | Carved pumpkin, 3 sticks, and a hay bale | Guarding a field | ART-097 | done |

#### 3D crops (planned)

Tomatoes are done (ART-095) and in the game. Onions, garlic, cabbages, corn, rice, chili peppers, and strawberries are queued as ART-118 to ART-124, and keep their flat art until then. Soybeans stay flat, because their pods are too small.

- **Leaves and stems** stay on flat crossed planes, as they are now.
- **The harvest** becomes solid as it ripens, in the third and fourth stages:

| Crop | What becomes 3D |
| --- | --- |
| Tomato | Round fruit hanging on the staked vine |
| Onion, garlic | Bulbs pushing up out of the soil |
| Cabbage | A solid head that swells inside open leaves |
| Corn | Chunky ears on the stalk |
| Rice | Drooping, heavy heads of grain |
| Chili pepper | Slim red peppers that hang point down |
| Strawberry | Berries around the edge of the leaves, only when ripe |

- **Sprouts**, the first two stages, stay flat.
- **When they are accepted:** name the new models in the blockstates, and add each crop to the `crop_speed` scene to measure it. Rice only gets new top halves.
- **Limits:** at most 6 cubes for each plant, counting both halves of corn and rice, and no faces that can't be seen.
- **Tomatoes went first, as a test.** On December 31, 2026, a field of 64×64 ripe tomatoes ran at 44 and 30 frames a second, and the same field of vanilla carrots at 34 and 30. The computer was short on memory, so the numbers jump around, but there is no sign that 3D is slower. `make photos SCENE=crop_speed` measures it again.
- **Code:** the blockstates name one model for each stage. Our own, such as `models/block/onions_stage3.json`, only put a texture on a vanilla shape. When Astra's model is accepted, the blockstate names that one instead, such as `tomatoes_3d_stage3`.

#### More carcasses

Every kind of animal has a carcass that matches it. The game has them all, with stand-ins until the art is done: the plain relative in another color, or one covered in a vanilla block.

| Animal | Kinds | Art | Status |
| --- | --- | --- | --- |
| Cow | Warm and cold, next to the temperate one | ART-135 | needs art |
| Mooshroom | Red and brown. Called Mooshroom Carcass. | ART-135 | needs art |
| Pig | Warm and cold, next to the temperate one | ART-136 | needs art |
| Sheep | All 16 wool colors, and shorn | ART-137 | needs art |
| Chicken | Temperate, warm, and cold | ART-138 | needs art |
| Rabbit | Brown, white, black, black and white, gold, salt and pepper, Toast, and the killer rabbit | ART-139 | needs art |
| Duck and turkey | One each, which only need models | ART-140 | needs art |

Ducks, turkeys, and deer only have one kind of hide or feathers, so their one carcass fits all of them.

- Every carcass is 3D when it is placed, and a sprite in the inventory.
- Big carcasses, which hang on a hook, don't stack. Chickens, rabbits, ducks, and turkeys stack up to 2, and sides of meat up to 4. Two or more on a butcher's block are shown as two side by side.
- All kinds of an animal are skinned and chopped the same way and give the same. Only the color of a sheep's wool matters.
- Different kinds of one animal never stack with each other.
- **Code:** the carcass carries the same component that vanilla uses for the living animal, such as `minecraft:cow/variant`, and `items/*.json` picks the picture and the model by it. A kind that another mod adds looks like the plain one. Wool is our own `pasture_pantry:fleece`, and its color tints the one fleece. Toast is only a name in vanilla, so it has our own `pasture_pantry:toast`. A side of meat looks the same for every kind.

### Food

What each food is made from, where, and what it does are in [Foods and recipes](RECIPES.md). This table only tracks the work.

| Food | Art | Status |
| --- | --- | --- |
| Flour | ART-046 | done |
| Wheat Dough | ART-034 | done |
| Raw Pasta | ART-034 | done |
| Pumpkin Slice | ART-034 | done |
| Corn Kernels | ART-032 | done |
| Roasted Corn | ART-032 | done |
| Cooking Oil | ART-037 | done |
| Raw Garden Skewer | ART-047 | done |
| Unbaked Cobbler | ART-048 | done |
| Unbaked Pot Pie | ART-048 | done |
| Unbaked Pizza | ART-048 | done |
| Uncooked Roast | ART-048 | done |
| Butter | ART-045 | done |
| Cheese Curds | ART-045 | done |
| Fresh Cheese Wheel | ART-044 | done |
| Aged Cheese Wheel | ART-044 | done |
| Fresh Cheese | ART-045 | done |
| Aged Cheese | ART-045 | done |
| Fried Egg | ART-036 | done |
| Reef Paella | ART-002, ART-014 | done |
| Rabbit Ragù | ART-003, ART-015 | done |
| Crimson Curry | ART-004, ART-016 | done |
| Bamboo Pork Stir-Fry | ART-005, ART-017 | done |
| Borscht | ART-006, ART-018 | done |
| Cactus Beef Wrap | ART-007, ART-019 | done |
| Potato Pancakes | ART-008, ART-020 | done |
| Apple Berry Cobbler | ART-009, ART-021 | done |
| Chorus Sorbet | ART-010, ART-022 | done |
| Pumpkin Spice Hot Chocolate | ART-011, ART-023 | done |
| Garden Skewer | ART-047 | done |
| Grilled Cheese | ART-052 | done |
| Garden Pizza | ART-051 | done |
| Harvest Pot Pie | ART-049 | done |
| Sunday Roast | ART-050 | done |
| Cow, Pig, and Sheep Carcass | ART-057 | done |
| Side of Beef, Pork, and Lamb | ART-058 | done |
| Chicken and Rabbit Carcass | ART-059 | done |
| Duck Egg | ART-072 | done |
| Raw Duck | ART-072 | done |
| Cooked Duck | ART-072 | done |
| Duck Carcass | ART-072 | done |
| Raw Turkey | ART-074 | done |
| Cooked Turkey | ART-074 | done |
| Turkey Carcass | ART-074 | done |
| Uncooked Turkey | ART-074 | done |
| Roast Turkey | ART-075 | done |
| Quail Egg | ART-077 | done |
| Raw Quail | ART-077 | done |
| Cooked Quail | ART-077 | done |
| Raw Venison | ART-079 | done |
| Cooked Venison | ART-079 | done |
| Deer Carcass | ART-080 | done |
| Side of Venison | ART-080 | done |
| Raw Crab | ART-082 | done |
| Cooked Crab | ART-082 | done |
| Raw Shrimp | ART-082 | done |
| Cooked Shrimp | ART-082 | done |
| Raw Hide | ART-060 | done |
| Animal Fat | ART-060 | done |
| Lard | ART-060 | done |
| Raw Ribs | ART-061 | done |
| Grilled Ribs | ART-061 | done |
| Pork Belly | ART-062 | done |
| Bacon | ART-062 | done |
| Crispy Bacon | ART-062 | done |
| Raw Ham | ART-063 | done |
| Smoked Ham | ART-063 | done |
| Ham Slice | ART-063 | done |
| Raw Sausage | ART-064 | done |
| Sausage | ART-064 | done |
| Smoked Sausage | ART-064 | done |
| Jerky | ART-065 | done |
| Unbaked Glazed Ham | ART-066 | done |
| Glazed Ham | ART-066 | done |
| Bacon and Eggs | ART-067 | done |
| Bone Broth | ART-068 | done |
| Sausage Hash | ART-069 | done |
| Sauerkraut | ART-099 | done |
| Kimchi | ART-099 | done |
| Soy Sauce | ART-099 | done |
| Cured Olives | ART-099 | done |
| Strawberry Jam | ART-100 | done |
| Grape Jelly | ART-100 | done |
| Lemon Marmalade | ART-100 | done |
| Farmhouse Chili | ART-101, ART-103 | done |
| Lemon Shrimp Pasta | ART-101, ART-104 | done |
| Kimchi Fried Rice | ART-101, ART-105 | done |
| Cooked Rice | ART-142 | in progress |
| French Onion Soup | ART-145, ART-146 | in progress |
| Unbaked Macaroni | ART-145 | in progress |
| Baked Macaroni | ART-145, ART-147 | in progress |
| Scotch Eggs | ART-145 | in progress |
| Pickled Quail Eggs | ART-145 | in progress |
| Hunter's Stew | ART-145, ART-148 | in progress |
| Venison Steak with Cherry Sauce | ART-145, ART-149 | in progress |
| Teriyaki Duck | ART-101 | done |
| Sausage and Sauerkraut | ART-101 | done |
| Unbaked Focaccia | ART-102 | done |
| Olive Focaccia | ART-101 | done |
| Jam Toast | ART-101 | done |
| Unbaked Shortcake | ART-102 | done |
| Strawberry Shortcake | ART-102, ART-106 | done |
| Fruit Salad | ART-101 | done |
| Lemonade | ART-101 | done |
| Crab Boil | ART-113, ART-114 | done |
| Cherry Jam | ART-131 | in progress |
| Unbaked Cherry Pie | ART-131 | in progress |
| Cherry Pie | ART-131, ART-132 | in progress |
