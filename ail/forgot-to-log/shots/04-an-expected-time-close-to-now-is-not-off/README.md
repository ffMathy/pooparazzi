# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With Food last logged at 7:05 AM (30m ago) and the time now 7:35 AM, the Feed sheet shows the nudges −15m, −10m, −5m and +5m, followed directly by Breast, Bottle, Food and Just the time. No "Expected" chip is offered, and none appeared in the 3 seconds watched after the tap.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 06:00; food 3d 06:30; food 2d 0…”
- Food 3 days ago at 6:00 and 6:30 AM
- Food 2 days ago at 6:00, 6:30 and 7:00 AM
- Food 1 day ago at 6:00, 6:30 and 7:00 AM
- Food today at 7:05 AM, 30 minutes before now (7:35 AM)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 06:00; food 3d 06:30; food 2d 0…” at 630,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 06:00; food 3d 06:30; food 2d 0…” at 630,497">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 06:00; food 3d 06:30; food 2d 0…” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 06:00; food 3d 06:30; food 2d 0…” at 630,497">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,552">

8. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 85,552">

9. 👁 watched, 2.1 s after click at 85,552<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 85,552">

10. 👁 watched, 3.1 s after click at 85,552<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 85,552">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
