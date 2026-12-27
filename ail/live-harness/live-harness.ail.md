# The live harness

What the agents check the app in: the real phone and watch apps on Robolectric,
each in a window an agent works with its mouse and keyboard (the step clock,
the home screen with the widgets, the shade, Mail, the backup's emulators, the
watch joined to the phone), and the scripts that start it and run the checks.

It is not the app: no parent ever sees it. So a fix to it sends no check back
to owed. Each check that passed did so on the app, which the fix did not
change; a check the harness had failed is still owed, and runs again. What the
harness itself must do is pinned by its smoke test (scripts/ail/smoke-live.sh),
which drives it with no agent, in a few minutes, and which `scripts/ail/ci-build.sh`
runs before any agent does.

```ail
node LiveHarness : library   level: 3-system
  why   A fix to the harness changed the window the agents look through, not the
        app they judge; sending all 79 checks back to owed for it cost a full
        round of agent checks, five hours, each time.   <- Pooparazzi
  what
    The harness reaches no node: its files are this node's own, and no node uses it.
    Every file under tools/live/ and scripts/ail/, and ail.config.json (how the app starts, and what the agent is told
      of the window), is named under sources; the smoke test fails on one that is not, since a file no node names
      reaches every node.
    Before the agents start, the smoke test proves the window works: a fresh install, the step clock, the time set at
      New and time passed, the logs at New, Home and its widgets, the shade, Mail and the watch.
  sources
    tools/live/common/DueAlarms.kt, LinkedDataLayer.kt, LiveDevice.kt, UptimeClock.kt
    tools/live/phone/LivePhone.kt, SystemUi.kt
    tools/live/watch/LiveWatch.kt, WatchSystemUi.kt
    scripts/ail/check.sh, ci-build.sh, emulators.sh, firebase-emulators.sh, run-app.sh, run-live.sh, start-app.sh, smoke-live.sh
    scripts/ail/live/Viewer.java
    ail/../ail.config.json (the project's config; written so, since ail reads only a path with a folder in it)
    .github/workflows/ci.yml (where CI runs the smoke test)
    the owner, 2026-12-27: "Implement all of these", on making a harness fix send no check back to owed
```
