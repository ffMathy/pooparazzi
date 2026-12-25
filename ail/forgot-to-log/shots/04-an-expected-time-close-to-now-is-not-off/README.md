# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week's feeds logged and the Lamp reading "Last fed 30m, 7:10 PM · Food", tapping Feed opened the Feed sheet at 7:40 PM. Directly under the nudges (−15m, −10m, −5m, +5m) come Breast, Bottle, Food and Just the time: the sheet offers no "Expected" chip, and none appeared in the 3 seconds watched.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 18:30; food 3d 19:00; food 2d 1…”
- Food three days ago at 18:30 and 19:00
- Food two days ago at 18:15, 18:45 and 19:15
- Food yesterday at 18:15, 18:45 and 19:15
- Food today 30 minutes ago (7:10 PM, with the time now 7:40 PM)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 18:30; food 3d 19:00; food 2d 1…” at 630,496">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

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
