# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "5:05 PM" followed by "was 5:34 PM", and the "Expected 5:05 PM" chip was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 29 m, "5:05 PM · Food", which is the expected time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the expected time moves the feed there
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected and then Food
Then the sheet's time reads the expected time, followed by "was" and the time now, and Expected is picked
And the Lamp reads "Last fed" at the expected time, with "Food"
```

**Test data**

- Food at 16:00, 16:30 and 17:00 on each of the two days before today
- Food at 16:00 and 16:30 three days ago
- Food logged an hour ago (4:34 PM, with the time now 5:34 PM)
- Food logged through the Feed sheet at the expected time, 5:05 PM

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 0.6 s after click at 98,372<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 98,372">

6. 👁 watched, 1.1 s after click at 98,372<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 98,372">

7. 👁 watched, click at 158,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 158,576">

8. 👁 watched, 0.7 s after click at 158,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 158,576">

9. 👁 watched, 1.1 s after click at 158,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 158,576">

10. 👁 watched, 1.6 s after click at 158,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 158,576">

11. 👁 watched, 2.1 s after click at 158,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 158,576">

12. 👁 watched, 2.6 s after click at 158,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 158,576">

13. 👁 watched, 3.1 s after click at 158,576<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 158,576">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
