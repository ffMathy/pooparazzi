# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "Last fed 30m, 5:13 AM · Food"), tapping Feed at 5:43 AM opened the Feed sheet. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 04:30; food 3d 05:00; food 2d 0…”
- Food feeds 30 minutes apart: 3 days ago at 04:30 and 05:00; 2 days ago at 04:30, 05:00 and 05:30; 1 day ago at 04:30, 05:00 and 05:30
- Food logged 30 minutes ago (5:13 AM, with the phone's time at 5:43 AM)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 04:30; food 3d 05:00; food 2d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 04:30; food 3d 05:00; food 2d 0…” at 630,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “food 3d 04:30; food 3d 05:00; food 2d 0…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 04:30; food 3d 05:00; food 2d 0…” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
