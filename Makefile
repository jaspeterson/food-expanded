# Shortcuts for everyday commands. Run `make` to list them.

# Minecraft needs Java 25 or newer. Use another JDK with: make build JDK=/path/to/jdk
JDK ?= /usr/lib/jvm/java-27-openjdk
# If memory runs out, Linux should stop our build or game, not the editor.
GRADLE = JAVA_HOME=$(JDK) choom -n 1000 -- ./gradlew

.DEFAULT_GOAL := help
.PHONY: help gallery reference build run photos

help: ## List these commands
	@awk -F ':.*## ' '/^[a-z]+:.*## / { printf "  make %-10s %s\n", $$1, $$2 }' $(MAKEFILE_LIST)

gallery: ## Open one page with all the mod's art and sounds
	@python3 tools/art_gallery.py --open

reference: ## Unpack vanilla Minecraft's art and sounds into art/reference/
	@python3 tools/art_reference.py

build: ## Compile the mod and run the headless tests
	$(GRADLE) build

run: ## Play the mod
	$(GRADLE) runClient

photos: ## Open the game briefly and take pictures of a set table
	$(GRADLE) runClientGameTest
	@echo "Pictures are in build/run/clientGameTest/screenshots/"
