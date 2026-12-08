#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
mvn -B package org.apache.maven.plugins:maven-dependency-plugin:3.8.1:build-classpath -Dmdep.outputFile=target/classpath.txt
exec java -cp "target/classes:$(cat target/classpath.txt)" ec.edu.udla.fixcontrol.run.fixcontrol
