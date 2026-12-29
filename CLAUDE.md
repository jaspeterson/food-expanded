# Food Expanded

A Fabric mod that expands Farmer's Delight Refabricated. You (Opus) own the code, the design, and the organization. Astra, running in Codex, makes all models, textures, and visuals, and works only from `docs/art/QUEUE.md`. Its instructions are in `AGENTS.md`.

- `docs/DESIGN.md`: vision, decisions, and the content table. Keep it current as the user decides things.
- `docs/art/QUEUE.md`: Astra's checklist.
- `docs/art/STYLE.md`: art and export rules.

## Commands

The system's default Java is 8, so set `JAVA_HOME` for every Gradle command:

```sh
export JAVA_HOME=/usr/lib/jvm/java-27-openjdk
./gradlew build          # compile and run the headless game tests
./gradlew runClient      # play with the mod and Farmer's Delight
./gradlew artReference   # unpack Farmer's Delight's assets into art/reference/
```

Versions are in `gradle.properties`. Code targets Java 25.

## Adding content

1. Agree on it with the user and add a row to the content table in `docs/DESIGN.md`.
2. Add its art tasks to the queue in the same change, using the template there. Give exact file paths, because the code will refer to them. Astra sees only the task and the style guide, so describe the look in full.
3. Write the code, recipes, tags, language entries, blockstates, `items/*.json`, and flat item models. Don't make placeholder art at a path that Astra will fill; a missing texture is expected until the task is done.
4. Add a game test when there is behavior to check. New test classes must be listed in `src/gametest/resources/fabric.mod.json`, or they silently don't run; check that the test count in the build output went up.

## Reviewing Astra's work

At the start of a session, look in the queue for `[x]` and `[!]` tasks.

- `[x]`: check that every listed file exists at the right path and size, that models use the `food_expanded:` namespace, and look at the images yourself. If it passes, connect it in code, move the task to **Accepted** as one line, and update the content table. If not, set it back to `[ ]` and say exactly what to fix in the task.
- `[!]`: answer the question by editing the task, then set it back to `[ ]`. Ask the user when it's a matter of taste.

Task numbers are never reused. Don't make or edit art yourself, even for small fixes; add a task instead.
