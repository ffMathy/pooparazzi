# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with only Food logged an hour ago (Lamp: "Last fed 1h 00m, 9:36 AM · Food"), tapping Feed opened the Feed sheet at 10:36 AM. Under the nudges −15m, −10m, −5m and +5m come Breast, Bottle, Food and Just the time directly, with no "Expected" chip anywhere on the sheet, and it stayed so for the 3 seconds watched.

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
- a fresh install (New: US, without the sample week) with one Food logged an hour ago, at 9:36 AM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 1h” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 1h” at 620,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “food 1h” at 620,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 1h” at 620,496">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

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
