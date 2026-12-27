# TimeShift

How far the watch's Time screen moves a time, in whole minutes from where it
opened: back up to 12 hours and up to now; a sleep's start never back onto the
sleep before it, nor later than a minute before its own end; a wake-up no
earlier than a minute after its sleep began, nor onto the sleep after it.

```ail
node TimeShift : fn   level: 3-system
  why   A time moved on the watch must stay a time the app can keep: in the past,
        within the day, and never making two sleeps overlap.   <- Timing
  what
    MAX_SHIFT_MINUTES: integer = 720
    type ShiftKind = "feed" | "diaper" | "sleepStart" | "wakeUp"
    type SleepSpan = { start: integer, end: integer? }
    type ShiftLimits = { minOffset: integer, maxOffset: integer }
    shiftLimits(kind: ShiftKind, base: integer, now: integer, sleep: SleepSpan?, otherSleeps: list of SleepSpan) -> ShiftLimits
      — base, now and a SleepSpan's start and end are moments; base is the time Time opened at; sleep is the sleep whose start or wake-up moves (nothing for a feed or a
        diaper); otherSleeps are the baby's other sleeps, not deleted. The earliest time is base less 12 hours and
        the latest is now; then, for "sleepStart", the earliest is no earlier than the latest end among the other
        sleeps that start before base, and when the sleep has an end the latest is no later than a minute before
        it; for "wakeUp", the earliest is a minute after the sleep's start and the latest is no later than the
        earliest start among the other sleeps starting at or after the sleep's start. minOffset is the minutes
        from base to the earliest, rounded up (towards later), kept between −720 and 0; maxOffset is the minutes
        from base to the latest, rounded down, kept between 0 and 720.
    examples
      shiftLimits("feed", 36000000, 36030000, nothing, []) => { minOffset: -720, maxOffset: 0 }
      shiftLimits("diaper", 36000000, 36600000, nothing, []) => { minOffset: -720, maxOffset: 10 }
      shiftLimits("wakeUp", 21185000, 21185000, { start: 20570000, end: 21185000 }, []) => { minOffset: -9, maxOffset: 0 }
      shiftLimits("wakeUp", 21185000, 22000000, { start: 20570000, end: 21185000 }, [{ start: 21600000, end: nothing }]) => { minOffset: -9, maxOffset: 6 }
      shiftLimits("sleepStart", 36000000, 37800000, { start: 36000000, end: nothing }, [{ start: 30000000, end: 35100000 }]) => { minOffset: -15, maxOffset: 30 }
      shiftLimits("sleepStart", 36000000, 37800000, { start: 36000000, end: 36600000 }, []) => { minOffset: -720, maxOffset: 9 }
      shiftLimits("wakeUp", 100000000, 100000000, { start: 10000000, end: 100000000 }, []) => { minOffset: -720, maxOffset: 0 }
  how
    decide a wake-up stops at the first whole minute at least a minute after the start, to the second (from a start
           at 5:42:50, a wake-up at 5:53:05 goes back to 5:44:05, "−9m")
      because the offset moves the time in whole minutes from where it opened, and a sleep under a minute is a
              cancel (SleepEnding), not a sleep
    decide sleeps that only touch do not overlap: a start may go back to the previous sleep's end, a wake-up up to
           the next sleep's start
      because a baby often wakes and falls asleep again in the same minute
    decide 12 hours each way at most
      because the watch has no date picker; older times are fixed on the phone's History
  sources
    wear/src/main/kotlin/com/ffmathy/pooparazzi/wear/MainViewModel.kt (timeDraft, ceilMinutes)
    ail/watch/time/watch-time.ail.md, "a wake-up stays a minute after the sleep's start"
```
