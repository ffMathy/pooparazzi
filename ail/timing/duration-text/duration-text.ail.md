# DurationText

How a duration of whole minutes is written ("<1m", "48m", "2h 10m", "1h 07m",
"1d 3h") and spoken ("less than a minute", "48 minutes", "2 hours 10 minutes",
"1 day 3 hours"). The unit letters and spoken words come from the string
resources ("h" and "t" in Danish); this rule says which numbers and units.

```ail
node DurationText : fn   level: 3-system
  why   A duration reads the same on Home, History, the widgets, the notifications
        and the watch, short enough for a watch face and spoken in full.   <- Timing
  what
    type DurationUnit = "day" | "hour" | "minute"
    type DurationPart = { number: text, unit: DurationUnit }
    type SpokenPart = { count: integer, unit: DurationUnit }
    durationParts(minutes: integer) -> list of DurationPart
      — under 1 minute (or below 0): "<1" minute; under 60: the minutes; under 24 hours: the hours, then the minutes
        as two digits; from 24 hours: the days, then the hours, the minutes left out
    spokenParts(minutes: integer) -> list of SpokenPart
      — under 1 minute (or below 0): no parts, said as "less than a minute"; under 60: the minutes; under 24 hours:
        the hours, then the minutes unless they are 0; from 24 hours: the days, then the hours unless they are 0
    examples
      durationParts(0) => [{ number: "<1", unit: "minute" }]
      durationParts(-5) => [{ number: "<1", unit: "minute" }]
      durationParts(1) => [{ number: "1", unit: "minute" }]
      durationParts(48) => [{ number: "48", unit: "minute" }]
      durationParts(59) => [{ number: "59", unit: "minute" }]
      durationParts(60) => [{ number: "1", unit: "hour" }, { number: "00", unit: "minute" }]
      durationParts(67) => [{ number: "1", unit: "hour" }, { number: "07", unit: "minute" }]
      durationParts(130) => [{ number: "2", unit: "hour" }, { number: "10", unit: "minute" }]
      durationParts(1439) => [{ number: "23", unit: "hour" }, { number: "59", unit: "minute" }]
      durationParts(1440) => [{ number: "1", unit: "day" }, { number: "0", unit: "hour" }]
      durationParts(1620) => [{ number: "1", unit: "day" }, { number: "3", unit: "hour" }]
      spokenParts(0) => []
      spokenParts(1) => [{ count: 1, unit: "minute" }]
      spokenParts(48) => [{ count: 48, unit: "minute" }]
      spokenParts(120) => [{ count: 2, unit: "hour" }]
      spokenParts(130) => [{ count: 2, unit: "hour" }, { count: 10, unit: "minute" }]
      spokenParts(1440) => [{ count: 1, unit: "day" }]
      spokenParts(1620) => [{ count: 1, unit: "day" }, { count: 3, unit: "hour" }]
  how
    decide at most two units, the larger first
      because a duration fits a watch face's complication and a widget's row
    decide the minutes after hours always take two digits on screen ("1h 07m"), but not when spoken
      because the hero composition lines the numbers up; a screen reader says "1 hour 7 minutes"
    decide numbers and unit keys only; the letters and words come from the string resources
      because Danish writes "t" for hours and says "timer", and the rule stays the same
  sources
    core/src/main/kotlin/com/ffmathy/pooparazzi/core/format/DurationFormatter.kt
    docs/design/DESIGN_SPEC.md §7 (the duration grammar)
```
