# StatisticsScreen · a row opens its chart

✅ **Holds.** When Statistics opened, Poop's chart was showing and Feeds, Pee and Sleep were closed. After one tap on Feeds, the Feeds card shows its chart (24 Nov to 23 Dec, with the Breast/Bottle/Food/Just the time legend) and is read as selected, while Poop is closed, showing only "0.3" and a chevron.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- a new install with four days logged (20 to 23 Dec): each day a feed at 8:00, a pee diaper at 9:00 (with poop four and two days ago), a bottle at 11:00 and a sleep from 12:00 to 13:30

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 358,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 358,712">

3. after: click at 247,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 247,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

**The screen it ended on**, after: click at 70,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
