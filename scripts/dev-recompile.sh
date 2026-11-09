#!/bin/sh
set -eu
exec 9>/tmp/api-compile.lock
flock 9
# Publish only successful compilations; the trigger prevents partial classpath restarts.
if ! mvn -B -q -Ddev.build.directory=/tmp/api-compile clean compile; then
  echo "Compilation failed; previous application classes retained." >&2
  exit 1
fi
rsync -a --delete --exclude=.reloadtrigger /tmp/api-compile/classes/ target/classes/
touch target/classes/.reloadtrigger
echo "Compilation published; application restart requested."
