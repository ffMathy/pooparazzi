#!/usr/bin/env bash
# The live phone's clock, for ail (ail.config.json's run.app.clock): `clock.sh set 2026-12-24 02:46` is a fresh install
# of the phone whose clock starts then (the watch's follows it), and `clock.sh pass 60` lets 60 minutes of the phone's
# and the watch's time go by at once, everything that comes due in them happening as it would have. Each returns once
# done. On the Android emulators (scripts/ail/run-app.sh) the clock is not ail's to move, and it fails saying so.
set -euo pipefail
cd "$(dirname "$0")/../.."
LIVE="${LIVE_DIR:-$PWD/.ail/live}"
PORT="${LIVE_PORT:-47811}"
[[ -f "$LIVE/ready" ]] || { echo "the clock is the live phone's (scripts/ail/run-live.sh), and it isn't running: on the emulators it isn't ail's to move" >&2; exit 1; }
send() { exec 3<>"/dev/tcp/127.0.0.1/$PORT"; printf '%s\n' "$1" >&3; exec 3>&-; }
# await FILE SECONDS: until the phone writes FILE.
await() {
  for _ in $(seq 1 $(($2 * 2))); do [[ -f "$LIVE/$1" ]] && return 0; sleep 0.5; done
  echo "the phone did not say it was done (no $1 after $2 s)" >&2; exit 1
}
case "${1:-}" in
  set)
    [[ $# -ge 2 ]] || { echo "usage: clock.sh set [YYYY-MM-DD] HH:MM" >&2; exit 2; }
    rm -f "$LIVE/installed"
    send "time ${*:2}"
    await installed 600
    echo "the phone was installed fresh at $(cat "$LIVE/installed")";;
  pass)
    [[ "${2:-}" =~ ^[0-9]+$ && "$2" -gt 0 ]] || { echo "usage: clock.sh pass MINUTES" >&2; exit 2; }
    left=$2
    # A pass goes 48 hours at most.
    while (( left > 0 )); do
      step=$(( left > 2880 ? 2880 : left ))
      rm -f "$LIVE/passed"
      send "pass ${step}m"
      await passed 600
      left=$(( left - step ))
    done
    echo "$2 minutes went by";;
  *) echo "usage: clock.sh set [YYYY-MM-DD] HH:MM | clock.sh pass MINUTES" >&2; exit 2;;
esac
