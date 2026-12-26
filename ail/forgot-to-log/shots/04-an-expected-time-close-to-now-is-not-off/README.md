# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and the last Food at 9:36 PM (about 30 minutes ago), tapping Feed opened the sheet at 10:07 PM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 21:00; food 3d 21:30; food 2d 2…”
- Food 3 days ago at 21:00 and 21:30
- Food 2 days ago at 21:00, 21:30 and 22:00
- Food 1 day ago at 21:00, 21:30 and 22:00
- Food today 30 minutes ago (9:36 PM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 21:00; food 3d 21:30; food 2d 2…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
