# StatisticsScreen · a row opens its chart

✅ **Holds.** Opened fresh from Home, Statistics showed Poop's chart first with the other rows closed. After one tap on Feeds, the Feeds card shows its chart (bars at the 25 Dec end, the legend Breast/Bottle/Food/Just the time) and is read as "selected", while Poop is closed, showing only "0.3" and a chevron.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- four days of entries, 4 to 1 days ago: each day a feed at 8:00, a pee diaper at 9:00 (with poop four and two days ago), a bottle at 11:00 and a sleep from 12:00 to 13:30

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,712">

3. after: click at 247,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 247,27">

**The screen it ended on**, after: click at 160,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
