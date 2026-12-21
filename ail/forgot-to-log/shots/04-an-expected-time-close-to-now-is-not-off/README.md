# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week of 30-minute feeds logged and Food logged 30 minutes ago (Lamp: "Last fed 30m", 2:13 PM), tapping Feed opens the sheet at 2:43 PM. Under the nudges (−15m, −10m, −5m, +5m disabled) it goes straight to Breast, Bottle, Food and Just the time, with no "Expected" chip. TalkBack also reads the +5m button followed directly by Breast.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 13:30; food 3d 14:00; food 2d 1…”
- food at 13:30 and 14:00 three days ago; 13:30, 14:00 and 14:30 two days ago and one day ago; and Food logged 30 minutes ago, on a US install

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,526">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 13:30; food 3d 14:00; food 2d 1…” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
