# StatisticsScreen · a row opens its chart

✅ **Holds.** Statistics opened with Poop's chart showing and the other rows closed. After one tap on Feeds, the Feeds card shows its chart (24 Nov – 23 Dec, with the legend Breast 0.0, Bottle 1.0, Food 0.0, Just the time 1.0) and is read as selected, while Poop is closed, showing only "0.3" and a chevron.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- New US install seeded with four days (20 to 23 December), each with a feed at 8:00 AM, a pee diaper at 9:00 AM (with poop four and two days ago), a bottle at 11:00 AM and a sleep from 12:00 PM to 1:30 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.7 s after click at 359,712">

3. 👁 watched, click at 247,27<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 247,27">

4. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 247,27">

5. 👁 watched, click at 159,180<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 159,180">

6. 👁 watched, 1.1 s after click at 159,180<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,180">

7. 👁 watched, 2.1 s after click at 159,180<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,180">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
