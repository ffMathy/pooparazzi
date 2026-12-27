#!/usr/bin/env bash
# The live harness's smoke test (ail/live-harness: LiveHarness): drives the live phone and watch
# (scripts/ail/run-live.sh) over their sockets, with no agent, and checks what their screen readers list
# (spoken.txt). It proves in a few minutes what the agents' checks take for granted: a fresh install, `at` and the
# logs at New, `pass` (+5 min, +1 h), the step clock, Home with its widgets following the clock, Mail, the
# notification prompt and the shade, and the watch joined to the phone with its clock following the phone's.
# scripts/ail/ci-build.sh runs it before any agent does: a harness that fails it would fail their checks too.
#
# It also checks that every file of the harness is named under LiveHarness's sources: a file no node names reaches
# every node, and a change to it would send every check back to owed.
#
# SMOKE_DIR keeps the run's files (default: a new temporary folder); SMOKE_PORT is the phone's port (default 47931).
set -euo pipefail
cd "$(dirname "$0")/../.."

# 1. Every harness file is LiveHarness's own.
python3 - <<'EOF'
import os, re, subprocess, sys
spec = open("ail/live-harness/live-harness.ail.md").read()
lines = spec.split("  sources\n", 1)[1].split("```", 1)[0].splitlines()
named = set()
for line in lines:
    folder = None
    for token in re.findall(r"[\w.\-/]+\.[A-Za-z0-9]+", line):
        if "/" in token:
            folder = os.path.dirname(token)
            named.add(os.path.normpath(token))
        elif folder:
            named.add(os.path.normpath(os.path.join(folder, token)))
files = subprocess.run(["git", "ls-files", "--cached", "--others", "--exclude-standard", "tools/live", "scripts/ail"],
                       capture_output=True, text=True, check=True).stdout.split()
files.append("ail.config.json")
missing = sorted(f for f in files if f not in named and os.path.exists(f))
if missing:
    sys.exit("✗ not named under LiveHarness's sources (ail/live-harness/live-harness.ail.md), so a change to it "
             "would send every check back to owed:\n  " + "\n  ".join(missing))
print(f"✓ the harness's {len(files)} files are LiveHarness's own")
EOF

# 2. The window works.
LIVE="${SMOKE_DIR:-$(mktemp -d)}"
PORT="${SMOKE_PORT:-47931}"
mkdir -p "$LIVE"
xvfb=
if [[ -z "${DISPLAY:-}" ]]; then
  for n in $(seq 90 199); do [[ -e /tmp/.X11-unix/X$n || -e /tmp/.X$n-lock ]] || { export DISPLAY=":$n"; break; }; done
  [[ -n "${DISPLAY:-}" ]] || { echo "✗ no free X display from :90 to :199"; exit 1; }
  command -v Xvfb >/dev/null || { echo "✗ no DISPLAY, and no Xvfb to make one (apt-get install xvfb)"; exit 1; }
  Xvfb "$DISPLAY" -screen 0 1024x768x24 >/dev/null 2>&1 & xvfb=$!
  sleep 1
fi
# Without the backup's emulators: nothing here uses them.
LIVE_DIR="$LIVE" LIVE_PORT="$PORT" LIVE_FIREBASE=0 scripts/ail/run-live.sh > "$LIVE/run.log" 2>&1 & live=$!
finish() {
  kill "$live" 2>/dev/null || true
  wait "$live" 2>/dev/null || true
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
# send COMMAND…: one line each to the phone's socket.
send() { exec 3<>"/dev/tcp/127.0.0.1/$PORT"; printf '%s\n' "$@" >&3; exec 3>&-; }
# expect FILE TEXT [SECONDS]: waits until FILE (in the run's folder) holds TEXT, a fixed string.
expect() {
  local file="$LIVE/$1" text="$2" end=$((SECONDS + ${3:-60}))
  until [[ -f "$file" ]] && grep -qF -- "$text" "$file"; do
    (( SECONDS < end )) || fail "$1 never read \"$text\""
    sleep 0.5
  done
  echo "✓ $1: $text"
}

for _ in $(seq 1 180); do [[ -f "$LIVE/ready" ]] && break; kill -0 "$live" 2>/dev/null || fail "the live phone ended before it was ready (run.log: $(tail -5 "$LIVE/run.log"))"; sleep 5; done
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

# An hour, then five minutes, go by at once.
send "pass 1h"
expect spoken.txt "Last feed, $(ago 4 0), at 11:46 PM"
send "pass 5m"
expect spoken.txt "Last feed, $(ago 4 5)"

# The watch, joined to the phone, follows its clock (on real time, so a minute may have gone by on it since).
expect watch/spoken.txt "Last feed, 4 hours " 90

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

echo "✓ the live harness works"
