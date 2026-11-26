#!/bin/bash
# Download sshj deps and compile helper
set -e
cd "$(dirname "$0")"
M2="$USERPROFILE/.m2/repository"
mkdir -p lib
fetch() { # groupPath artifact version
  local gp="$1" a="$2" v="$3"
  local f="lib/$a-$v.jar"
  if [ ! -f "$f" ]; then
    curl -fsSL -o "$f" "https://repo1.maven.org/maven2/$gp/$a/$v/$a-$v.jar"
  fi
}
fetch com/hierynomus/sshj 0.27.0
fetch org/slf4j/slf4j-api 1.7.36
fetch org/bouncycastle/bcprov-jdk18on 1.78.1
fetch org/bouncycastle/bcpkix-jdk18on 1.78.1
fetch org/bouncycastle/bcutil-jdk18on 1.78.1
fetch com/jcraft/jzlib 1.1.3
ls -la lib
JDK="/c/Users/xt/.jdks/temurin-21.0.12.1/bin/javac.exe"
"$JDK" -cp "$(cygpath -w lib/*)" -d classes SshPty.java 2>&1 || true
echo DONE
