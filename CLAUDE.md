# Pasture & Pantry

A cozy farming and cooking mod for Fabric, inspired by Farmer's Delight. You (Opus) own the code, the design, and the organization. Astra, running in Codex, makes all models, textures, visuals, and sounds, and works only from `docs/art/QUEUE.md`. Its instructions are in `AGENTS.md`.

- `docs/DESIGN.md`: vision, decisions, and the content table. Keep it current as the user decides things.
- `docs/RECIPES.md`: every food, its recipe, and its values. The user edits it to ask for changes, so compare it with the game (`git diff` shows what is new) and apply what differs when they say to. Update it whenever a food or recipe changes in code.
- `docs/PLAN.md`: the phases. Tick items off as they are finished.
- `docs/ISSUES.md`: everything that is broken, clunky, out of place, or untested. Add to it whenever you come across something, even a small doubt, and say so in your reply. Problems in the work you are doing now get fixed, not listed. Don't fix the rest until the user picks it.
- `docs/art/QUEUE.md`: Astra's checklist.
- `docs/art/STYLE.md`: art, sound, and export rules.

## Commands

The `Makefile` wraps the everyday commands. Run `make` to list them:

```sh
make gallery     # open one page with all the art, sounds, and open issues, for the user's review
make reference   # unpack vanilla's art and sounds into art/reference/
make test FEATURE=duck   # compile and run one feature's game tests; without FEATURE it lists them
make build       # compile and run every headless game test
make run         # play the mod
make photos SCENE=ducks  # opens a game window and saves pictures in build/run/clientGameTest/screenshots
```

The system's default Java is 8. The Makefile picks the right one, but if you call `./gradlew` directly, first run `export JAVA_HOME=/usr/lib/jvm/java-27-openjdk`. To rebuild the gallery without opening a browser, run `python3 tools/art_gallery.py`.

Versions are in `gradle.properties`. Code targets Java 25. This computer has 8 GB of memory, so don't run two Minecraft or Gradle jobs at once. It has no swap either: a game window once used up the memory and took VS Code down with it. Always start jobs with `make`, which runs them through `tools/limited.sh`: they get a hard memory limit, and don't start when too little is free. If one refuses to start, tell the user what is using the memory. Don't work around the limit.

Only run the tests for the feature you are working on, not all of them. Each feature has its own test class, and `FEATURE` is the class name without `Test`, in snake_case. If a change touches code that another feature uses, run that feature's tests too. The same goes for pictures: every scene in `TablePhotoTest` has a name for `SCENE`, which also takes several, separated by commas. Run everything only when the user asks.

## Git

- Each phase in `docs/PLAN.md` gets its own branch, named like `phase-3-hearth` and started from an up-to-date `master`. It is merged into `master` when the user says so, and then deleted here and on GitHub.
- When the user asks for changes, commit them once they are finished and checked, without being asked. Push only when the user asks.
- Leave the user's own `risky_eval` setting in `.codex/config.toml` out of commits.

## Independence from other mods

The mod needs only Fabric API, and must stay that way. Don't read the code, art, or data of Farmer's Delight or any other food mod to build ours. Write our own from the design doc and vanilla. Recipes should use the shared `c:` tags where Fabric defines them, so that other mods' ingredients work; for a tag Fabric doesn't define, add our item to it.

## Adding content

1. Agree on it with the user and add a row to the content table in `docs/DESIGN.md`. Foods also get a row in `docs/RECIPES.md`.
2. Add its art tasks to the queue in the same change, using the template there. Give exact file paths, because the code will refer to them. Astra sees only the task and the style guide, so describe the look in full.
3. Write the code, recipes, tags, language entries, blockstates, `items/*.json`, and flat item models. Don't make placeholder art at a path that Astra will fill; a missing texture is expected until the task is done. If a block can't be tested without a model, put a simple stand-in made of vanilla textures in `models/block/placeholder/`, and switch the blockstate and item over when Astra's is accepted.
   Animals work the same way: the renderer reads a stand-in from `animals/placeholder/` until Astra's model and animations in `animals/` are accepted. List the animations the code plays in `ANIMATIONS` in `tools/art_gallery.py`, so that the gallery checks for them.
   A food gets a 3D model on plates by selecting on `minecraft:display_context` `none` in its `items/*.json`; no code is needed.
4. Add a game test when there is behavior to check. New test classes must be listed in `src/gametest/resources/fabric.mod.json`, or they silently don't run; check that the test count in the output is what you expect.

## Adding sounds

Sound design is paused until the user is at their regular workstation. Don't ask them to review sounds until they bring it up. Keep doing the steps below for new features, but put the `SND` tasks under **Paused** in the queue.

Code only decides when a sound plays. Never choose a sound, volume, or pitch in Java.

1. Add an event to `ModSounds` and play it with `ModSounds.play`. Name it for what happens, such as `skillet.flip`, not for what it sounds like.
2. Add it to `sounds.json` with a fitting vanilla event as a stand-in, and add its subtitle to the language file. From then on its `sounds` list belongs to Astra.
3. Add it to an `SND` task in the queue. Say when it plays, how often, and what it should feel like.

## Decisions on issues

The gallery has a tab for `docs/ISSUES.md`, where the user decides on each open issue and copies the list for you. It reads the tables, so keep their format. Rebuild the gallery after the list changes.

- **Fix it:** do what the possible fix says, or what the note says instead. If the note or the fix leaves a real choice open, ask.
- **Check it:** test or look at it yourself as far as you can, and say what only a person can judge.
- **Works fine, Leave it, Don't bother:** move it to **Settled**, with a few words on why.
- **Later:** leave it where it is.
- A note alone is an answer or an idea. Act on it, and ask if it isn't clear.

## Reviewing Astra's work

At the start of a session, look in the queue for `[x]` and `[!]` tasks.

The user reviews art in the gallery. Rebuild it, tell them it's ready, and wait for their verdict before accepting anything. The page has Approve and Redo buttons that copy feedback for you.

- `[x]`: check that every listed file exists at the right path and size, that models use the `pasture_pantry:` namespace, and look at the images yourself. If it passes and the user approves, connect it in code, move the task to **Accepted** as one line, and update the content table. If not, set it back to `[ ]` and say exactly what to fix in the task.
- For sounds, also check that the files are mono Ogg Vorbis and that `sounds.json` still has every event. You can't hear them, so the user's ears decide.
- `[!]`: answer the question by editing the task, then set it back to `[ ]`. Ask the user when it's a matter of taste.

Task numbers are never reused. Don't make or edit art or sounds yourself, even for small fixes; add a task instead.
