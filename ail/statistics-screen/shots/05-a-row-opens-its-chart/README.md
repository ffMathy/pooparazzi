# StatisticsScreen · a row opens its chart

✅ **Holds.** On opening Statistics, Poop's chart showed first with Feeds, Pee and Sleep closed. After one tap on Feeds, the Feeds card shows its chart (24 Nov to 23 Dec, bars on the last three days, legend Breast/Bottle/Food/Just the time) and is read as selected, while Poop shows only "0.3" with a closed chevron and no chart.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- a fresh US install with four days logged: each day a feed at 8:00 AM, a bottle at 11:00 AM, a pee diaper at 9:00 AM (with poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 247,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 247,27">

**The screen it ended on**, after: click at 159,180

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
