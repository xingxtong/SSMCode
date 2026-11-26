#!/bin/bash
# usage: runssh.sh <remote command> [timeout_s]
CMD="$1"; TMO="${2:-60}"
WIN=$(cygpath -w "$PWD/sshj/typepass.bat")
SSH_ASKPASS="$WIN" SSH_ASKPASS_REQUIRE=force setsid -w timeout "$TMO" ./sshj/myssh.exe \
  -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null -o PreferredAuthentications=password \
  -p 20022 xingtong@localhost "$CMD" 2>&1
