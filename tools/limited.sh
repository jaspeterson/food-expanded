#!/bin/bash
# Runs a command so that Minecraft can't take the whole computer down with it. The Makefile uses it for every Gradle job.
#
# On a computer with little memory, the job gets a hard limit and only starts when there is room for it. If it needs more,
# Linux stops the job instead of freezing the desktop. With plenty of memory, the job just runs.
#   LIMIT=off     never limit
#   LIMIT=5000    limit to this many megabytes, on any computer
SMALL=12000       # Computers with less memory than this, in megabytes, are limited.
DEFAULT=3500

limit=${LIMIT:-}
if [ -z "$limit" ]; then
	total=$(awk '/MemTotal/ {print int($2 / 1024)}' /proc/meminfo 2>/dev/null)
	if [ -n "$total" ] && [ "$total" -lt "$SMALL" ]; then limit=$DEFAULT; else limit=off; fi
fi
if [ "$limit" = off ]; then
	# If memory still runs out, Linux should stop this job first, not the editor.
	if command -v choom >/dev/null; then exec choom -n 1000 -- "$@"; fi
	exec "$@"
fi

free=$(awk '/MemAvailable/ {print int($2 / 1024)}' /proc/meminfo)
if [ "$free" -lt $((limit + 300)) ]; then
	echo "Not starting: only $free MB of memory is free, and this needs $((limit + 300)). Close something, or choose with LIMIT." >&2
	exit 1
fi
if ! systemd-run --user --scope -q true 2>/dev/null; then
	echo "Not starting: this computer has little memory, and systemd-run isn't there to limit the job. LIMIT=off starts it anyway." >&2
	exit 1
fi
# Without its background process, Gradle and the game stay inside the limit and leave nothing running.
export MALLOC_ARENA_MAX=2 JAVA_TOOL_OPTIONS="${JAVA_TOOL_OPTIONS:--Xmx1200M}" GRADLE_OPTS="-Dorg.gradle.daemon=false $GRADLE_OPTS"
exec systemd-run --user --scope -q -p "MemoryMax=${limit}M" -p MemorySwapMax=0 "$@"
