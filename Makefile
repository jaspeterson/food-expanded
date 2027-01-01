# Shortcuts for everyday commands. Run `make` to list them.

# Minecraft needs Java 25 or newer. Use another JDK with: make build JDK=/path/to/jdk
JDK ?= /usr/lib/jvm/java-27-openjdk
# Keeps builds and the game from using up the computer's memory.
GRADLE = JAVA_HOME=$(JDK) tools/limited.sh ./gradlew

.DEFAULT_GOAL := help
.PHONY: help gallery reference build test run photos

help: ## List these commands
	@awk -F ':.*## ' '/^[a-z]+:.*## / { printf "  make %-10s %s\n", $$1, $$2 }' $(MAKEFILE_LIST)

gallery: ## Open one page with all the mod's art and sounds, and its issues
	@python3 tools/art_gallery.py --open

reference: ## Unpack vanilla Minecraft's art and sounds into art/reference/
	@python3 tools/art_reference.py

build: ## Compile the mod and run every headless test
	$(GRADLE) build

test: ## Run some features' tests only: make test FEATURE=duck,cheese
ifndef FEATURE
	@echo "Say which: make test FEATURE=..."
	@ls src/gametest/java/io/github/jaspeterson/pasturepantry/test | sed -n 's/Test\.java$$//p' | grep -v TablePhoto | sed 's/\([a-z]\)\([A-Z]\)/\1_\2/g' | tr 'A-Z' 'a-z' | sed 's/^/  /'
	@exit 1
endif
	$(GRADLE) runGameTest -Pfeature=$(FEATURE)

run: ## Play the mod
	$(GRADLE) runClient

photos: ## Open the game and take pictures. Some scenes only: make photos SCENE=ducks,feast
	$(GRADLE) runClientGameTest $(if $(SCENE),-Pscene=$(SCENE))
	@echo "Pictures are in build/run/clientGameTest/screenshots/"
