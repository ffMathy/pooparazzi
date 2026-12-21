# StatisticsScreen · a row opens its chart

✅ **Holds.** On opening, Poop's chart was the open one (seen before step 8). After tapping Feeds, the Feeds card shows its chart: bars from 21 Nov to 20 Dec, a dashed 'Last 30 days' line at 2, and the Breast/Bottle/Food/Just the time legend. Poop is collapsed with a chevron and shows only '0.3'. The screen reader also lists 'Feeds … selected' and 'Feeds per day…'.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- a new US install whose last four days each have a feed at 08:00, a Bottle at 11:00, a pee at 09:00 (pee+poop four and two days ago) and a sleep from 12:00 to 13:30

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,526">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

7. after: click at 246,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 246,27">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
