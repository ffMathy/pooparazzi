#!/usr/bin/env bash
# Starts the app for the AIL agent, as ail.config.json's run.app and run.legacy say: on Android emulators where KVM
# runs them at full speed (scripts/ail/run-app.sh: the phone and the watch, GitHub's Linux runners), else the phone app
# on Robolectric in a window (scripts/ail/run-live.sh), since an emulator without KVM is too slow to use.
# AIL_APP_ON=emulator or robolectric overrides the choice.
set -euo pipefail
cd "$(dirname "$0")/../.."
rm -f .ail/app/ready .ail/live/ready
on="${AIL_APP_ON:-$([ -w /dev/kvm ] && echo emulator || echo robolectric)}"
if [ "$on" = emulator ]; then exec scripts/ail/run-app.sh; else exec scripts/ail/run-live.sh; fi
