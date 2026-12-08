#!/bin/sh
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
exec gradle --gradle-user-home "$GRADLE_USER_HOME" "$@"
