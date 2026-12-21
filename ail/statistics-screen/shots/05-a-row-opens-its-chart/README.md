# StatisticsScreen · a row opens its chart

✅ **Holds.** On opening Statistics, Poop's chart was the open row. After tapping Feeds, Feeds shows its chart (2.0, bars to 20 Dec, legend Breast 0.0, Bottle 1.0, Food 0.0, Just the time 1.0). Poop now shows only its chevron and "0.3" with no chart, and Pee and Sleep are closed too.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- New: US sample: on each of the last four days a feed at 8:00, a bottle at 11:00, a pee diaper at 9:00 (pee+poop four and two days ago) and a sleep from 12:00 to 13:30

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 246,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 246,27">

**The screen it ended on**, after: click at 150,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
