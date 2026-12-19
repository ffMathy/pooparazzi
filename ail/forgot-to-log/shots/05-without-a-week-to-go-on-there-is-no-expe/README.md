# ForgotToLog · without a week to go on there is no Expected

✅ **Holds.** On a fresh install with Food logged at 2:46 PM ("Last fed … 1 h 00 m"), tapping Feed opens the sheet "Feed 3:46 PM". Under the nudges (−15m, −10m, −5m, +5m) come Breast, Bottle, Food and Just the time, with no "Expected" chip. The screen reader list has no Expected either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: without a week to go on there is no Expected
Given Food logged an hour ago on a fresh install
When the parent taps Feed
Then the sheet offers no Expected
```

**Test data**

- on a fresh US install, one Food feed logged at 2:46 PM, an hour before now, by nudging the Feed sheet back 4 × 15 minutes

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 52,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,371">

7. after: click at 52,371<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,371">

8. after: click at 52,371<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,371">

9. after: click at 52,371<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,371">

10. after: click at 159,575<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,575">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="without a week to go on there is no Expected: the final screen">
