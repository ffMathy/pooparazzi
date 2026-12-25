# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (12:44 PM, Lamp 1h 01m), tapping Feed opened the sheet at 1:45 PM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the sheet, and none appeared in the 3 seconds watched.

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
- a fresh install (New: US, no sample week) with one log: Food at 12:44 PM, an hour before the tap on Feed

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 630,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1h” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 630,496">

5. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.2 s after click at 359,712">

6. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.2 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 85,553">

11. 👁 watched, 2.1 s after click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 85,553">

12. 👁 watched, 3.1 s after click at 85,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 85,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
