# StatisticsScreen · a row opens its chart

✅ **Holds.** When Statistics opened, Poop's row was the open one, showing its bar chart with the Poop only and Pee + poop legend. After tapping Feeds, the Feeds row shows its chart: bars from 20 Nov to 19 Dec, the Breast/Bottle/Food/Just the time legend and the Last 30 days line. Poop now shows only its chevron and "0.3", so its chart is closed. The screen reader also reads Feeds as "selected" and lists only the Feeds chart.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- a fresh US install with the sample four days: a feed at 8:00, a pee at 9:00 (pee+poop four and two days ago), a bottle at 11:00 and a sleep from 12:00 to 13:30 each day

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 246,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 246,27">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
