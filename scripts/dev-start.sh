#!/bin/sh
set -eu
mvn -B -q compile
touch target/classes/.reloadtrigger
exec mvn -B spring-boot:run
