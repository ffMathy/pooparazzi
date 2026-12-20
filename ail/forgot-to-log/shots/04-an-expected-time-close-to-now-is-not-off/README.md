# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week's feeds 30 minutes apart and Food logged at 2:30 AM (30 minutes ago), the Feed sheet at 3:00 AM shows only the nudges and then Breast, Bottle, Food and Just the time. There is no "Expected" chip on screen or in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 3d 02:30; food 3d 03:00; food 2d 0…”
- food logs Thu 17 Dec 02:30 and 03:00; Fri 18 Dec 02:00, 02:30, 03:00; Sat 19 Dec 02:00, 02:30, 03:00; and Food today at 02:30 (30 minutes before now, Sun 20 Dec 03:00)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 02:30; food 3d 03:00; food 2d 0…” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 02:30; food 3d 03:00; food 2d 0…” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “food 3d 02:30; food 3d 03:00; food 2d 0…” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 02:30; food 3d 03:00; food 2d 0…” at 640,525">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
