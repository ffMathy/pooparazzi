# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "Last fed 30m, 1:56 AM · Food"), tapping Feed at 2:26 AM opened the Feed sheet. Under the time 2:26 AM it shows only the nudges −15m, −10m, −5m and +5m, then Breast, Bottle, Food and Just the time. No "Expected" is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 01:00; food 3d 01:30; food 2d 0…”
- Food 3 days ago at 01:00 and 01:30
- Food 2 days ago at 01:00, 01:30 and 02:00
- Food 1 day ago at 01:00, 01:30 and 02:00
- Food 30 minutes ago (1:56 AM, with the phone at 2:26 AM)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 620,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 620,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 620,496">

5. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.6 s after click at 359,712">

6. 👁 watched, click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,552">

7. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 85,552">

8. 👁 watched, 2.1 s after click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 85,552">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
