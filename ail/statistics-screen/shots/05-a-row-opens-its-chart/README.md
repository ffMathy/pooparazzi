# StatisticsScreen · a row opens its chart

✅ **Holds.** On opening Statistics, Poop's chart was the one open (Feeds, Pee and Sleep closed). After one tap on Feeds, the Feeds card shows its chart (bars from 27 Nov to 26 Dec, with the legend Breast 0.0, Bottle 1.0, Food 0.0, Just the time 1.0), and Poop is closed: only its 0.3 and a chevron show, with no chart.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- On each of the last four days (23-26 Dec): a feed at 8:00 AM, a bottle at 11:00 AM, a pee diaper at 9:00 AM (with poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM, logged through the Logs box and New: US

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 247,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 247,27">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
