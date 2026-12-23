# ClockMinutes

The minutes between two times as a wall clock shows them: a pee at 13:44:30
read at 14:32:10 is 48 minutes ago, matching the "13:44" and "14:32" beside it,
where the raw time between them is 47 minutes and 40 seconds.

```ail
node ClockMinutes : fn   level: 3-system
  why   Every duration on screen sits beside clock times; it must be their
        difference, or a parent reads "47m" between 13:44 and 14:32.   <- Timing
  what
    clockMinutesBetween(from: integer, to: integer) -> integer
      — from and to are moments; the minute number of to less the minute number of from, never below 0; a moment's minute number is its
        milliseconds divided by 60 000, rounded down (towards earlier, for moments before 1970 too)
    examples
      clockMinutesBetween(49470000, 52330000) => 48
      clockMinutesBetween(59000, 61000) => 1
      clockMinutesBetween(60000, 119999) => 0
      clockMinutesBetween(61000, 59000) => 0
      clockMinutesBetween(-1, 0) => 1
  how
    decide minute numbers, not elapsed time
      because the duration must agree with the two clock times printed beside it
      rejected elapsed milliseconds rounded down because 13:44:30 to 14:32:10 then reads 47m between "13:44" and "14:32"
    decide only displayed durations use it; the one-minute cancel and the five-second same-log window measure real time
      because those rules are about how long the parent actually waited, not about what the clock shows
  sources
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/model/ClockMinutes.kt
    docs/design/DESIGN_SPEC.md §7 (durations in whole clock minutes)
```
