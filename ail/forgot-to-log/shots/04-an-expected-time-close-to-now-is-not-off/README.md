# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the same week logged and Food logged 30 minutes ago (Lamp: "30m", "3:06 PM · Food"), tapping Feed opened the Feed sheet at 3:36 PM. It shows the nudges −15m, −10m, −5m and +5m, followed directly by Breast, Bottle, Food and Just the time. There is no "Expected" chip anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1d 14:30; food 1d 15:00; food 1d 1…”
- Food at 14:30, 15:00 and 15:30 on each of the two days before today (Fri 25 and Thu 24 Dec)
- Food at 14:30 and 15:00 three days ago (Wed 23 Dec)
- Food logged 30 minutes ago (3:06 PM, with the time now 3:36 PM)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 1d 14:30; food 1d 15:00; food 1d 1…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1d 14:30; food 1d 15:00; food 1d 1…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: wait 8 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 8 s">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
