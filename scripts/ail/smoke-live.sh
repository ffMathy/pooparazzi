#!/usr/bin/env bash
# The live harness's smoke test, ail's run.app.smoke (ail.config.json): drives the live phone and watch
# (scripts/ail/run-live.sh) over their sockets, with no agent, and checks what their screen readers list
# (spoken.txt). It proves in a few minutes what the agents' checks take for granted: a fresh install, `at` and the
# logs at New, ail's clock (scripts/ail/clock.sh: passing time, setting it), the step clock, Home with its widgets
# following the clock, Mail, the notification prompt and the shade, and the watch joined to the phone with its clock
# following the phone's. ail runs it before any agent performs, and alone when only the harness changed.
#
# SMOKE_ATTACH=1 checks the phone ail already started (LIVE_DIR, LIVE_PORT; on the emulators there is nothing to
# check). Else it starts its own: SMOKE_DIR keeps the run's files (default: a new temporary folder), SMOKE_PORT is
# the phone's port (default 47931).
set -euo pipefail
cd "$(dirname "$0")/../.."

LIVE="${SMOKE_DIR:-$(mktemp -d)}"
PORT="${SMOKE_PORT:-47931}"
xvfb= live=
if [[ "${SMOKE_ATTACH:-0}" == 1 ]]; then
  # ail's smoke check (run.app.smoke): the phone ail started for its agents, as run-live.sh left it.
  LIVE="${LIVE_DIR:-$PWD/.ail/live}"
  PORT="${LIVE_PORT:-47811}"
  if [[ ! -f "$LIVE/ready" ]]; then
    [[ -f .ail/app/ready ]] && { echo "✓ the app runs on the Android emulators (scripts/ail/run-app.sh), not the live harness: nothing to check"; exit 0; }
    echo "✗ the live phone is not running (no $LIVE/ready)"; exit 1
  fi
else
  mkdir -p "$LIVE"
  if [[ -z "${DISPLAY:-}" ]]; then
    for n in $(seq 90 199); do [[ -e /tmp/.X11-unix/X$n || -e /tmp/.X$n-lock ]] || { export DISPLAY=":$n"; break; }; done
    [[ -n "${DISPLAY:-}" ]] || { echo "✗ no free X display from :90 to :199"; exit 1; }
    command -v Xvfb >/dev/null || { echo "✗ no DISPLAY, and no Xvfb to make one (apt-get install xvfb)"; exit 1; }
    Xvfb "$DISPLAY" -screen 0 1024x768x24 >/dev/null 2>&1 & xvfb=$!
    sleep 1
  fi
  # Without the backup's emulators: nothing here uses them.
  LIVE_DIR="$LIVE" LIVE_PORT="$PORT" LIVE_FIREBASE=0 scripts/ail/run-live.sh > "$LIVE/run.log" 2>&1 & live=$!
fi
finish() {
  [[ -n "$live" ]] && { kill "$live" 2>/dev/null || true; wait "$live" 2>/dev/null || true; }
  [[ -n "$xvfb" ]] && kill "$xvfb" 2>/dev/null || true
}
trap finish EXIT

fail() {
  echo "✗ $1"
  echo "--- the phone's screen reader:"; cat "$LIVE/spoken.txt" 2>/dev/null || true
  echo; echo "--- the watch's:"; cat "$LIVE/watch/spoken.txt" 2>/dev/null || true
  echo; echo "--- logs.txt:"; cat "$LIVE/logs.txt" 2>/dev/null || true
  echo; echo "--- problems.txt:"; tail -40 "$LIVE/problems.txt" 2>/dev/null || true
  exit 1
}
# clock set|pass …: ail's clock (run.app.clock), on this phone.
clock() { LIVE_DIR="$LIVE" LIVE_PORT="$PORT" scripts/ail/clock.sh "$@" >/dev/null || fail "scripts/ail/clock.sh $* failed"; }
# send COMMAND…: one line each to the phone's socket.
send() { exec 3<>"/dev/tcp/127.0.0.1/$PORT"; printf '%s\n' "$@" >&3; exec 3>&-; }
# watch COMMAND…: the same, to the watch's socket (the phone's port + 1).
watch() { exec 3<>"/dev/tcp/127.0.0.1/$((PORT + 1))"; printf '%s\n' "$@" >&3; exec 3>&-; }
# expect FILE TEXT [SECONDS]: waits until FILE (in the run's folder) holds TEXT, a fixed string.
expect() {
  local file="$LIVE/$1" text="$2" end=$((SECONDS + ${3:-60}))
  until [[ -f "$file" ]] && grep -qF -- "$text" "$file"; do
    (( SECONDS < end )) || fail "$1 never read \"$text\""
    sleep 0.5
  done
  echo "✓ $1: $text"
}

for _ in $(seq 1 180); do [[ -f "$LIVE/ready" ]] && break; [[ -z "$live" ]] || kill -0 "$live" 2>/dev/null || fail "the live phone ended before it was ready (run.log: $(tail -5 "$LIVE/run.log"))"; sleep 5; done
[[ -f "$LIVE/ready" ]] || fail "the live phone was not ready in 15 minutes"
expect spoken.txt "Your baby" 120

# A fresh install at 2:46 AM, with a feed three hours before. With logs given, the app skips its first run.
# What the last install wrote goes first, so that each expect reads the new one's.
rm -f "$LIVE/spoken.txt" "$LIVE/logs.txt"
send "reset en-US logs at 02:46; feed 3h"
expect logs.txt "02:46): feed" 120
expect logs.txt " 23:46"
expect spoken.txt "Last feed, 3 hours" 120
# On the step clock the phone's time stands still between actions, so what it reads doesn't drift with real time.
send "clock 850"
expect status.txt "en-US 850"
sleep 2
# The install's start takes a minute or so of real time, before the clock holds: the minutes count from what it reads.
minutes=$(grep -oE "Last feed, 3 hours( [0-9]+ minutes?)? ago" "$LIVE/spoken.txt" | grep -oE "[0-9]+ minute" | grep -oE "^[0-9]+" || echo 0)
# ago HOURS MINUTES: as the app says it ("4 hours", "4 hours 1 minute", "4 hours 6 minutes").
ago() { local m=$(( $2 + minutes )); echo "$1 hours$( ((m == 1)) && echo " 1 minute" || { ((m > 1)) && echo " $m minutes"; } ) ago"; }
expect spoken.txt "Last feed, $(ago 3 0), at 11:46 PM"

# An hour, then five minutes, go by at once, as ail's clock lets them.
clock pass 60
expect spoken.txt "Last feed, $(ago 4 0), at 11:46 PM"
clock pass 5
expect spoken.txt "Last feed, $(ago 4 5)"

# The watch, joined to the phone, follows its clock (on real time, so a minute may have gone by on it since).
expect watch/spoken.txt "Last feed, 4 hours " 90
# Its tile too, which works the hours out by itself: from the watch's clock, not the computer's.
watch "tile"
expect watch/spoken.txt "Feed. Last feed 4 hours " 30
watch "face"

# The step clock: two steps with nothing touched leave the minute as it was.
send "wait" "wait"
sleep 2
expect spoken.txt "Last feed, $(ago 4 5)"

# Home: the widgets follow the clock; Mail.
send "home"
expect spoken.txt "Log and status widget"
expect spoken.txt "Log feed, Last feed $(ago 4 5)"
send "pass 5m"
expect spoken.txt "Log feed, Last feed $(ago 4 10)"
send "press Mail"
expect spoken.txt "No mail."
send "back"
expect spoken.txt "Log and status widget"
send "press Pooparazzi"
expect spoken.txt "Start sleep"

# A sleep: the notification prompt, then the sleep in the shade and on the watch.
send "press Start sleep"
expect spoken.txt "Allow Pooparazzi to send you notifications?"
send "press Allow"
expect spoken.txt "Asleep"
send "shade"
expect spoken.txt "Woke up" 30
send "back"
expect watch/spoken.txt "Asleep" 90

# Back on real time.
send "clock real"
expect status.txt "en-US real"

# ail's clock sets the time: a fresh install whose clock starts then.
clock set 2026-12-24 02:46
expect installed "2026-12-24 02:46"

# Left as ail's agents find it: a fresh install on the computer's time.
rm -f "$LIVE/installed"
send "reset en-US"
expect installed "$(date +%Y-%m-%d)"

echo "✓ the live harness works"
