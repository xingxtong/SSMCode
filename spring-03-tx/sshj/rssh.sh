#!/bin/bash
# usage: rssh.sh "<remote command>" [timeout_ms]
cd "$(dirname "$0")"
JAVA="/c/Users/xt/.jdks/temurin-21.0.12.1/bin/java.exe"
CP=$(for j in lib/*.jar classes; do cygpath -w "$j"; done | tr '\n' ';')
"$JAVA" -cp "$CP" SshPty localhost 20022 xingtong 'Wjj20061109' "$1" "${2:-30000}" 2>&1
