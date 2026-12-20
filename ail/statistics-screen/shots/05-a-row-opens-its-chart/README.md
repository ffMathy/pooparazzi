# StatisticsScreen · a row opens its chart

✅ **Holds.** When Statistics opened, Poop was the selected row with its chart open. After tapping Feeds, Feeds' chart shows (Feeds per day, 20 Nov – 19 Dec, bars with Breast/Bottle/Food/Just the time legend), TalkBack reads "Feeds. Last 30 days: 2.0 a day. · selected", and Poop is closed with its chevron and no chart, read "Poop. Last 30 days: 0.3 a day." without selected.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- a new US install with four days logged: feed 8:00, bottle 11:00, pee 9:00 (pee+poop 4 and 2 days ago), sleep 12:00–13:30

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 246,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 246,27">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

**The screen it ended on**, after: click at 150,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
