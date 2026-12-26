# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago ("4:00 AM · Food", now 4:30 AM), the Feed sheet shows 4:30 AM, the nudges −15m, −10m, −5m and +5m, and directly below them Breast, Bottle, Food and Just the time. There is no "Expected" chip anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 03:00; food 3d 03:30; food 2d 0…”
- Feeds (Food) three days ago at 03:00 and 03:30
- Feeds (Food) two days ago at 03:00, 03:30 and 04:00
- Feeds (Food) yesterday at 03:00, 03:30 and 04:00
- Food logged 30 minutes ago, at 4:00 AM with the phone's time at 4:30 AM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 03:00; food 3d 03:30; food 2d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 03:00; food 3d 03:30; food 2d 0…” at 620,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “food 3d 03:00; food 3d 03:30; food 2d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 03:00; food 3d 03:30; food 2d 0…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
