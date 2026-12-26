# StatisticsScreen · a row opens its chart

✅ **Holds.** Statistics opened with Poop's chart showing and Feeds, Pee and Sleep closed. After one tap on Feeds, Feeds' chart shows (bars for 26 Nov – 25 Dec with the Breast/Bottle/Food/Just the time legend, spoken "Feeds. Last 30 days: 2.0 a day. selected"), and Poop is closed: just "0.3" with a chevron and no chart.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a row opens its chart
Given the same four days
When the parent opens Statistics, then taps Feeds
Then Poop's chart shows first, and after the tap Feeds' chart shows and Poop's is closed
```

**Test data**

- on each of the last four days: a feed at 8:00 AM, a bottle at 11:00 AM, a pee diaper at 9:00 AM (with poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.2 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 247,27">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. 👁 watched, 0.6 s after click at 160,156<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 160,156">

8. 👁 watched, 1.1 s after click at 160,156<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,156">

9. 👁 watched, 1.6 s after click at 160,156<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 160,156">

10. 👁 watched, 2.1 s after click at 160,156<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,156">

**The screen it ended on**, after: click at 160,156

<img src="final.png" width="512" alt="a row opens its chart: the final screen">
