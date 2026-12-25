# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week logged and Food logged 30 minutes ago (10:51 PM, now 11:21 PM), tapping Feed opened the Feed sheet. It shows only the nudges −15m, −10m, −5m and +5m, followed directly by Breast, Bottle, Food and Just the time. No "Expected" chip is offered.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 22:00; food 3d 22:30; food 2d 2…”
- Food 3 days ago at 22:00 and 22:30
- Food 2 days ago at 21:45, 22:15 and 22:45
- Food 1 day ago at 21:45, 22:15 and 22:45
- Food today 30 minutes ago (10:51 PM, with the phone's time at 11:21 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 22:00; food 3d 22:30; food 2d 2…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 22:00; food 3d 22:30; food 2d 2…” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 3d 22:00; food 3d 22:30; food 2d 2…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 22:00; food 3d 22:30; food 2d 2…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
