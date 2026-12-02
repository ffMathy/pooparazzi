# The Statistics chart

The open row's stacked bar chart: one bar per day of the range, its kinds
stacked in the bar (feeds by type, pee and poop alone or together, sleep by
night and by day) with each one's average per day in the legend, the range's
average as a dashed line, a pressed bar's day, value and kinds, and grey bars
for days unlike the others.

```ail
node StatisticsChart : flow   level: experience
  why   An average hides a trend and an odd day; the chart shows both, and a day the
        parent half forgot must not drag the average down. A count hides its mix:
        "8 feeds" reads differently as 8 breast feeds or as 5 and 3 bottles, and a
        parent weaning or a doctor asking "how much of it is by night?" needs to see
        how the mix moves.   <- StatisticsScreen
  what
    Scenario: the open row's chart
      Given poop diapers at 9:00 AM on each of the last four days, and one more at 1:00 PM yesterday
      When the parent opens Statistics
      Then Poop's chart reads its scale "2", the range's first and last dates, and the range's name
      And its legend reads "Poop only 1.3" and "Pee + poop 0.0"
      And it is spoken "Poop per day," the range's dates, "Highest 2 on" yesterday, "Lowest 1 on" two days ago, "Days before" the first counted day "are left out.", then "Poop only 1.3 a day. Pee + poop 0.0 a day."
    Scenario: pressing a bar shows its day, value and kinds
      Given the same poops
      When the parent presses yesterday's bar, then presses it again
      Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
    Scenario: Feeds' chart stacks the feed types
      Given on each of the last four days a Breast feed at 7:00 AM, a Bottle at 11:00 AM and a feed with Just the time at 3:00 PM, and Food at 6:00 PM yesterday
      When the parent opens Statistics, then taps Feeds
      Then Feeds reads "3.3"
      And the legend reads "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0"
      And it is spoken with "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day."
      And pressing yesterday's bar reads yesterday's short date, "· 4", and the legend "Breast 1", "Bottle 1", "Food 1" and "Just the time 1"
    Scenario: Sleep's chart stacks night and day
      Given on each of the last four days a sleep from 12:00 PM to 1:30 PM and another from 9:00 PM to 11:00 PM
      When the parent opens Statistics, then taps Sleep
      Then Sleep reads "3h 30m"
      And the legend reads "By night 2h 00m" and "By day 1h 30m"
    Scenario: an unusual day is grey and left out of the average
      Given sleeps from 12:00 PM to 1:30 PM on each of the last five days, and another from 3:00 PM to 7:00 PM yesterday
      When the parent opens Sleep
      Then Sleep reads "1h 30m"
      And the chart shows "Unusual day" and "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."
      And it is spoken with "1 day unlike the others is left out of the average."
      And pressing yesterday's bar reads yesterday's short date, "· 5h 30m · Unusual"
  how
    decide one bar per day up to 62 days; longer ranges use 7-day bars cut from the end; a bar is the average per counted day, a gap draws nothing, a real zero draws a 2dp mark
      because there are never more than 62 bars, and a zero must be told from a gap (V1_ADDITIONS §8.4)
    decide a stacked bar chart: each row's entries split into kinds, stacked in each bar from the bottom in a fixed order, the bar's height the row's total
      because the mix, not only the total, is what changes as a baby grows; the parent asked for stacked bars of the types of feeding with the count of each (2026-12-02)
      rejected stacked lines because the parent tried them and asked for bars (2026-12-02)
      rejected one bar per kind side by side because the total, which the row's average is, would then not be drawn
    decide the kinds: Feeds by type, Breast, Bottle, Food and Just the time (no type); Pee as Pee only and Pee + poop; Poop as Poop only and Pee + poop; Sleep as By night (minutes asleep between 7:00 PM and 7:00 AM) and By day
      because these are the choices a parent makes when logging, and night is the Typical day's own 7:00 PM to 7:00 AM; the kinds of a row always add up to its total
    decide each kind's average is its total over the row's averaged days, rounded on its own as the row's is (tenths, or whole minutes), so the kinds' averages can be 0.1 or a minute off the row's
      because each number then means the same as the row's: per counted day, unusual days left out
    decide the scale is counts up to the next whole number (at least 1), sleep up to the next whole hour
      because of V1_ADDITIONS §8.4
    decide a counted day more than 3 scaled median absolute deviations from the middle day is unusual for that kind, with a minimum tolerance (counts at least 40 % and 1 off, sleep a quarter of the usual day); under 3 counted days none is; its bar is grey, unstacked, left out of the average and named in the readout and the spoken summary
      because a half-logged or double-logged day, a forgotten night or a sleep left running must not move the average (V1_ADDITIONS §8.2; commit d508ffa)
    decide pressing, dragging or hovering picks the bar under the pointer: the others fade to 35 %, its readout ("Thu 26 Nov · 2", "· Unusual" for a grey bar) replaces the dates, and the legend shows its kinds' values (a day's whole counts, a 7-day bar's averages); it stays until the same bar is pressed again, the column scrolls or a mouse leaves
      because it is a visual aid only; TalkBack keeps the chart's one summary, which already names the highest and lowest bars and every kind's average (V1_ADDITIONS §8.4; commit dd02fc3)
    decide the spoken summary names the highest and the lowest bar, the latest one on a tie, says which days are left out, then each kind's average per day in the legend's order
      because "unknown, confirm with the owner" for the tie-break: seen driving the app ("Highest 2 on Thursday 26 November. Lowest 2 on Thursday 26 November.")
  look
    The block: the scale label in type.labelSmall over a 1dp color.outline.variant hairline; the plot full width × 112dp; bars
      60 % of their slot (2–12dp wide, at least 3dp tall), radius 3dp at the top; in each bar the kinds stacked from the
      bottom in the legend's order, the first in the row's strong colour and the next ones blended toward
      color.surface.container by 40 %, 60 % and 75 %, with a 1dp color.surface.container seam between two kinds; an unusual
      bar whole in color.outline; the average a dashed 2dp color.text.dim line on a 4dp halo of color.surface.container;
      the first and last dates (or the readout, centred under the bar, type.labelSmall color.text); the legend's kinds, a
      12dp rounded square of each fill then its name and value in type.labelSmall color.text, wrapping; then the range,
      the unusual-day legend (a grey bar) and the notes
  copy
    chart.legend.unusual  "Unusual day"
    chart.note.unusual    "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."
    chart.note.gaps       "Days with no feeds logged are left out." "Days with no diapers logged are left out." "Days with no sleep logged are left out."
    chart.empty           "Nothing logged on these days."
    chart.readout         "{short date} · {value}"  "{short date} · {value} · Unusual"   ; "Thu 26 Nov · 2"
    chart.spoken          "{kind} per day, {first} to {last}. Highest {value} on {day}. Lowest {value} on {day}."
    chart.spoken.unusual  "1 day unlike the others is left out of the average."
    chart.spoken.before   "Days before {date} are left out."
    chart.kinds.feeds     "Breast" "Bottle" "Food" "Just the time"
    chart.kinds.pee       "Pee only" "Pee + poop"
    chart.kinds.poop      "Poop only" "Pee + poop"
    chart.kinds.sleep     "By night" "By day"
    chart.legend.kind     "{kind} {value}"   ; "Breast 5.1", "By night 9h 30m", "Food 1" for a picked day
    chart.spoken.kind     "{kind} {value} a day."   ; "Breast 5.1 a day.", "By night 9 hours 30 minutes a day."
  sources
    the parent, 2026-12-02: "show stacked line charts of different types of feeding and the counts of each, maybe the same in
      the other types too", with a screenshot of the Feeds bar chart; then, having seen stacked lines, "It needs to be bar
      charts stacked, not line charts stacked"
    docs/design/V1_ADDITIONS.md §8.2 (unusual days), §8.4 (chart, picking a bar), §8.5 (TalkBack)
    commits dd02fc3 (press or hover a bar), d508ffa (grey unusual days), 596819c
    driven on Robolectric, 2026-11-27: poops on four days (scale "2", "Thu 26 Nov · 2" on a press, gone on the second), sleeps
      with one long day (grey, left out)
    app/src/main/kotlin/com/ffmathy/pooparazzi/phone/ui/statistics/StatisticsChart.kt, StatisticsText.kt
```
