# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "Last fed 30m, 12:47 PM · Food"), tapping Feed opened the Feed sheet at 1:17 PM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly; no "Expected" chip is offered anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 12:30; food 3d 13:00; food 2d 1…”
- Food 3 days ago at 12:30 and 13:00
- Food 2 days ago at 12:30, 13:00 and 13:30
- Food 1 day ago at 12:30, 13:00 and 13:30
- Food today 30 minutes ago (12:47 PM, with the phone's time at 1:17 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 12:30; food 3d 13:00; food 2d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 12:30; food 3d 13:00; food 2d 1…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 12:30; food 3d 13:00; food 2d 1…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 12:30; food 3d 13:00; food 2d 1…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
