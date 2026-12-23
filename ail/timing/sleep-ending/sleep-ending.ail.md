# SleepEnding

A sleep ended less than a minute after it started was a mis-tap: it is
discarded ("Sleep cancelled", "Slept <1m"), and Undo brings it back. The minute
is real time, to the millisecond, not clock minutes: a sleep from 10:00:50 to
10:01:20 crosses a clock minute and is still cancelled.

```ail
node SleepEnding : fn   level: 3-system
  why   Start sleep and Woke up sit on the same button; a double tap must not leave
        a sleep of a few seconds in the history and the statistics.   <- Timing
  what
    MIS_TAP_MILLIS: integer = 60000
      — a length in milliseconds
    endsAsCancel(start: integer, end: integer) -> boolean
      — start and end are moments; true when the sleep's end lies less than MIS_TAP_MILLIS after its start, measured in milliseconds
    examples
      endsAsCancel(0, 0) => true
      endsAsCancel(0, 59999) => true
      endsAsCancel(0, 60000) => false
      endsAsCancel(50000, 80000) => true
      endsAsCancel(36000000, 36600000) => false
  how
    decide real time, not clock minutes
      because the rule catches a tap made by mistake, which is about how long the parent waited
      rejected a sleep within one clock minute because a start at 10:00:59 ended at 10:01:00 would count as a sleep
    decide the same rule for a Woke up, and for a feed or diaper logged during a sleep that ends it ("Sleep cancelled too")
      because a log a few seconds after Start sleep ends a sleep that never was
  sources
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/data/EntryRepository.kt (EntryRules.MIS_TAP_MILLIS),
    core/…/data/RoomEntryRepository.kt (end), wear/…/MainViewModel.kt
    docs/design/DESIGN_SPEC.md §5.12
```
