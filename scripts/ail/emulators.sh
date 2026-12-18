#!/usr/bin/env bash
# Makes sure the phone and watch emulators the AIL agent works in are running and booted, and starts any that are
# not. They are started detached, outside the process group ail stops after a build, so the next build finds them
# booted (a boot without KVM, on software emulation, takes about ten minutes).
#
#   scripts/ail/emulators.sh          start what is missing, wait until both have booted
#   scripts/ail/emulators.sh stop     stop both
#
# Needs the Android SDK (ANDROID_HOME, default /opt/android-sdk) with the emulator and the system images
# system-images;android-34;default;x86_64 and system-images;android-34;android-wear;x86_64; the AVDs ("phone",
# "watch") are created when missing. Uses KVM when /dev/kvm is there. Without it the phone runs on software emulation,
# and the watch not at all: Wear OS boots too slowly there for its own watchdog, which restarts it again and again.
# AIL_WATCH=1 or 0 overrides that choice.
set -euo pipefail
export ANDROID_HOME="${ANDROID_HOME:-/opt/android-sdk}"
ADB="$ANDROID_HOME/platform-tools/adb"
EMU="$ANDROID_HOME/emulator/emulator"
AVDMANAGER="$(command -v avdmanager || echo "$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager")"
LOGS="${AIL_EMULATOR_LOGS:-${TMPDIR:-/tmp}/pooparazzi-emulators}"
mkdir -p "$LOGS"

# name, port, system image, device profile, memory (MB)
DEVICES=(
  "phone 5554 system-images;android-34;default;x86_64 pixel_6 4096"
  "watch 5556 system-images;android-34;android-wear;x86_64 wearos_large_round 2048"
)

booted() { [ "$("$ADB" -s "emulator-$1" shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = 1 ]; }

if [ "${1:-}" = stop ]; then
  for d in "${DEVICES[@]}"; do set -- $d; "$ADB" -s "emulator-$2" emu kill 2>/dev/null || true; done
  exit 0
fi

accel=(-accel off)
[ -w /dev/kvm ] && accel=(-accel on)
export ANDROID_I_WANT_MY_TCG=yes # software emulation, where there is no KVM
if [ "${AIL_WATCH:-$([ -w /dev/kvm ] && echo 1 || echo 0)}" != 1 ]; then
  unset 'DEVICES[1]'
  echo "no watch emulator: there is no KVM here (AIL_WATCH=1 starts one anyway)"
fi

"$ADB" start-server >/dev/null
for d in "${DEVICES[@]}"; do
  set -- $d
  name=$1 port=$2 image=$3 profile=$4 memory=$5
  if "$ADB" devices | grep -q "^emulator-$port"; then continue; fi
  if ! "$EMU" -list-avds | grep -qx "$name"; then
    echo no | "$AVDMANAGER" create avd -n "$name" -k "$image" -d "$profile" >/dev/null
  fi
  echo "starting the $name emulator (emulator-$port)"
  setsid nohup "$EMU" -avd "$name" -port "$port" "${accel[@]}" -no-window -no-audio -no-boot-anim \
    -gpu swiftshader_indirect -no-snapshot -memory "$memory" -cores "$(nproc)" \
    > "$LOGS/$name.log" 2>&1 < /dev/null &
done

for d in "${DEVICES[@]}"; do
  set -- $d
  for _ in $(seq 1 180); do booted "$2" && break; sleep 10; done
  booted "$2" || { echo "the $1 emulator did not boot; see $LOGS/$1.log" >&2; exit 1; }
  # No animations, and no "isn't responding" dialogs while the slow machine catches up.
  for s in window_animation_scale transition_animation_scale animator_duration_scale; do
    "$ADB" -s "emulator-$2" shell settings put global "$s" 0
  done
  "$ADB" -s "emulator-$2" shell settings put global hide_error_dialogs 1
  "$ADB" -s "emulator-$2" shell settings put system screen_off_timeout 2147483647
  "$ADB" -s "emulator-$2" shell svc power stayon true
  # Software emulation is some ten times slower. Android scales its "isn't responding" timeouts by
  # ro.hw_timeout_multiplier, which this image leaves unset (the emulator's -prop takes only qemu.* properties): set it
  # as root and restart the framework, so the app is not killed for answering a tap late.
  if [ "${accel[1]}" = off ] && [ "$("$ADB" -s "emulator-$2" shell getprop ro.hw_timeout_multiplier | tr -d '\r')" != 20 ]; then
    "$ADB" -s "emulator-$2" root >/dev/null && sleep 3 && "$ADB" -s "emulator-$2" wait-for-device
    "$ADB" -s "emulator-$2" shell setprop ro.hw_timeout_multiplier 20
    "$ADB" -s "emulator-$2" shell stop && sleep 3
    "$ADB" -s "emulator-$2" shell setprop sys.boot_completed 0
    "$ADB" -s "emulator-$2" shell start
    for _ in $(seq 1 90); do sleep 10; booted "$2" && break; done
    booted "$2" || { echo "the $1 emulator did not come back after its framework restarted" >&2; exit 1; }
  fi
done
echo "the emulators have booted"
