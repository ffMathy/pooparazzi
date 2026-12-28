# EstimateLeft

How an estimate of what comes next reads against the clock: the time left,
rounded up to whole 5 minutes ("3h 00m", "55m"), "soon" in its last 5 minutes,
then "now" once due, never a time in the past; and its clock time to the
nearest 5 minutes ("around 8:15 PM").

```ail
node EstimateLeft : fn   level: 3-system
  why   Home, the widgets, the watch and the notifications all say how long until an
        estimate; a week's typical gap is no minute-exact promise, and a guess must
        never say how long ago it passed.   <- Timing
  what
    STEP_MILLIS: integer = 300000
    type EstimateState = "in" | "soon" | "now"
    estimateState(at: integer, now: integer) -> EstimateState
      — at and now are moments; "now" once now has reached at, "soon" while less than STEP_MILLIS is left, else "in"
    estimateLeftMillis(at: integer, now: integer) -> integer
      — the time from now until at, rounded up to whole STEP_MILLIS; 0 when the state is "soon" or "now"
    estimateClock(at: integer) -> integer
      — at, a moment from 1970 on, to the nearest whole STEP_MILLIS, half way rounding up
    examples
      estimateState(1000000, 1000000) => "now"
      estimateState(1000000, 2000000) => "now"
      estimateState(1000000, 700001) => "soon"
      estimateState(1000000, 700000) => "in"
      estimateLeftMillis(1000000, 700000) => 300000
      estimateLeftMillis(10800000, 0) => 10800000
      estimateLeftMillis(10800001, 0) => 11100000
      estimateLeftMillis(1000000, 900000) => 0
      estimateLeftMillis(1000000, 1000000) => 0
      estimateClock(150000) => 300000
      estimateClock(149999) => 0
      estimateClock(1800000) => 1800000
  how
    decide rounded up, never down: "in 55m" for 51 minutes left
      because a week's typical gap is no minute-exact promise, and a parent is better early than late
    decide "soon" under 5 minutes, then "now" from the moment it is due, for as long as it stays due
      because a rounded-up "5m" under 5 minutes would read as more than is left, and an estimate never says how long
              ago it passed (V1_ADDITIONS §9; commit 665a924)
  sources
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/domain/Forecast.kt (Expected.remainingMillis, isDue, roundedAtMillis)
    ail/home-status/forecast-lines/forecast-lines.ail.md, "the line is the time left alone, rounded up to 5 minutes"
```
