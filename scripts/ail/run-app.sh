#!/usr/bin/env bash
# Starts the phone and watch apps for the AIL agent, as ail.config.json's run.app and run.legacy say.
#
# The apps run on Android emulators (scripts/ail/emulators.sh), as a new install: each build starts from cleared app
# data. ail gives this a DISPLAY (a virtual X screen, 1024 × 768); the emulators' screens are mirrored onto it with
# scrcpy, the phone on the left and the watch on the right, and the agent clicks and types in those windows. Without
# KVM there is no watch (scripts/ail/emulators.sh): the agent then answers the watch's scenarios with `elsewhere`. When
# the windows show, .ail/app/ready says the app can be driven; this then stays up until ail stops it, which closes the
# windows and leaves the emulators running for the next build.
#
# Needs scrcpy 2 or later (SCRCPY, else scrcpy on the PATH): the 1.x server cannot inject input on Android 14.
#
# Known issue in ail 0.2.0: it clicks with `xdotool mousemove --sync x y click 1`, and xdotool's --sync blocks forever
# when the pointer is already at x,y, so a second click on the same point times out and never lands. Until ail is
# fixed, put a wrapper named xdotool before /usr/bin on ail's PATH that drops --sync after mousemove.
set -euo pipefail
cd "$(dirname "$0")/../.."
export ANDROID_HOME="${ANDROID_HOME:-/opt/android-sdk}"
ADB="$ANDROID_HOME/platform-tools/adb"
export ADB
SCRCPY="${SCRCPY:-scrcpy}"
PHONE=emulator-5554
WATCH=emulator-5556
APP=com.ffmathy.pooparazzi

mkdir -p .ail/app
rm -f .ail/app/ready
: "${DISPLAY:?ail gives the app a DISPLAY to show its windows on}"

scripts/ail/emulators.sh
./gradlew --console=plain -q :app:assembleDebug :wear:assembleDebug > .ail/app/build.log 2>&1 \
  || { tail -40 .ail/app/build.log; exit 1; }

devices=("$PHONE:app")
"$ADB" devices | grep -q "^$WATCH" && devices+=("$WATCH:wear")
for d in "${devices[@]}"; do
  serial=${d%%:*} module=${d#*:}
  "$ADB" -s "$serial" install -r -g "$module/build/outputs/apk/debug/$module-debug.apk" >/dev/null
  # Compiled ahead of time: the just-in-time compiler is what makes a cold start crawl on a software-emulated phone.
  "$ADB" -s "$serial" shell cmd package compile -m speed -f "$APP" >/dev/null
  "$ADB" -s "$serial" shell pm clear "$APP" >/dev/null
  "$ADB" -s "$serial" shell monkey -p "$APP" -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
done

# Ready once the new install's first screen is up: past the splash, which has nothing to read.
for _ in $(seq 1 60); do
  "$ADB" -s "$PHONE" exec-out uiautomator dump /dev/tty 2>/dev/null | grep -qE '(text|content-desc)="[^"]+"' && break
  sleep 5
done

pids=()
trap 'kill "${pids[@]}" 2>/dev/null || true; rm -f .ail/app/ready' EXIT
"$SCRCPY" -s "$PHONE" --no-audio --render-driver=software --max-size 760 --stay-awake \
  --window-title "Pooparazzi phone" --window-x 0 --window-y 0 > .ail/app/scrcpy-phone.log 2>&1 &
pids+=($!)
if [ ${#devices[@]} -gt 1 ]; then
  "$SCRCPY" -s "$WATCH" --no-audio --render-driver=software --max-size 384 \
    --window-title "Pooparazzi watch" --window-x 400 --window-y 0 > .ail/app/scrcpy-watch.log 2>&1 &
  pids+=($!)
fi

# A window shows once it has drawn the device's first frame (scrcpy opens it black).
shown() {
  local id
  id=$(xdotool search --name "Pooparazzi $1" 2>/dev/null | head -1) && [ -n "$id" ] &&
    [ "$(import -window "$id" -format '%[fx:mean>0.05]' info: 2>/dev/null)" = 1 ]
}
for _ in $(seq 1 120); do
  if shown phone && { [ ${#devices[@]} -eq 1 ] || shown watch; }; then touch .ail/app/ready; break; fi
  sleep 2
done
[ -f .ail/app/ready ] || { cat .ail/app/scrcpy-*.log >&2; exit 1; }
wait
