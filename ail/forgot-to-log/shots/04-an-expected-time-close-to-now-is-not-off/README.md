# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week's 30-minute feeds logged and Food logged 30 minutes ago (Lamp: "Last fed 30 m, 10:52 PM · Food"), tapping Feed opens the sheet at 11:22 PM. Under the nudges (−15m, −10m, −5m, +5m) it shows only Breast, Bottle, Food and Just the time, and offers no "Expected" chip. The screen reader list has no Expected item either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “feed 3d 22:30; feed 3d 23:00; feed 2d 2…”
- feeds 30 minutes apart at 22:30, 23:00 (3 days ago), 22:30, 23:00, 23:30 (2 days ago) and 22:30, 23:00, 23:30 (yesterday)
- Food logged 30 minutes ago (10:52 PM), on a fresh US install

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 956,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 956,527">

5. after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,526<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 3d 22:30; feed 3d 23:00; feed 2d 2…” at 640,526">

6. after: click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 363,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
