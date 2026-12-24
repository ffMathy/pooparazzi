# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 1:21 AM and the time now 2:21 AM, tapping Feed showed "Expected 1:50 AM" under the nudges, outlined and not picked (1:21 + 30 min = 1:51, to the nearest 5 minutes 1:50). The Diaper sheet now open shows only the nudges -15m, -10m, -5m, +5m, then Pee, Poop and Save, with no Expected.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a forgotten feed is offered its expected time
Given feeds 30 minutes apart at about this time of day, three on each of the two days before today and two on the day before those, and Food logged an hour ago
When the parent taps Feed
Then under the nudges the sheet offers "Expected" with the time 30 minutes after that feed, to the nearest 5 minutes, not picked
And the Diaper sheet offers no Expected
```

**Test data**

- typed “food 1d 01:00; food 1d 01:30; food 1d 0…”
- feeds (food) at 01:00, 01:30 and 02:00 on each of the two days before today (Wed 23 and Tue 22 Dec)
- feeds (food) at 01:00 and 01:30 three days before today (Mon 21 Dec)
- Food logged an hour ago, at 1:21 AM (now Thu 24 Dec 2:21 AM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 01:00; food 1d 01:30; food 1d 0…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 01:00; food 1d 01:30; food 1d 0…” at 630,490">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 86,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 86,553">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 265,284<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 265,284">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
