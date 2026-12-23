#!/usr/bin/env bash
# Starts the live phone for the AIL agent: the real phone app on Robolectric (tools/live/LivePhone.kt), as the app's
# own tests run it, with no emulator, in a window on the DISPLAY ail gives it (scripts/ail/live/Viewer.java). A new
# install each time. It is the fast way to see and use the app on a machine without KVM, where an Android emulator
# crawls. Around the app it shows the phone's own screens (tools/live/SystemUi.kt): the home screen with the app's
# widgets and a Mail app, the notification shade, the notification permission prompt and settings. The build with a
# backup (the window's "+ backup") uses the Firebase emulators, which scripts/ail/firebase-emulators.sh starts. It has
# no watch.
#
# .ail/live/ready says the window shows the app; this then stays up until ail stops it, which closes the app.
set -euo pipefail
cd "$(dirname "$0")/../.."
LIVE="${LIVE_DIR:-$PWD/.ail/live}"
PORT="${LIVE_PORT:-47811}"
: "${DISPLAY:?ail gives the app a DISPLAY to show its window on}"

mkdir -p "$LIVE"
rm -f "$LIVE"/ready "$LIVE"/stop "$LIVE"/painted "$LIVE"/screen.png "$LIVE"/screen.next.png "$LIVE"/shared.txt "$LIVE"/problems.txt
if [[ -z "${ANDROID_HOME:-}" && ! -f local.properties ]]; then
  for d in "$HOME/Android/Sdk" /opt/android-sdk /usr/local/lib/android/sdk; do [[ -d "$d" ]] && export ANDROID_HOME="$d" && break; done
fi

phone= viewer= firebase=
# The Firebase emulators, for the window's "+ backup": started here unless they already run.
if ! curl -s -o /dev/null --max-time 2 http://127.0.0.1:9099/ && command -v bun >/dev/null; then
  setsid scripts/ail/firebase-emulators.sh > "$LIVE/firebase.log" 2>&1 &
  firebase=$!
fi
stop() {
  touch "$LIVE/stop"
  [[ -n "$firebase" ]] && kill -- "-$firebase" 2>/dev/null || true
  [[ -n "$viewer" ]] && kill "$viewer" 2>/dev/null || true
  # The app ends its loop at the stop file; Gradle then finishes the run.
  for _ in $(seq 1 30); do [[ -n "$phone" ]] && kill -0 "$phone" 2>/dev/null || break; sleep 1; done
  [[ -n "$phone" ]] && kill "$phone" 2>/dev/null || true
  rm -f "$LIVE/ready"
}
trap stop EXIT

./gradlew --console=plain -q :app:testDebugUnitTest --tests com.ffmathy.pooparazzi.live.LivePhone \
  -Plive.dir="$LIVE" -Plive.port="$PORT" > "$LIVE/phone.log" 2>&1 &
phone=$!
for _ in $(seq 1 300); do
  [[ -f "$LIVE/screen.png" ]] && break
  kill -0 "$phone" 2>/dev/null || { tail -40 "$LIVE/phone.log" >&2; exit 1; }
  sleep 2
done
[[ -f "$LIVE/screen.png" ]] || { tail -40 "$LIVE/phone.log" >&2; exit 1; }

java scripts/ail/live/Viewer.java "$LIVE" "$PORT" > "$LIVE/viewer.log" 2>&1 &
viewer=$!
for _ in $(seq 1 60); do
  # Ready once the window is there and has drawn the phone: a window that is only mapped is still black.
  if [[ -f "$LIVE/painted" ]] && command -v xdotool >/dev/null && xdotool search --name "Pooparazzi phone" >/dev/null 2>&1; then
    touch "$LIVE/ready"; break
  fi
  kill -0 "$viewer" 2>/dev/null || { cat "$LIVE/viewer.log" >&2; exit 1; }
  sleep 1
done
[[ -f "$LIVE/ready" ]] || { cat "$LIVE/viewer.log" >&2; exit 1; }
wait "$phone"
