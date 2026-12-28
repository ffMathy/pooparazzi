# Timing

The rules about time that every surface shares: how many minutes lie between
two times as a clock shows them, how a duration is written and spoken, when
ending a sleep cancels it, and how far the watch's Time screen moves a time, and how an estimate reads against the clock.
They are rules, not screens, so each is pinned by examples and checked by a
derived test on the JVM in seconds, instead of by an agent waiting for minutes
to pass in the running app. The flows that show them `use` them.

```ail
node Timing : library   level: 3-system
  why   The phone, the watch, the widgets and the notifications all count and write
        time the same way; written once, each rule is checked once, fast, with no
        app to run and no clock to wait for.   <- Pooparazzi
  what
    The rules are pure: the same arguments give the same answer, with no clock, no time zone and no locale.
    A moment is an integer: its milliseconds since 1970-01-01 00:00 UTC, as the app stores times.
  children  ClockMinutes, DurationText, SleepEnding, TimeShift, EstimateLeft
  sources
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/model/ClockMinutes.kt, core/…/format/DurationFormatter.kt,
    core/…/data/EntryRepository.kt (EntryRules), wear/…/MainViewModel.kt (timeDraft)
    the owner, 2026-12-23: "Both, live phone first", on moving the timing rules into nodes with derived checks
```
