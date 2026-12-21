# StatisticsScreen · a row opens its chart

✅ **Holds.** When Statistics opened, Poop's row was the one with its chart open; the step before the tap shows it. After tapping Feeds, the Feeds card shows its chart: '2' marked dashed, 21 Nov to 20 Dec, legend Breast 0.0 / Bottle 1.0 / Food 0.0 / Just the time 1.0. Poop now reads only '0.3' with a chevron, so it is closed, and Pee and Sleep are closed too. The screen reader also lists Feeds as the 'selected' radiobutton.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- typed “feed 4d 08:00; feed 3d 08:00; feed 2d 0…”
- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- on each of the four days before today: a feed at 8:00, a bottle at 11:00, a pee diaper at 9:00 (pee+poop 4 and 2 days ago), and a sleep from 12:00 to 13:30

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 3d 08:00; feed 2d 0…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 3d 08:00; feed 2d 0…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,526">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 247,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 247,27">

**The screen it ended on**, after: click at 150,175

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
