# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (10:21 PM, now 11:21 PM), the Feed sheet shows the nudges −15m, −10m, −5m and +5m, followed directly by Breast, Bottle, Food and Just the time. There is no "Expected" chip under the nudges or anywhere else on the sheet.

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
- a fresh US install with one log: Food an hour ago (Fri 25 Dec 22:21, now 23:21)

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1h” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 630,496">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
