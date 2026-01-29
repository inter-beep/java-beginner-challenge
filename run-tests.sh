#!/usr/bin/env bash
set -euo pipefail

# Simple test runner without external dependencies.
rm -rf out-test
mkdir -p out-test

javac -encoding UTF-8 -d out-test $(find src/main/java -name "*.java") $(find src/test/java -name "*.java")

# enable assertions
java -ea -cp out-test PolicyParserTest
