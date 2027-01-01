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

Sounds come first. They were made once, and the user wants all of them again without static. Read [No static](STYLE.md#no-static) before you start. You may also use CC0 recordings now, under the rules in [Where sounds come from](STYLE.md#where-sounds-come-from).

- [ ] **SND-001: Skillet and grill**
  - **Make:** Frying on iron over a campfire. The skillet is hot fat in a heavy pan. The grill is drier and more open, with drips that crackle on the coals.
  - **Events:**
    - `skillet.sizzle`: a gentle, steady sizzle. It plays every 1.5 seconds while food fries, for up to 8 seconds at a time, so each one should be about 1.5 seconds long and fade in and out softly enough that several in a row sound like one long sizzle. Very quiet.
    - `skillet.spit`: the pan is asking for a flip: louder crackling and popping that is clearly different from the sizzle, even without looking. It plays twice a second until the player flips, so keep it under half a second.
    - `skillet.flip`: a spatula scrapes, then the food slaps back down with a short burst of crackles.
    - `skillet.done`: the frying dies away as the food comes off the heat.
    - `skillet.pour_oil`: a short glug of oil from a bottle into the pan.
    - `skillet.butter`: a pat of butter lands softly and starts to foam.
    - `grill.sizzle`: like the skillet's sizzle, with the same length and spacing, but drier and airier.
    - `grill.flare`: the grill is asking for a flip: fat drips and the flames flare up. The same length and spacing as `skillet.spit`.
    - `grill.flip`: the food comes loose from the bars with a short scrape and lands on its other side.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/skillet/` and `assets/pasture_pantry/sounds/grill/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/cooking.py`
  - **Reference:** `sounds/block/campfire/` and `sounds/random/fizz.ogg`.
  - **Done when:** With eyes closed, you can tell cooking from asking for a flip, and the skillet from the grill. Ten sizzles in a row have no obvious seams.
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. Do this task first. The other scripts use the building blocks in `cooking.py`, so replace those before anything else.
    - The user likes `skillet.butter`, `skillet.flip`, `skillet.sizzle`, `grill.flare`, and `grill.sizzle`. Keep their idea and timing, and only get rid of the static.
    - `grill.flip`: the tinkling is too whimsical and has nothing to do with the action. Drop the ringing tongs. Use one short, dull scrape of iron and the food landing on the bars with a soft slap and a few dry crackles. Nothing may ring.
    - `skillet.pour_oil`: the glug at the start is good, so keep it. The rest is too splashy. End with one or two more, smaller glugs, thick and slow like oil, with no splash.
    - `skillet.done`: it sounds the same as everything else. Let the frying die away instead: four or five crackles that get slower, lower, and quieter, and then one soft knock of iron as the food is lifted out.
    - `skillet.spit`: too wet. Only dry, crisp pops of hot fat, sharp and uneven, without bubbles or drops.
  - **Notes:**

- [ ] **SND-002: Stockpot**
  - **Make:** A heavy iron pot of soup.
  - **Events:**
    - `stockpot.add`: an ingredient plops into thick broth. No big splash.
    - `stockpot.simmer`: low, lazy bubbling. It plays every 3 seconds while cooking, so make it 2 to 3 seconds long with soft ends. Quiet.
    - `stockpot.boil`: the pot is asking for a stir: a fast, rolling boil with the lid-rattling energy of a pot about to boil over. It plays once a second until the player stirs, so keep it to about 1 second.
    - `stockpot.stir`: a wooden spoon goes once around the inside of the pot, knocking softly against the iron.
    - `stockpot.done`: the soup comes to rest, deep and content. It says that dinner is ready.
    - `stockpot.serve`: thick soup is poured into a bowl. The same sound plays for bottles.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/stockpot/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/stockpot.py`
  - **Reference:** `sounds/liquid/` and `sounds/block/brewing_stand/`.
  - **Done when:** With eyes closed, a simmer and a hard boil can't be confused.
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user heard four of these.
    - `stockpot.add`: too much static. One deep, round plop into thick soup and one or two small bubbles after it.
    - `stockpot.boil`: too much static, and not bubbly enough. Many clear, round bubbles of different sizes that overlap quickly, with a dull rattle of the lid. You should be able to hear single bubbles.
    - `stockpot.done`: the user doesn't like it. Start over without the steam: two or three slow, deep blubs that come to rest, and then the lid settles with a soft, dull clunk.
    - `stockpot.serve`: too splashy, and the ding at the end has to go. Three or four thick glugs into a bowl that rise a little in pitch as it fills. Nothing rings.
    - `stockpot.simmer` and `stockpot.stir`: no comment from the user yet. Get rid of the static and keep the idea.
  - **Notes:**

- [ ] **SND-003: Brick oven**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user approved `brick_oven.done`, and its picture is clean, so leave its files as they are. The others haven't been judged one by one. Get rid of their static and keep the idea.
  - **Notes:**

- [ ] **SND-004: Counter and knife**
  - **Make:** Preparing food on a stone counter.
  - **Events:**
    - `kitchen_counter.cut`: one confident chop through something crisp, ending in a knock on the board. Players chop two to four times in a row.
    - `kitchen_counter.knead`: one push into soft dough: a low, dull press with a little stretch and no squelch. Players knead four times in a row.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/kitchen_counter/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/kitchen_counter.py`
  - **Reference:** `sounds/block/pumpkin/` and `sounds/block/honeyblock/`.
  - **Done when:** Four chops in a row sound like someone cooking, not like one recording repeated.
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

- [ ] **SND-005: Millstone, churn, and press**
  - **Make:** Simple wooden and stone machines worked by hand. Players hold the button, so each stroke plays up to five times a second and must blend into the next.
  - **Events:**
    - `millstone.turn`: a quarter turn: stone rolls on stone with grain crunching between. About 0.4 seconds.
    - `butter_churn.stroke`: one stroke of the plunger: a wooden knock and a thick slosh. About 0.3 seconds.
    - `cheese_press.turn`: one turn of a wooden screw: a short, dry creak that ends in a soft squeeze. About 0.4 seconds.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/millstone/`, `assets/pasture_pantry/sounds/butter_churn/`, and `assets/pasture_pantry/sounds/cheese_press/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/machines.py`
  - **Reference:** `sounds/block/grindstone/` and `sounds/block/barrel/`.
  - **Done when:** Playing one five times a second for ten seconds sounds like steady work, not like a machine gun.
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

- [ ] **SND-006: Everyday kitchen sounds**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

- [ ] **SND-007: Butchery**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

- [ ] **SND-008: Ducks**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound. CC0 recordings are allowed now, and real birds are probably better than a script for the voices. Follow the [rules for them](STYLE.md#where-sounds-come-from).
  - **Notes:**

- [ ] **SND-009: Turkeys**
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
  - **Redo:** The user allows CC0 recordings now, so your question is settled. Use real recordings for the voices, above all the gobble, and follow the [rules for them](STYLE.md#where-sounds-come-from). Everything else in this task had static: build it again after [No static](STYLE.md#no-static), and look at the picture of every file.
  - **Notes:**

- [ ] **SND-010: Quail**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound. CC0 recordings are allowed now, and real birds are probably better than a script for the voices. Follow the [rules for them](STYLE.md#where-sounds-come-from).
  - **Notes:**

- [ ] **SND-011: Deer**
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
  - **Redo:** The user allows CC0 recordings now, so your question is settled. Use real recordings for the bleats of deer and fawns, and for the snort if the script doesn't sound alive. Follow the [rules for them](STYLE.md#where-sounds-come-from). Everything else in this task had static: build it again after [No static](STYLE.md#no-static), and look at the picture of every file.
  - **Notes:**

- [ ] **SND-012: Crab**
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
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

- [ ] **SND-013: Crab trap**
  - **Make:** Sounds of a wooden trap in shallow water. The player stands above the water when they hear them.
  - **Events:**
    - `crab_trap.bait`: something soft goes through the net, with a small plop. Up to four in a row, so keep it short. Make two.
    - `crab_trap.catch`: a quick splash and a rattle of the frame, which tells a player nearby that something went in. It happens every few minutes, so it should be nice to notice but never startling. Make two.
    - `crab_trap.take`: the trap is lifted, water runs out, and wet things tumble into your hands. A small reward. Under 1 second.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/crab_trap/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/crab_trap.py`
  - **Reference:** `sounds/entity/bobber/` and `sounds/item/bucket/`.
  - **Done when:** You can tell with your eyes closed whether bait went in or something was caught.
  - **Redo:** Everything in this task has static. Build it again after [No static](STYLE.md#no-static), and look at the picture of every file. The user hasn't judged these one by one. Keep the idea of each sound.
  - **Notes:**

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
  - **Make:** Light, leafy garden sounds. They sit next to `crop.pick`, which is also used for picking grapes and the fruit that hangs from trees.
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
    - `diet.wholesome`: a player has eaten many different dishes and gets extra hearts for a while. It plays when the hearts appear or grow, so a few times an hour: a short, rising, homely tune. 1 to 1.5 seconds. Make two.
    - `cookbook.open`: a thick book is opened and a page turns. Under 0.7 seconds. Make two.
  - **Files:** as many as each event needs in `assets/pasture_pantry/sounds/table/`, `sounds/diet/`, and `sounds/cookbook/`, and their entries in `sounds.json`
  - **Source:** `art/sounds/feast.py`
  - **Reference:** `sounds/block/amethyst/`, `sounds/random/levelup.ogg`, and `sounds/item/book/`.
  - **Done when:** The three rewards clearly belong together, and `table.shared` is still pleasant the tenth time in a row.
  - **Notes:**

- [ ] **ART-118: Onions in 3D**
  - **Make:** Ripening onions whose bulbs become solid, as with the tomatoes from ART-095. Keep the green, tubular leaves flat, from your textures for ART-029, and add the bulbs as cubes that push up out of the soil under the leaves. *Stage 2:* the upright leaves with small, pale bulbs that only just show. *Stage 3:* the bent, yellowing leaves over four plump, golden-brown bulbs, 3 to 4 pixels wide, that stand halfway out of the soil. Give them a papery skin with a few darker stripes and a lighter tip. Paint out the flat bulbs, so that they aren't there twice.
  - **Files:** `assets/pasture_pantry/models/block/onions_3d_stage2.json`, `assets/pasture_pantry/models/block/onions_3d_stage3.json`, `assets/pasture_pantry/textures/block/onions_3d.png`. These are new files. Don't change the flat ones. Stages 0 and 1 stay as they are.
  - **Source:** `art/blockbench/onions_3d.bbmodel`
  - **Size:** The planes keep vanilla's crop shape, as in the flat stages: four upright planes of 16×16, at X 4 and 12 and at Z 4 and 12, from Y -1 to 15. The soil is at Y -1. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 4 cubes, one for each bulb, placed where the planes cross so that the leaves grow out of them. Sink them into the soil by going a little below Y -1. Leave out every face that can't be seen, such as the bottoms. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/onions_stage2.png` and `onions_stage3.png`. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** The bulbs clearly sit in the soil and don't float on it, ripe onions can be told from stage 2 at ten blocks, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-119: Garlic in 3D**
  - **Make:** The same for garlic, from your textures for ART-031. *Stage 2:* the blue-green leaves with small, white bulbs that only just show. *Stage 3:* the leaves with dry, yellow tips over four white bulbs with a touch of purple, 3 pixels wide and narrower at the top. Hint at the cloves with darker lines in the texture. Paint out the flat bulbs.
  - **Files:** `assets/pasture_pantry/models/block/garlic_crop_3d_stage2.json`, `assets/pasture_pantry/models/block/garlic_crop_3d_stage3.json`, `assets/pasture_pantry/textures/block/garlic_crop_3d.png`. These are new files. Don't change the flat ones. Stages 0 and 1 stay as they are.
  - **Source:** `art/blockbench/garlic_crop_3d.bbmodel`
  - **Size:** The planes keep vanilla's crop shape, as in the flat stages: four upright planes of 16×16, at X 4 and 12 and at Z 4 and 12, from Y -1 to 15. The soil is at Y -1. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 4 cubes, one for each bulb, placed where the planes cross. Sink them into the soil by going a little below Y -1. Leave out every face that can't be seen, such as the bottoms. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/garlic_crop_stage2.png` and `garlic_crop_stage3.png`, and the onions from ART-118, which grow in the next row. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** It can't be mistaken for the onions from ART-118 at ten blocks, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-120: Cabbages in 3D**
  - **Make:** A cabbage with a solid head that swells inside open leaves, from your textures for ART-030. *Stage 2:* a small, tight head, about 5 pixels wide, deep inside upright leaves. *Stage 3:* a big, round head, about 8 pixels wide and 7 tall, that fills the plant. Outer leaves with pale veins stay on the flat planes and hug it from all four sides. Round the head by stacking or crossing two or three cubes, and give it the light green, veined leaves of the flat one. Paint out the flat head.
  - **Files:** `assets/pasture_pantry/models/block/cabbages_3d_stage2.json`, `assets/pasture_pantry/models/block/cabbages_3d_stage3.json`, `assets/pasture_pantry/textures/block/cabbages_3d.png`. These are new files. Don't change the flat ones. Stages 0 and 1 stay as they are.
  - **Source:** `art/blockbench/cabbages_3d.bbmodel`
  - **Size:** The planes keep vanilla's crop shape, as in the flat stages: four upright planes of 16×16, at X 4 and 12 and at Z 4 and 12, from Y -1 to 15. The soil is at Y -1. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 3 cubes for the head, which stands on the soil in the middle. It may reach through the planes a little, but no face of it may lie exactly in one, because that flickers. Leave out every face that can't be seen, such as the bottoms. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/cabbages_stage2.png`, `cabbages_stage3.png`, and `assets/pasture_pantry/textures/item/cabbage.png`. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** It reads as a round cabbage from above and from the side, not as a box, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-121: Corn in 3D**
  - **Make:** A stalk two blocks tall with chunky ears, from your textures for ART-032. Instead of vanilla's four planes, use two that cross in the middle, as with the tomatoes, so that there is one sturdy stalk that the ears can hang on. *Stage 2:* the green stalk and leaves with two slim ears that are still wrapped in green husks. *Stage 3:* the same with a brown tassel at the top and two or three fat ears, each 3 pixels wide and 5 to 6 tall, at different heights and sides. The husk is peeled back to show golden kernels, and a little brown silk sticks out at the tip. Paint out the flat ears.
  - **Files:** `assets/pasture_pantry/models/block/corn_crop_3d_stage2_bottom.json`, `assets/pasture_pantry/models/block/corn_crop_3d_stage2_top.json`, `assets/pasture_pantry/models/block/corn_crop_3d_stage3_bottom.json`, `assets/pasture_pantry/models/block/corn_crop_3d_stage3_top.json`, `assets/pasture_pantry/textures/block/corn_crop_3d.png`. These are new files. Don't change the flat ones. Stages 0 and 1 stay as they are.
  - **Source:** `art/blockbench/corn_crop_3d.bbmodel`
  - **Size:** Each half has two double-sided planes of 16×16 that cross on the diagonals, from Y -1 to 15, and the top half continues the bottom one without a gap. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 6 cubes for the two halves together, so 3 ears of 2 cubes each. Each ear stays inside its own half and touches the stalk. Leave out every face that can't be seen. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/corn_crop_stage3_bottom.png`, `corn_crop_stage3_top.png`, and `assets/pasture_pantry/textures/item/corn.png`. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** Nothing shifts where the halves meet, the ears look like corn from ten blocks away, a field of it is still easy to look into, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-122: Rice in 3D**
  - **Make:** Rice stands two blocks tall in shallow water, and only its top half changes. Keep the thin stalks flat, from your textures for ART-033, and make the grain solid. *Stage 2, top:* green stalks with two or three small, thin, green heads that still point up. *Stage 3, top:* golden stalks that bend under heavy heads of grain. Each head is a slim, drooping cluster, about 2 pixels wide and 4 to 5 long, at different heights and sides, with single grains drawn in the texture. Paint out the flat grain. The bottom halves stay as they are.
  - **Files:** `assets/pasture_pantry/models/block/rice_crop_3d_stage2_top.json`, `assets/pasture_pantry/models/block/rice_crop_3d_stage3_top.json`, `assets/pasture_pantry/textures/block/rice_crop_3d.png`. These are new files. Don't change the flat ones. Stages 0 and 1 stay as they are.
  - **Source:** `art/blockbench/rice_crop_3d.bbmodel`
  - **Size:** Two double-sided planes of 16×16 that cross on the diagonals, from Y 0 to 16. This is the shape of vanilla's `block/cross`, which the bottom half uses, so match its planes and its scale exactly. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the bottom half. At most 6 cubes, which may be tilted. Leave out every face that can't be seen. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/rice_crop_stage2_top.png`, `rice_crop_stage3_top.png`, and `rice_crop_stage3_bottom.png`, which is right below it. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** The stalks continue into the flat bottom half without a jump, the heads look heavy, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-123: Chili Peppers in 3D**
  - **Make:** The bush from ART-088 with solid peppers, as with the tomatoes from ART-095. Leaves, stems, and flowers stay flat. *Stage 2:* the bush with its white flowers and two or three small, thin, green peppers. *Stage 3:* five or six slim, shiny red peppers that hang point down at different heights and on all sides, about 2 pixels wide and 4 to 5 long, each with a tiny green cap in the texture. Some may be tilted a little. After picking, the plant goes back to stage 2, so the leaves of the two must match exactly. Paint out the flat peppers, so that they aren't there twice.
  - **Files:** `assets/pasture_pantry/models/block/chili_peppers_3d_stage2.json`, `assets/pasture_pantry/models/block/chili_peppers_3d_stage3.json`, `assets/pasture_pantry/textures/block/chili_peppers_3d.png`. These are new files. Don't change the flat ones. The other stages stay as they are.
  - **Source:** `art/blockbench/chili_peppers_3d.bbmodel`
  - **Size:** The planes keep vanilla's crop shape, as in the flat stages: four upright planes of 16×16, at X 4 and 12 and at Z 4 and 12, from Y -1 to 15. The soil is at Y -1. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 6 cubes, one for each pepper. Leave out every face that can't be seen. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/chili_peppers_stage2.png` and `chili_peppers_stage3.png`. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** The peppers look slim and pointed, not like red blocks, they can't be mistaken for tomatoes at ten blocks, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-124: Strawberries in 3D**
  - **Make:** The low plant from ART-089 with solid berries. The leaves stay flat. Only the ripe stage changes: *stage 3* has four to six plump red strawberries, about 3 pixels wide and 3 tall, that lie on the soil or hang just above it around the edge of the leaves. Each has a green cap on top and a few pale seeds in the texture. After picking, the plant goes back to the flat stage 2, so the leaves must match that one exactly. Paint out the flat berries.
  - **Files:** `assets/pasture_pantry/models/block/strawberries_3d_stage3.json`, `assets/pasture_pantry/textures/block/strawberries_3d.png`. These are new files. Don't change the flat ones. The other stages stay as they are.
  - **Source:** `art/blockbench/strawberries_3d.bbmodel`
  - **Size:** The planes keep vanilla's crop shape, as in the flat stages: four upright planes of 16×16, at X 4 and 12 and at Z 4 and 12, from Y -1 to 15. The soil is at Y -1. Shade the planes like vanilla's: `"ambientocclusion": false` in the model and `"shade_direction_override": "up"` on each plane, or they look darker than the flat stages. At most 6 cubes, one for each berry. Leave out every face that can't be seen. The texture is 32×32 or 64×64.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/strawberries_stage2.png` and `strawberries_stage3.png`. `tomatoes_3d_stage3.json`, your model from ART-095, is the example for how much is solid and how much stays flat.
  - **Done when:** The berries peek out from under the leaves on every side, read as strawberries from standing height, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-125: Fruit tree trunks**
  - **Make:** Slim trunks for our small fruit trees, about half as thick as vanilla's logs. The trees are five blocks tall: two blocks of bare trunk, and then leaves. There are two models, which all four trees share, and one bark texture for each tree. *Trunk:* a straight piece with a few knots or a slightly thicker spot, that stacks on itself without a visible seam. *Rooted:* the lowest piece, which gets wider at the bottom, with three or four short roots that run into the ground. The barks: *olive* is silvery gray, gnarled, and full of cracks; *lemon* is smooth and gray-brown with a hint of green; *apple* is a warm, scaly brown; *sweet cherry* is dark, shiny red-brown with short, pale, horizontal lines. Use one texture slot named `0`, and fill it with the apple bark. The game swaps in the others, so all four must share one layout. Players can also pick the straight piece up and build with it, so it is shown in the inventory too.
  - **Files:** `assets/pasture_pantry/models/block/fruit_trunk.json`, `assets/pasture_pantry/models/block/fruit_trunk_rooted.json`, `assets/pasture_pantry/textures/block/olive_trunk.png`, `assets/pasture_pantry/textures/block/lemon_trunk.png`, `assets/pasture_pantry/textures/block/apple_trunk.png`, `assets/pasture_pantry/textures/block/sweet_cherry_trunk.png`
  - **Source:** `art/blockbench/fruit_trunk.bbmodel`
  - **Size:** The trunk is 8×16×8 pixels, X and Z 4 to 12, and exactly that wide at the top and bottom edges so that pieces join. The roots may reach X and Z 1 to 15, no higher than Y 5. At most 8 cubes for each model. Textures are 32×32 or 64×64.
  - **Reference:** `textures/block/oak_log.png` and `textures/block/cherry_log.png` for bark, and our own `assets/pasture_pantry/textures/block/olive_leaves.png` and `lemon_leaves.png`, which are right above it. `assets/pasture_pantry/models/block/placeholder/apple_trunk_rooted.json` shows the space.
  - **Done when:** One rooted piece with three trunk pieces on top looks like one small tree trunk, the four trees can be told apart by their bark, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-126: Olives, hanging**
  - **Make:** What hangs below the leaves of the fruit tree. Players look up at it from below and click it to pick it, so it should look tempting from there. Three models that share one texture. *Bloom:* a loose cluster of tiny, cream-white flowers. *Unripe:* a twig with two or three small, bright green olives. *Ripe:* a twig with four or five plump olives that are turning from green to dark purple, with a slim silvery leaf or two. All three hang from a thin stem or twig that touches the leaves above.
  - **Files:** `assets/pasture_pantry/models/block/hanging_olives_bloom.json`, `assets/pasture_pantry/models/block/hanging_olives_unripe.json`, `assets/pasture_pantry/models/block/hanging_olives_ripe.json`, `assets/pasture_pantry/textures/block/hanging_olives.png`
  - **Source:** `art/blockbench/hanging_olives.bbmodel`
  - **Size:** Centered at X and Z 8, inside X and Z 4 to 12 and Y 6 to 16. The leaves are right above, at Y 16. At most 6 cubes for each model, and leave out every face that can't be seen. Flat crossed planes for leaves and petals don't count as cubes. The texture is 32×32.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/hanging_olives_ripe.json` shows the space. `textures/block/mangrove_propagule_hanging.png` for how vanilla hangs things from leaves, and `tomatoes_3d_stage3.json`, your model from ART-095, for solid fruit.
  - **Done when:** Blossom, unripe, and ripe can be told apart from five blocks below, the ripe one matches the fruit in the inventory, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-127: Lemons, hanging**
  - **Make:** What hangs below the leaves of the fruit tree. Players look up at it from below and click it to pick it, so it should look tempting from there. Three models that share one texture. *Bloom:* two white flowers with a yellow middle and a touch of pink on the buds. *Unripe:* one small, green lemon. *Ripe:* one or two bright yellow lemons with the typical pointed tip, about 4 pixels wide and 5 tall, with a green leaf at the stem. All three hang from a thin stem or twig that touches the leaves above.
  - **Files:** `assets/pasture_pantry/models/block/hanging_lemon_bloom.json`, `assets/pasture_pantry/models/block/hanging_lemon_unripe.json`, `assets/pasture_pantry/models/block/hanging_lemon_ripe.json`, `assets/pasture_pantry/textures/block/hanging_lemon.png`
  - **Source:** `art/blockbench/hanging_lemon.bbmodel`
  - **Size:** Centered at X and Z 8, inside X and Z 4 to 12 and Y 6 to 16. The leaves are right above, at Y 16. At most 6 cubes for each model, and leave out every face that can't be seen. Flat crossed planes for leaves and petals don't count as cubes. The texture is 32×32.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/hanging_lemon_ripe.json` shows the space. `textures/block/mangrove_propagule_hanging.png` for how vanilla hangs things from leaves, and `tomatoes_3d_stage3.json`, your model from ART-095, for solid fruit.
  - **Done when:** Blossom, unripe, and ripe can be told apart from five blocks below, the ripe one matches the fruit in the inventory, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-128: Apples, hanging**
  - **Make:** What hangs below the leaves of the fruit tree. Players look up at it from below and click it to pick it, so it should look tempting from there. Three models that share one texture. *Bloom:* a cluster of white flowers with pink edges. *Unripe:* one small, green apple. *Ripe:* one round, shiny red apple, about 5 pixels wide, with a dark stem and a leaf. It has to match vanilla's apple, `textures/item/apple.png`. All three hang from a thin stem or twig that touches the leaves above.
  - **Files:** `assets/pasture_pantry/models/block/hanging_apple_bloom.json`, `assets/pasture_pantry/models/block/hanging_apple_unripe.json`, `assets/pasture_pantry/models/block/hanging_apple_ripe.json`, `assets/pasture_pantry/textures/block/hanging_apple.png`
  - **Source:** `art/blockbench/hanging_apple.bbmodel`
  - **Size:** Centered at X and Z 8, inside X and Z 4 to 12 and Y 6 to 16. The leaves are right above, at Y 16. At most 6 cubes for each model, and leave out every face that can't be seen. Flat crossed planes for leaves and petals don't count as cubes. The texture is 32×32.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/hanging_apple_ripe.json` shows the space. `textures/block/mangrove_propagule_hanging.png` for how vanilla hangs things from leaves, and `tomatoes_3d_stage3.json`, your model from ART-095, for solid fruit.
  - **Done when:** Blossom, unripe, and ripe can be told apart from five blocks below, the ripe one matches the fruit in the inventory, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-129: Cherries, hanging**
  - **Make:** What hangs below the leaves of the fruit tree. Players look up at it from below and click it to pick it, so it should look tempting from there. Three models that share one texture. *Bloom:* a full bunch of white flowers. Keep them white and not pink, so that nobody takes the tree for vanilla's cherry tree. *Unripe:* two small, yellow-green cherries on long stems. *Ripe:* two or three dark red cherries, 2 to 3 pixels wide, on long, thin stems that meet at the top. All three hang from a thin stem or twig that touches the leaves above.
  - **Files:** `assets/pasture_pantry/models/block/hanging_cherries_bloom.json`, `assets/pasture_pantry/models/block/hanging_cherries_unripe.json`, `assets/pasture_pantry/models/block/hanging_cherries_ripe.json`, `assets/pasture_pantry/textures/block/hanging_cherries.png`
  - **Source:** `art/blockbench/hanging_cherries.bbmodel`
  - **Size:** Centered at X and Z 8, inside X and Z 4 to 12 and Y 6 to 16. The leaves are right above, at Y 16. At most 6 cubes for each model, and leave out every face that can't be seen. Flat crossed planes for leaves and petals don't count as cubes. The texture is 32×32.
  - **Reference:** `assets/pasture_pantry/models/block/placeholder/hanging_cherries_ripe.json` shows the space. `textures/block/mangrove_propagule_hanging.png` for how vanilla hangs things from leaves, and `tomatoes_3d_stage3.json`, your model from ART-095, for solid fruit.
  - **Done when:** Blossom, unripe, and ripe can be told apart from five blocks below, the ripe one matches the fruit in the inventory, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-130: Apple and sweet cherry trees**
  - **Make:** The rest of the two new trees, in the same style as the olive and lemon trees from ART-093 and ART-094. *Leaves:* a full block of leaves without any fruit or flowers. Apple is a medium, slightly warm green with round leaves; sweet cherry is darker and glossier, with longer, pointed leaves. Neither may look like vanilla's oak or pink cherry leaves. *Saplings:* a tiny apple tree with a round top, and a slimmer, taller sweet cherry. The block and the item use the same picture. *Cuttings:* a twig cut at an angle, with a few leaves and one blossom: white and pink for apple, white for sweet cherry.
  - **Files:** `assets/pasture_pantry/textures/block/apple_leaves.png`, `assets/pasture_pantry/textures/block/apple_sapling.png`, `assets/pasture_pantry/textures/block/sweet_cherry_leaves.png`, `assets/pasture_pantry/textures/block/sweet_cherry_sapling.png`, `assets/pasture_pantry/textures/item/apple_sapling.png`, `assets/pasture_pantry/textures/item/apple_cutting.png`, `assets/pasture_pantry/textures/item/sweet_cherry_sapling.png`, `assets/pasture_pantry/textures/item/sweet_cherry_cutting.png`
  - **Size:** 16×16 each. The leaves tile on all sides and have small, fully transparent holes. The others have a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/block/lemon_leaves.png`, `assets/pasture_pantry/textures/block/lemon_sapling.png`, and `assets/pasture_pantry/textures/item/lemon_cutting.png`.
  - **Done when:** All four fruit trees can be told apart by their leaves alone, and a wall of 3×3 leaves shows no seams.
  - **Notes:**

- [ ] **ART-131: Cherries and what is made from them**
  - **Make:** Four sprites. *Cherries:* two or three dark red cherries on long green stems that meet at a small leaf. *Cherry Jam:* the jar from ART-100 with deep, dark red jam and a checked cloth in dark red and white, clearly darker than Strawberry Jam. *Unbaked Cherry Pie:* a round pie with a pale lattice of raw dough over dark red cherries. *Cherry Pie:* the same pie, baked golden brown, with shiny filling between the lattice.
  - **Files:** `assets/pasture_pantry/textures/item/cherries.png`, `assets/pasture_pantry/textures/item/cherry_jam.png`, `assets/pasture_pantry/textures/item/unbaked_cherry_pie.png`, `assets/pasture_pantry/textures/item/cherry_pie.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/strawberry_jam.png`, `assets/pasture_pantry/textures/item/unbaked_pot_pie.png`, and `assets/pasture_pantry/textures/item/harvest_pot_pie.png`, and `textures/item/pumpkin_pie.png`.
  - **Done when:** Cherry Jam and Strawberry Jam can be told apart side by side, and so can the baked and the unbaked pie.
  - **Notes:**

- [ ] **ART-132: Cherry Pie, placed**
  - **Make:** The pie from ART-131 as a 3D model in a shallow ceramic pie dish: a golden, crimped edge, a woven lattice on top, and dark red cherries that show between the strips.
  - **Files:** `assets/pasture_pantry/models/block/cherry_pie.json`, `assets/pasture_pantry/textures/block/cherry_pie.png`
  - **Source:** `art/blockbench/cherry_pie.bbmodel`
  - **Size:** About 12×5×12 pixels, standing on the ground in the middle of the block. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/harvest_pot_pie.json`, which should look like it came from the same kitchen.
  - **Done when:** It matches its sprite, can't be mistaken for Harvest Pot Pie, and looks good on a plate and on the Cake Stand. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-133: Wholesome effect icon**
  - **Make:** The icon of an effect that players get for eating many different dishes. It gives extra hearts for a while, and is often shown right next to the Hearty icon from ART-027. Draw a small heart made of food: one half a green leaf with a pale vein, the other half a red tomato or apple, with a short stem at the top. Fresh, light greens and a clear red, so that it looks lighter and greener than Hearty.
  - **Files:** `assets/pasture_pantry/textures/mob_effect/wholesome.png`
  - **Size:** 18×18, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/mob_effect/hearty.png`, and `textures/mob_effect/health_boost.png`, which it must not be mistaken for.
  - **Done when:** It reads as a heart at its real size, and can be told from Hearty and from vanilla's Health Boost at a glance.
  - **Notes:**

- [ ] **ART-134: Extra hearts**
  - **Make:** Hearts for the health bar, for everything above the usual ten. They are drawn right on top of vanilla's red hearts, so that the bar doesn't need a second row: with 18 hearts, the first 8 are ours and the last 2 are red. Use vanilla's heart shape and shading in a bright plum purple, `#6e2a78` `#a044a8` `#d08ad6` from dark to light, with the same small highlight at the top left. It must be clearly lighter or darker than the red, and not only another color, so that color-blind players see it too. *Full:* the whole heart. *Half:* only the left half, and the rest is transparent, because the red heart below shows through. *Blinking:* the paler version that flashes for health that was just lost. *Hardcore:* the same four, with the eyes of vanilla's hardcore hearts. *Frame:* only the outline of the heart, in a dark plum instead of black, and transparent inside. It marks places that have room for an extra heart.
  - **Files:** `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_full.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_full_blinking.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_half.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_half_blinking.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_hardcore_full.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_hardcore_full_blinking.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_hardcore_half.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_hardcore_half_blinking.png`, `assets/pasture_pantry/textures/gui/sprites/hud/heart/extra_frame.png`
  - **Size:** 9×9 each, with a transparent background. Every colored pixel is exactly where vanilla's picture of the same name has one, or red shows around the edges.
  - **Reference:** Inside `art/reference/assets/minecraft/textures/gui/sprites/hud/heart/`: `full.png`, `half.png`, `full_blinking.png`, `half_blinking.png`, the same four with `hardcore_` in front, and `container.png` for the frame. Run `python3 tools/art_reference.py` again if the folder isn't there.
  - **Done when:** Placed over vanilla's `container.png` and `full.png`, no red shows around our full heart, and the left half of our half heart lines up with the red one. They can't be mistaken for the golden, poisoned, withered, or frozen hearts next to them.
  - **Notes:**

- [ ] **ART-135: Cow and mooshroom carcasses**
  - **Make:** Four more tidy bundles like our Cow Carcass, each rolled up in its own hide: no head, legs, tail, horns, or blood. Use the cow's model exactly as it is, with the same twine, and paint a new hide on its texture. *Warm cow:* smooth reddish brown with soft, darker vertical streaks and no white. *Cold cow:* thick, shaggy orange-brown fur, with long strands that hang down in uneven tips and darker brown between them. *Red mooshroom:* deep red with uneven, pale gray patches. *Brown mooshroom:* soft, dull brown with paler tan patches. Each mooshroom also has one small mushroom of its own color tucked under the upper twine on the front, made of two or three extra cubes. The sprites are the Cow Carcass sprite with the new hide, and the mooshrooms' sprites show the mushroom too.
  - **Files:** `assets/pasture_pantry/models/block/warm_cow_carcass.json`, `assets/pasture_pantry/textures/block/warm_cow_carcass.png`, `assets/pasture_pantry/textures/item/warm_cow_carcass.png`, `assets/pasture_pantry/models/block/cold_cow_carcass.json`, `assets/pasture_pantry/textures/block/cold_cow_carcass.png`, `assets/pasture_pantry/textures/item/cold_cow_carcass.png`, `assets/pasture_pantry/models/block/red_mooshroom_carcass.json`, `assets/pasture_pantry/textures/block/red_mooshroom_carcass.png`, `assets/pasture_pantry/textures/item/red_mooshroom_carcass.png`, `assets/pasture_pantry/models/block/brown_mooshroom_carcass.json`, `assets/pasture_pantry/textures/block/brown_mooshroom_carcass.png`, `assets/pasture_pantry/textures/item/brown_mooshroom_carcass.png`
  - **Source:** `art/blockbench/warm_cow_carcass.bbmodel`, `art/blockbench/cold_cow_carcass.bbmodel`, `art/blockbench/red_mooshroom_carcass.bbmodel`, `art/blockbench/brown_mooshroom_carcass.bbmodel`, all started from `art/blockbench/cow_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. The bundle keeps the size and place it has in `cow_carcass.json`. The mushroom may stick out of the front by up to 2 (to Z 2), and nothing else may.
  - **Reference:** Our own `assets/pasture_pantry/models/block/cow_carcass.json`, `assets/pasture_pantry/textures/block/cow_carcass.png`, and `assets/pasture_pantry/textures/item/cow_carcass.png`. For colors only, `textures/entity/cow/cow_warm.png`, `cow_cold.png`, `mooshroom_red.png`, and `mooshroom_brown.png` in the same folder.
  - **Done when:** All five bundles can be told apart across a room and as sprites, and they clearly belong to one set. The brown mooshroom can't be mistaken for the warm cow.
  - **Notes:**

- [ ] **ART-136: Pig carcasses**
  - **Make:** Two more bundles like our Pig Carcass, with its model exactly as it is, the same twine, and a new hide on its texture. *Warm pig:* rusty orange with a darker red-brown band down the middle of the back. *Cold pig:* covered in short, curly, pale golden wool, with a little tan skin between the curls. Don't make it look like the sheep: its wool is yellower and in smaller, tighter curls. The sprites are the Pig Carcass sprite with the new hide.
  - **Files:** `assets/pasture_pantry/models/block/warm_pig_carcass.json`, `assets/pasture_pantry/textures/block/warm_pig_carcass.png`, `assets/pasture_pantry/textures/item/warm_pig_carcass.png`, `assets/pasture_pantry/models/block/cold_pig_carcass.json`, `assets/pasture_pantry/textures/block/cold_pig_carcass.png`, `assets/pasture_pantry/textures/item/cold_pig_carcass.png`
  - **Source:** `art/blockbench/warm_pig_carcass.bbmodel`, `art/blockbench/cold_pig_carcass.bbmodel`, both started from `art/blockbench/pig_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. The shape is the same as in `pig_carcass.json`.
  - **Reference:** Our own `assets/pasture_pantry/models/block/pig_carcass.json`, `assets/pasture_pantry/textures/block/pig_carcass.png`, and `assets/pasture_pantry/textures/item/pig_carcass.png`. For colors only, `textures/entity/pig/pig_warm.png` and `pig_cold.png`.
  - **Done when:** The warm pig can't be mistaken for the cold cow from ART-135, or the cold pig for a white or yellow sheep.
  - **Notes:**

- [ ] **ART-137: Sheep carcasses in every color**
  - **Make:** Our Sheep Carcass again, in a form that the game can color like a living sheep. The game multiplies the wool with one of 16 colors, so you only make it once. *Fleece:* the same model and the same thick curls, but the wool is pure white to light gray, with no cream or any other color in it. Give every face of the seven parts named "Folded hide" `"tintindex": 0`, and give the twine none, so that it keeps its color. *Shorn:* the same model for a sheep without its wool, with no tint at all: smooth, warm tan skin with a few short white tufts left behind. *Sprites:* the fleece needs two, which the game lays on top of each other. `sheep_carcass_wool.png` has only the wool and its outline, in white and grays. `sheep_carcass_twine.png` has only the twine and its loop, in their normal colors, and the rest is transparent. Together they look like today's Sheep Carcass sprite. The shorn one is a normal sprite.
  - **Files:** `assets/pasture_pantry/models/block/sheep_carcass_fleece.json`, `assets/pasture_pantry/textures/block/sheep_carcass_fleece.png`, `assets/pasture_pantry/textures/item/sheep_carcass_wool.png`, `assets/pasture_pantry/textures/item/sheep_carcass_twine.png`, `assets/pasture_pantry/models/block/shorn_sheep_carcass.json`, `assets/pasture_pantry/textures/block/shorn_sheep_carcass.png`, `assets/pasture_pantry/textures/item/shorn_sheep_carcass.png`
  - **Source:** `art/blockbench/sheep_carcass_fleece.bbmodel`, `art/blockbench/shorn_sheep_carcass.bbmodel`, both started from `art/blockbench/sheep_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. The shape is the same as in `sheep_carcass.json`.
  - **Reference:** Our own `assets/pasture_pantry/models/block/sheep_carcass.json`, `assets/pasture_pantry/textures/block/sheep_carcass.png`, and `assets/pasture_pantry/textures/item/sheep_carcass.png`, which these replace. `textures/entity/sheep/sheep_wool.png` shows how light the gray should be, and `textures/entity/sheep/sheep.png` has the skin.
  - **Done when:** Multiplied with `#E6E6E6`, `#BEA22D`, `#84221C`, and `#151518`, the wool looks white, yellow, red, and black, and the curls still show in all four, even in black. The twine stays golden. The shorn one can't be mistaken for a pig.
  - **Notes:**

- [ ] **ART-138: Chicken carcasses**
  - **Make:** The three chickens as small, tidy bundles, each as a 3D model, and sprites for the two that don't have one yet. They follow our Chicken Carcass sprite: cream paper tied with a cross of twine, open at the top to show a plump, pale golden breast, with feathers tucked under the twine. No head, feet, or blood. The three models have the same shape, and only the feathers differ, big enough to tell them apart. *Plain chicken:* one white feather. *Warm chicken:* one broad feather in bright golden orange with darker orange bars. *Cold chicken:* two fluffy feathers in slate blue-gray with a violet tint.
  - **Files:** `assets/pasture_pantry/models/block/chicken_carcass.json`, `assets/pasture_pantry/textures/block/chicken_carcass.png`, `assets/pasture_pantry/models/block/warm_chicken_carcass.json`, `assets/pasture_pantry/textures/block/warm_chicken_carcass.png`, `assets/pasture_pantry/models/block/cold_chicken_carcass.json`, `assets/pasture_pantry/textures/block/cold_chicken_carcass.png`, `assets/pasture_pantry/textures/item/warm_chicken_carcass.png`, `assets/pasture_pantry/textures/item/cold_chicken_carcass.png`
  - **Source:** `art/blockbench/chicken_carcass.bbmodel`, `art/blockbench/warm_chicken_carcass.bbmodel`, `art/blockbench/cold_chicken_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each bundle is about 7 wide, 8 high, and 6 deep: X 4.5–11.5, Y 4–12, and Z 6–12. The back is flat and lies exactly at Z 12. Feathers may stick out by up to 1.5 to the sides and the front. It is only ever seen lying on its back on a butcher's block, at a bit more than half size, so the front (north) is what players see from above. No hanging loop, because small carcasses don't go on a hook. No more than about 12 cubes each.
  - **Reference:** Our own `assets/pasture_pantry/models/block/cow_carcass.json` for the twine and how simple the shape is, and `assets/pasture_pantry/textures/item/chicken_carcass.png`, `assets/pasture_pantry/textures/item/duck_carcass.png`, and `assets/pasture_pantry/textures/item/turkey_carcass.png`. For colors only, `textures/entity/chicken/chicken_warm.png` and `chicken_cold.png`.
  - **Done when:** Each model matches its sprite. All three chickens, the duck, and the turkey can be told apart at normal inventory size. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-139: Rabbit carcasses**
  - **Make:** Eight small bundles, one for every kind of rabbit, each as a sprite and a 3D model. They keep the slim shape, the twine, and the sprig of green herbs from our Rabbit Carcass, but are wrapped in the rabbit's own fur instead of paper, because that is the only way to tell them apart. No pink meat shows, and there are no ears, feet, or tail. The eight models have the same shape, and only the texture differs. *Brown* replaces today's `rabbit_carcass.png`: warm medium brown with a little lighter brown. *White:* clean, cool white with pale gray shading. *Black:* near black with dark gray highlights. *Black and white:* white with two or three big black spots. *Gold:* pale creamy yellow. *Salt and pepper:* gray-green brown, flecked with cream. *Toast:* the top half black and the bottom half white, with a soft gray line between them. *Killer rabbit:* white with a faint pink tint, and tied with dark red twine instead of golden.
  - **Files:** `assets/pasture_pantry/models/block/rabbit_carcass.json`, `assets/pasture_pantry/textures/block/rabbit_carcass.png`, `assets/pasture_pantry/models/block/white_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/white_rabbit_carcass.png`, `assets/pasture_pantry/models/block/black_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/black_rabbit_carcass.png`, `assets/pasture_pantry/models/block/spotted_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/spotted_rabbit_carcass.png`, `assets/pasture_pantry/models/block/gold_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/gold_rabbit_carcass.png`, `assets/pasture_pantry/models/block/salt_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/salt_rabbit_carcass.png`, `assets/pasture_pantry/models/block/toast_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/toast_rabbit_carcass.png`, `assets/pasture_pantry/models/block/killer_rabbit_carcass.json`, `assets/pasture_pantry/textures/block/killer_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/rabbit_carcass.png`, `assets/pasture_pantry/textures/item/white_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/black_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/spotted_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/gold_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/salt_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/toast_rabbit_carcass.png`, `assets/pasture_pantry/textures/item/killer_rabbit_carcass.png`
  - **Source:** `art/blockbench/rabbit_carcass.bbmodel`, `art/blockbench/white_rabbit_carcass.bbmodel`, `art/blockbench/black_rabbit_carcass.bbmodel`, `art/blockbench/spotted_rabbit_carcass.bbmodel`, `art/blockbench/gold_rabbit_carcass.bbmodel`, `art/blockbench/salt_rabbit_carcass.bbmodel`, `art/blockbench/toast_rabbit_carcass.bbmodel`, `art/blockbench/killer_rabbit_carcass.bbmodel`
  - **Size:** 32×32 textures for the models and 16×16 for the sprites. Each bundle is about 6 wide, 9 high, and 5 deep: X 5–11, Y 3.5–12.5, and Z 7–12. The back is flat and lies exactly at Z 12. The herbs may stick out by up to 1.5 to the sides and the front. It is only ever seen lying on its back on a butcher's block, at a bit more than half size, so the front (north) is what players see from above. No hanging loop, because small carcasses don't go on a hook. No more than about 12 cubes each.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/rabbit_carcass.png` for the shape, the twine, and the herbs, and `assets/pasture_pantry/models/block/cow_carcass.json` for how simple the model is. For colors only, the files in `textures/entity/rabbit/`, where the killer rabbit is `rabbit_caerbannog.png` and the black and white one is `rabbit_white_splotched.png`.
  - **Done when:** Each model matches its sprite, and all eight can be told apart side by side at normal inventory size. White, gold, and the killer rabbit are the hardest, so compare those first. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-140: Duck and turkey carcasses, placed**
  - **Make:** 3D models of two bundles that so far only have sprites, which stay as they are: our Duck Carcass and our Turkey Carcass. Match each sprite's wrapping, twine, and feathers. The turkey is clearly the biggest of the birds.
  - **Files:** `assets/pasture_pantry/models/block/duck_carcass.json`, `assets/pasture_pantry/textures/block/duck_carcass.png`, `assets/pasture_pantry/models/block/turkey_carcass.json`, `assets/pasture_pantry/textures/block/turkey_carcass.png`
  - **Source:** `art/blockbench/duck_carcass.bbmodel`, `art/blockbench/turkey_carcass.bbmodel`
  - **Size:** 32×32 textures. The duck is about 7 wide, 8 high, and 6 deep: X 4.5–11.5, Y 4–12, and Z 6–12. The turkey is about 9 wide, 11 high, and 8 deep: X 3.5–12.5, Y 2.5–13.5, and Z 4–12. The back of both is flat and lies exactly at Z 12. Feathers may stick out by up to 1.5 to the sides, and by up to 1.5 to the front of the duck. It is only ever seen lying on its back on a butcher's block, at a bit more than half size, so the front (north) is what players see from above. No hanging loop, because small carcasses don't go on a hook. No more than about 12 cubes each.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/duck_carcass.png` and `assets/pasture_pantry/textures/item/turkey_carcass.png`, and the chicken models from ART-138, which should look like one set with these.
  - **Done when:** Each model matches its sprite, and nobody mistakes the duck for a chicken. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-141: Apple Berry Cobbler, new sprite**
  - **Make:** Draw the inventory sprite again, so that it shows the same dish as the placed model, which was redesigned with ice cream. Use the same bowl, the same golden biscuit topping and red berry filling, and the same scoop of ice cream in the same place. Anyone who puts it on a plate should recognize what they were holding.
  - **Files:** `assets/pasture_pantry/textures/item/apple_berry_cobbler.png`. It replaces the old sprite.
  - **Size:** 16×16
  - **Reference:** Our own `assets/pasture_pantry/models/block/apple_berry_cobbler.json` and `assets/pasture_pantry/textures/block/apple_berry_cobbler.png` are what it has to match. Take the colors from there. `assets/pasture_pantry/textures/item/strawberry_shortcake.png` shows how our other desserts are drawn.
  - **Done when:** Sprite and model are clearly the same dessert, and the ice cream can be seen at inventory size.
  - **Notes:**

- [ ] **ART-142: Cooked Rice**
  - **Make:** A simple bowl of steamed white rice, as a sprite and as a small 3D model. The rice is a soft, rounded mound that rises a little above the rim, warm white with a few pale gray-blue shadows between the grains. It has no toppings. It should look plain but fresh and fluffy, and not like milk, mashed potato, or snow.
  - **Files:** `assets/pasture_pantry/textures/item/cooked_rice.png`, `assets/pasture_pantry/models/block/cooked_rice.json`, `assets/pasture_pantry/textures/block/cooked_rice.png`
  - **Source:** `art/blockbench/cooked_rice.bbmodel`
  - **Size:** The sprite is 16×16. The model has the same bowl, size, and position as Kimchi Fried Rice from ART-105, and its texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/kimchi_fried_rice.json` and `assets/pasture_pantry/textures/item/kimchi_fried_rice.png`, which are the same kind of thing. `assets/pasture_pantry/textures/item/rice.png` is the uncooked grain, and must stay easy to tell apart.
  - **Done when:** The sprite reads as a bowl of rice at inventory size, the model matches it on a plate, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-143: Milk and butter on the churn**
  - **Make:** Two small models that the game lays over your butter churn, to show what is inside. The churn itself doesn't change. *Milk:* fresh, creamy white milk that has splashed onto the lid, with a small puddle in front of the plunger's hole and two or three thick drips running down the front. *Butter:* soft, pale yellow lumps of butter pushed up at the edge of the lid, two or three of them, with rounded corners. Both can be there at the same time, so they must not touch each other.
  - **Files:** `assets/pasture_pantry/models/block/butter_churn_milk.json`, `assets/pasture_pantry/models/block/butter_churn_butter.json`, `assets/pasture_pantry/textures/block/butter_churn_contents.png`
  - **Source:** `art/blockbench/butter_churn_contents.bbmodel`
  - **Size:** One shared 16×16 or 32×32 texture, and at most 5 cubes for each model. The churn's lid is at Y 14. Milk goes on the front half (north, Z below 8), with its drips just outside the staves, and butter on the back half (Z above 8.5). Leave X and Z 7 to 9 free from Y 14 upward, because the plunger moves there. Include only the milk or the butter, not the churn. No face may lie in exactly the same plane as one of the churn's.
  - **Reference:** Our own `assets/pasture_pantry/models/block/butter_churn.json` and `butter_churn_plunger.json`, which they go on. `assets/pasture_pantry/models/block/placeholder/butter_churn_milk.json` and `butter_churn_butter.json` show the space. Use the yellow of `assets/pasture_pantry/textures/item/butter.png`.
  - **Done when:** From five blocks away, anyone can tell an empty churn, one with milk, one with butter, and one with both, and it still looks tidy and tasty. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-144: Millstone arm**
  - **Make:** The wooden arm that an animal drags to turn the millstone. It appears when an animal is tied to the stone, and turns with it, so players see it from all sides and from above. The user wants it to look as good as possible. It is a sturdy, hand-hewn beam that grows out of the turning stone, a little thicker at the stone and slimmer toward the end, held in place by an iron strap or a wooden wedge. At its end is an iron band with a ring, where the lead is tied. Keep it simple, heavy, and old, like a real horse mill, and make it look like one piece with your millstone.
  - **Files:** `assets/pasture_pantry/models/block/millstone_arm.json`, `assets/pasture_pantry/textures/block/millstone_arm.png`
  - **Source:** `art/blockbench/millstone_arm.bbmodel`
  - **Size:** The arm points east, along X, and is centered on Z 8. It starts inside the turning stone at X 9 and ends at X 25.5, which is past the edge of the block and meant to be. It stays within Y 12 to 15 and Z 6.75 to 9.25. The ring is centered at X 25, Y 13, and Z 8, because the game draws the lead from exactly there. It turns around X 8 and Z 8. The top of the turning stone is at Y 12, and its short peg stands at X 10.5 to 12, Y 12 to 16, and Z 7.25 to 8.75, right where the beam starts. Let the beam grip that peg, as if it were fastened to it. No face may lie in exactly the same plane as one of the stone's. At most 10 cubes and a 32×32 or 64×64 texture.
  - **Reference:** Our own `assets/pasture_pantry/models/block/millstone.json` and `millstone_wheel.json`, which it belongs to. `assets/pasture_pantry/models/block/placeholder/millstone_arm.json` shows the space. `textures/block/stripped_spruce_log.png` for the wood, and `textures/block/iron_chain.png` for the iron.
  - **Done when:** It looks fastened to the stone and not stuck into it, the ring can be seen from a few blocks away, and the gallery shows no red problems.
  - **Notes:**

- [ ] **ART-145: Dishes with cheese, quail eggs, and venison**
  - **Make:** Seven sprites. *French Onion Soup:* a wooden bowl of dark brown broth, almost covered by a slice of toast with melted golden cheese that runs over the rim in one or two strings. *Unbaked Macaroni:* a wooden bowl of pale, cream-colored macaroni with small, still solid bits of cheese on top. *Baked Macaroni:* the same bowl with a bubbling, golden brown crust, and a few curved noodles showing at the edge. *Scotch Eggs:* one whole egg in a crisp brown crust, and in front of it one cut in half, with a ring of sausage, white, and a bright yolk. *Pickled Quail Eggs:* three small peeled eggs, stained pink by beetroot, one of them cut open to show its yellow yolk. *Hunter's Stew:* a wooden bowl of thick, dark brown stew with chunks of meat, slices of mushroom, and a little orange carrot. *Venison Steak with Cherry Sauce:* a thick, seared steak, pink at the cut edge, with glossy dark red sauce and two cherries on top, and no bowl or plate.
  - **Files:** `assets/pasture_pantry/textures/item/french_onion_soup.png`, `assets/pasture_pantry/textures/item/unbaked_macaroni.png`, `assets/pasture_pantry/textures/item/baked_macaroni.png`, `assets/pasture_pantry/textures/item/scotch_eggs.png`, `assets/pasture_pantry/textures/item/pickled_quail_eggs.png`, `assets/pasture_pantry/textures/item/hunters_stew.png`, `assets/pasture_pantry/textures/item/venison_steak_with_cherry_sauce.png`
  - **Size:** 16×16 each, with a transparent background.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/borscht.png`, `farmhouse_chili.png`, and `uncooked_roast.png` for the bowls and the style. `aged_cheese.png`, `quail_egg.png`, `cooked_venison.png`, and `cherries.png` are what goes into them.
  - **Done when:** Each can be told apart at inventory size, also from the older dishes: the stew from Farmhouse Chili and vanilla's rabbit stew, the steak from plain Cooked Venison, and baked from unbaked macaroni by color alone.
  - **Notes:**

- [ ] **ART-146: French Onion Soup, placed**
  - **Make:** The dish from ART-145 as a small 3D model for plates and platters: a wooden bowl of dark broth with a thick slice of toast lying in it, and melted golden cheese over the toast that hangs over the rim in one or two places.
  - **Files:** `assets/pasture_pantry/models/block/french_onion_soup.json`, `assets/pasture_pantry/textures/block/french_onion_soup.png`
  - **Source:** `art/blockbench/french_onion_soup.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `farmhouse_chili.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-147: Baked Macaroni, placed**
  - **Make:** The dish from ART-145 as a small 3D model for plates and platters: a wooden bowl with a slightly domed, golden brown cheese crust, and a few curved noodles sticking out at the edge.
  - **Files:** `assets/pasture_pantry/models/block/baked_macaroni.json`, `assets/pasture_pantry/textures/block/baked_macaroni.png`
  - **Source:** `art/blockbench/baked_macaroni.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `farmhouse_chili.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-148: Hunter's Stew, placed**
  - **Make:** The dish from ART-145 as a small 3D model for plates and platters: a wooden bowl of thick, dark brown stew, with raised chunks of meat, a few slices of mushroom, and pieces of carrot and potato.
  - **Files:** `assets/pasture_pantry/models/block/hunters_stew.json`, `assets/pasture_pantry/textures/block/hunters_stew.png`
  - **Source:** `art/blockbench/hunters_stew.bbmodel`
  - **Size:** The same bowl, size, and position as Borscht from ART-018, so that they look like one set of dishes. The texture is 64×64.
  - **Reference:** Our own `assets/pasture_pantry/models/block/borscht.json` and `farmhouse_chili.json`, which are the same kind of thing.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

- [ ] **ART-149: Venison Steak with Cherry Sauce, placed**
  - **Make:** The dish from ART-145 as a small 3D model for plates and platters: a thick, seared steak with a pink cut edge, a puddle of glossy dark red sauce that runs down one side, and two whole cherries on top. No bowl and no plate, because it lies on ours.
  - **Files:** `assets/pasture_pantry/models/block/venison_steak_with_cherry_sauce.json`, `assets/pasture_pantry/textures/block/venison_steak_with_cherry_sauce.png`
  - **Source:** `art/blockbench/venison_steak_with_cherry_sauce.bbmodel`
  - **Size:** About 10 wide, 4 high, and 8 deep, centered on X and Z 8 and standing on Y 0. At most 12 cubes, and a 32×32 or 64×64 texture.
  - **Reference:** Our own `assets/pasture_pantry/textures/item/cooked_venison.png` for the meat and `cherries.png` for the fruit. `assets/pasture_pantry/models/block/borscht.json` shows how big a dish is.
  - **Done when:** It matches its sprite, and looks good on a plate and on a serving platter. The gallery shows no red problems.
  - **Notes:**

## Paused

Nothing is paused right now. Work that the user can't review for a while goes here, with a line that says what it is and until when. Astra skips it, whatever its mark says, and changes nothing about it. Opus moves it back to **To do** when the user says so.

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
- **ART-027: Hearty effect icon** `assets/pasture_pantry/textures/mob_effect/hearty.png`
- **ART-052: Grilled Cheese** `assets/pasture_pantry/textures/item/grilled_cheese.png`
- **ART-070: Hanging Hook, inventory picture** `assets/pasture_pantry/textures/item/hanging_hook.png`
- **ART-072: Duck items** `assets/pasture_pantry/textures/item/duck_egg.png`, `assets/pasture_pantry/textures/item/raw_duck.png`, `assets/pasture_pantry/textures/item/cooked_duck.png`, `assets/pasture_pantry/textures/item/duck_carcass.png`, `assets/pasture_pantry/textures/item/duck_spawn_egg.png`
- **ART-074: Turkey items** `assets/pasture_pantry/textures/item/raw_turkey.png`, `assets/pasture_pantry/textures/item/cooked_turkey.png`, `assets/pasture_pantry/textures/item/turkey_carcass.png`, `assets/pasture_pantry/textures/item/uncooked_turkey.png`, `assets/pasture_pantry/textures/item/turkey_spawn_egg.png`
- **ART-075: Roast Turkey** `assets/pasture_pantry/models/block/roast_turkey.json`, `assets/pasture_pantry/textures/block/roast_turkey.png`, `assets/pasture_pantry/textures/item/roast_turkey.png`
- **ART-077: Quail items** `assets/pasture_pantry/textures/item/quail_egg.png`, `assets/pasture_pantry/textures/item/raw_quail.png`, `assets/pasture_pantry/textures/item/cooked_quail.png`, `assets/pasture_pantry/textures/item/quail_spawn_egg.png`
- **ART-079: Venison and deer spawn egg** `assets/pasture_pantry/textures/item/raw_venison.png`, `assets/pasture_pantry/textures/item/cooked_venison.png`, `assets/pasture_pantry/textures/item/deer_spawn_egg.png`
- **ART-080: Deer Carcass and Side of Venison** `assets/pasture_pantry/models/block/deer_carcass.json`, `assets/pasture_pantry/textures/block/deer_carcass.png`, `assets/pasture_pantry/textures/item/deer_carcass.png`, `assets/pasture_pantry/models/block/side_of_venison.json`, `assets/pasture_pantry/textures/block/side_of_venison.png`, `assets/pasture_pantry/textures/item/side_of_venison.png`
- **ART-082: Crab, shrimp, and crab spawn egg** `assets/pasture_pantry/textures/item/raw_crab.png`, `assets/pasture_pantry/textures/item/cooked_crab.png`, `assets/pasture_pantry/textures/item/raw_shrimp.png`, `assets/pasture_pantry/textures/item/cooked_shrimp.png`, `assets/pasture_pantry/textures/item/crab_spawn_egg.png`
- **ART-083: Crab Trap** `assets/pasture_pantry/models/block/crab_trap.json`, `assets/pasture_pantry/models/block/crab_trap_bait.json`, `assets/pasture_pantry/models/block/crab_trap_catch.json`, `assets/pasture_pantry/textures/block/crab_trap.png`
- **ART-084: Doe** `assets/pasture_pantry/animals/doe.geo.json`, `assets/pasture_pantry/animals/doe.animation.json`, `assets/pasture_pantry/textures/entity/doe.png`
- **ART-085: Trough** `assets/pasture_pantry/models/block/trough0.json`, `assets/pasture_pantry/models/block/trough1.json`, `assets/pasture_pantry/models/block/trough2.json`, `assets/pasture_pantry/models/block/trough3.json`, `assets/pasture_pantry/textures/block/trough.png`
- **ART-086: Nest Box** `assets/pasture_pantry/models/block/nest_box0.json`, `assets/pasture_pantry/models/block/nest_box1.json`, `assets/pasture_pantry/models/block/nest_box2.json`, `assets/pasture_pantry/models/block/nest_box3.json`, `assets/pasture_pantry/textures/block/nest_box.png`
- **ART-087: Grooming Brush** `assets/pasture_pantry/textures/item/grooming_brush.png`
- **ART-088: Chili Peppers** `assets/pasture_pantry/textures/block/chili_peppers_stage0.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage1.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage2.png`, `assets/pasture_pantry/textures/block/chili_peppers_stage3.png`, `assets/pasture_pantry/textures/block/wild_chili_peppers.png`, `assets/pasture_pantry/textures/item/chili_pepper.png`, `assets/pasture_pantry/textures/item/chili_pepper_seeds.png`
- **ART-089: Strawberries** `assets/pasture_pantry/textures/block/strawberries_stage0.png`, `assets/pasture_pantry/textures/block/strawberries_stage1.png`, `assets/pasture_pantry/textures/block/strawberries_stage2.png`, `assets/pasture_pantry/textures/block/strawberries_stage3.png`, `assets/pasture_pantry/textures/block/wild_strawberries.png`, `assets/pasture_pantry/textures/item/strawberry.png`, `assets/pasture_pantry/textures/item/strawberry_seeds.png`
- **ART-090: Soybeans** `assets/pasture_pantry/textures/block/soybean_crop_stage0.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage1.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage2.png`, `assets/pasture_pantry/textures/block/soybean_crop_stage3.png`, `assets/pasture_pantry/textures/block/wild_soybeans.png`, `assets/pasture_pantry/textures/item/soybeans.png`
- **ART-091: Grapes** `assets/pasture_pantry/textures/block/wild_grapes.png`, `assets/pasture_pantry/textures/item/grapes.png`, `assets/pasture_pantry/textures/item/grape_seeds.png`
- **ART-092: Trellis** `assets/pasture_pantry/models/block/trellis0.json`, `assets/pasture_pantry/models/block/trellis1.json`, `assets/pasture_pantry/models/block/trellis2.json`, `assets/pasture_pantry/models/block/trellis3.json`, `assets/pasture_pantry/models/block/trellis4.json`, `assets/pasture_pantry/textures/block/trellis.png`
- **ART-093: Olive Tree** `assets/pasture_pantry/textures/block/olive_leaves.png`, `assets/pasture_pantry/textures/block/olive_leaves_bloom.png`, `assets/pasture_pantry/textures/block/olive_leaves_unripe.png`, `assets/pasture_pantry/textures/block/olive_leaves_ripe.png`, `assets/pasture_pantry/textures/block/olive_sapling.png`, `assets/pasture_pantry/textures/item/olive_sapling.png`, `assets/pasture_pantry/textures/item/olives.png`, `assets/pasture_pantry/textures/item/olive_cutting.png`
- **ART-094: Lemon Tree** `assets/pasture_pantry/textures/block/lemon_leaves.png`, `assets/pasture_pantry/textures/block/lemon_leaves_bloom.png`, `assets/pasture_pantry/textures/block/lemon_leaves_unripe.png`, `assets/pasture_pantry/textures/block/lemon_leaves_ripe.png`, `assets/pasture_pantry/textures/block/lemon_sapling.png`, `assets/pasture_pantry/textures/item/lemon_sapling.png`, `assets/pasture_pantry/textures/item/lemon.png`, `assets/pasture_pantry/textures/item/lemon_cutting.png`
- **ART-095: Ripe tomatoes in 3D, a test** `assets/pasture_pantry/models/block/tomatoes_3d_stage2.json`, `assets/pasture_pantry/models/block/tomatoes_3d_stage3.json`, `assets/pasture_pantry/textures/block/tomatoes_3d.png`
- **ART-096: Sprinkler** `assets/pasture_pantry/models/block/sprinkler.json`, `assets/pasture_pantry/textures/block/sprinkler.png`
- **ART-097: Scarecrow** `assets/pasture_pantry/models/block/scarecrow.json`, `assets/pasture_pantry/textures/block/scarecrow.png`, `assets/pasture_pantry/textures/item/scarecrow.png`
- **ART-098: Fermenting Crock** `assets/pasture_pantry/models/block/fermenting_crock_open.json`, `assets/pasture_pantry/models/block/fermenting_crock_closed.json`, `assets/pasture_pantry/models/block/fermenting_crock_ready.json`, `assets/pasture_pantry/textures/block/fermenting_crock.png`
- **ART-099: From the crock** `assets/pasture_pantry/textures/item/sauerkraut.png`, `assets/pasture_pantry/textures/item/kimchi.png`, `assets/pasture_pantry/textures/item/soy_sauce.png`, `assets/pasture_pantry/textures/item/cured_olives.png`
- **ART-100: Preserves** `assets/pasture_pantry/textures/item/strawberry_jam.png`, `assets/pasture_pantry/textures/item/grape_jelly.png`, `assets/pasture_pantry/textures/item/lemon_marmalade.png`
- **ART-101: Dishes from the fields** `assets/pasture_pantry/textures/item/farmhouse_chili.png`, `assets/pasture_pantry/textures/item/lemon_shrimp_pasta.png`, `assets/pasture_pantry/textures/item/kimchi_fried_rice.png`, `assets/pasture_pantry/textures/item/teriyaki_duck.png`, `assets/pasture_pantry/textures/item/sausage_and_sauerkraut.png`, `assets/pasture_pantry/textures/item/olive_focaccia.png`, `assets/pasture_pantry/textures/item/jam_toast.png`, `assets/pasture_pantry/textures/item/fruit_salad.png`, `assets/pasture_pantry/textures/item/lemonade.png`
- **ART-102: Strawberry Shortcake, and two things to bake** `assets/pasture_pantry/textures/item/unbaked_shortcake.png`, `assets/pasture_pantry/textures/item/strawberry_shortcake.png`, `assets/pasture_pantry/textures/item/unbaked_focaccia.png`
- **ART-103: Farmhouse Chili, placed** `assets/pasture_pantry/models/block/farmhouse_chili.json`, `assets/pasture_pantry/textures/block/farmhouse_chili.png`
- **ART-104: Lemon Shrimp Pasta, placed** `assets/pasture_pantry/models/block/lemon_shrimp_pasta.json`, `assets/pasture_pantry/textures/block/lemon_shrimp_pasta.png`
- **ART-105: Kimchi Fried Rice, placed** `assets/pasture_pantry/models/block/kimchi_fried_rice.json`, `assets/pasture_pantry/textures/block/kimchi_fried_rice.png`
- **ART-106: Strawberry Shortcake, placed** `assets/pasture_pantry/models/block/strawberry_shortcake.json`, `assets/pasture_pantry/textures/block/strawberry_shortcake.png`
- **ART-107: Serving Bowl** `assets/pasture_pantry/models/block/serving_bowl.json`, `assets/pasture_pantry/textures/block/serving_bowl.png`
- **ART-108: Cake Stand** `assets/pasture_pantry/models/block/cake_stand.json`, `assets/pasture_pantry/textures/block/cake_stand.png`
- **ART-109: Roasting Dish** `assets/pasture_pantry/models/block/roasting_dish.json`, `assets/pasture_pantry/textures/block/roasting_dish.png`
- **ART-110: Mug** `assets/pasture_pantry/models/block/mug.json`, `assets/pasture_pantry/models/block/mug_filled.json`, `assets/pasture_pantry/textures/block/mug.png`
- **ART-111: Dining Table** `assets/pasture_pantry/models/block/dining_table.json`, `assets/pasture_pantry/models/block/dining_table_leg.json`, `assets/pasture_pantry/models/block/dining_table_item.json`, `assets/pasture_pantry/textures/block/dining_table.png`
- **ART-112: Chair** `assets/pasture_pantry/models/block/chair.json`, `assets/pasture_pantry/textures/block/chair.png`
- **ART-113: Crab Boil** `assets/pasture_pantry/textures/item/crab_boil.png`
- **ART-114: Crab Boil, placed** `assets/pasture_pantry/models/block/crab_boil.json`, `assets/pasture_pantry/textures/block/crab_boil.png`
- **ART-115: Cookbook** `assets/pasture_pantry/textures/item/cookbook.png`
- **ART-116: Cookbook, open on a counter** `assets/pasture_pantry/models/block/cookbook.json`, `assets/pasture_pantry/textures/block/cookbook.png`
- **ART-117: Cookbook, the pages** `assets/pasture_pantry/textures/gui/cookbook.png`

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
