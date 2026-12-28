# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (4:36 PM, now 5:36 PM), tapping Feed opened the Feed sheet. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the fully visible sheet.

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
- Fresh install (New: US) with one log: Food an hour ago (Sun 27 Dec 16:36, now 17:36)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 630,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 630,451">

3. after: click at 956,452<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,452">

4. after: type “food 1h” at 630,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 630,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

**The screen it ended on**, after: click at 86,553

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
