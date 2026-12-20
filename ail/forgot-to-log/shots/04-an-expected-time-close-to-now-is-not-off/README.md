# ForgotToLog · an expected time close to now is not offered

✅ **Holds.** With the week logged and Food 30 minutes ago (Lamp: "Last fed 30m, 5:11 AM · Food"), tapping Feed opens the sheet at 5:41 AM. Its nudges (−15m, −10m, −5m, +5m disabled) are followed directly by Breast, Bottle, Food and Just the time. The screen reader lists no Expected chip, so the sheet offers no Expected.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an expected time close to now is not offered
Given the same week, and Food logged 30 minutes ago
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “feed 3d 05:00; feed 3d 05:30; feed 2d 0…”
- feeds 30 minutes apart around 5 AM: Thu 17 Dec 05:00 and 05:30; Fri 18 Dec and Sat 19 Dec 04:30, 05:00 and 05:30
- Food logged at 05:11 today, 30 minutes before now (05:41)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,525<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,525">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,525<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 3d 05:00; feed 3d 05:30; feed 2d 0…” at 640,525">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="an expected time close to now is not offered: the final screen">
