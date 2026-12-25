# ForgotToLog · a forgotten feed is offered its expected time

✅ **Holds.** With Food logged at 10:18 PM and the week's feeds 30 minutes apart, the Feed sheet offered "Expected 10:50 PM" under the nudges (10:48 rounded to the nearest 5 minutes), outlined and not picked. The Diaper sheet, on screen now at 11:19 PM, shows only the nudges, Pee, Poop, Save and Cancel, with no Expected.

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

- typed “food 3d 22:00; food 3d 22:30; food 2d 2…”
- feeds (Food) 3 days ago at 22:00 and 22:30
- feeds (Food) 2 days ago at 21:45, 22:15 and 22:45
- feeds (Food) 1 day ago at 21:45, 22:15 and 22:45
- Food logged 60 minutes ago, at 10:18 PM today

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 22:00; food 3d 22:30; food 2d 2…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 22:00; food 3d 22:30; food 2d 2…” at 630,496">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.2 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,553">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 265,283<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 265,283">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="a forgotten feed is offered its expected time: the final screen">
