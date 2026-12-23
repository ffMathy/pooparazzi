# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (Lamp: 1h 00m, 6:29 PM · Food), tapping Feed opened the Feed sheet at 7:29 PM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the sheet.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: without a week to go on there is no Expected
Given Food logged an hour ago on a fresh install
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- typed “food 1h”
- a fresh install (New: US, no sample week) with one log: Food an hour ago, Wed 23 Dec 18:29, the phone's time being 19:29

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 630,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 630,497">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1h” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
