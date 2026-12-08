#!/bin/sh
GRADLE_HOME="$(pwd)/gradle-8.4"
export PATH="$GRADLE_HOME/bin:$PATH"
exec gradle "$@"
