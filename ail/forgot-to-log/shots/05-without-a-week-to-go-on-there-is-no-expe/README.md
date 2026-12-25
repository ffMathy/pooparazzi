# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (Lamp: "Last fed 1h 00m, 1:27 AM · Food"), tapping Feed opened the Feed sheet at 2:27 AM. It shows the nudges −15m, −10m, −5m and +5m, directly followed by Breast, Bottle, Food and Just the time. No "Expected" chip is offered anywhere on the sheet, and none appeared during the 3 seconds watched.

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
- a fresh install (New: US) with one log only: Food an hour ago, at 1:27 AM with the time now 2:27 AM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 630,496">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “food 1h” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 630,496">

5. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.1 s after click at 359,712">

6. 👁 watched, click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,553">

7. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 85,553">

8. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 85,553">

9. 👁 watched, 3.1 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 85,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
