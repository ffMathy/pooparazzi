# StatisticsScreen · a row opens its chart

✅ **Holds.** When Statistics opened, Poop's row was open with its chart, as the step saved before the tap shows. After tapping Feeds, the Feeds card shows its chart: the 20 Nov to 19 Dec bars, the '2' dashed line and the Breast/Bottle/Food/Just the time legend. The screen reader reads it as 'Feeds. Last 30 days: 2.0 a day. · selected'. Poop now shows only '0.3' with a closed chevron and no chart, and Pee and Sleep are closed too.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- New: US install with four days logged: feed 08:00, pee 09:00 (pee+poop 4d and 2d ago), bottle 11:00 and sleep 12:00–13:30 on each day

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 247,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 247,26">

**The screen it ended on**, after: click at 160,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
