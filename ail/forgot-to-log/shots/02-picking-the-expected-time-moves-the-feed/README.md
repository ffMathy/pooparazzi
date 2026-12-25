# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "7:05 AM · was 7:34 AM" and the Expected 7:05 AM chip was filled with a check (picked). After tapping Food, the Lamp reads "Last fed", 29m, "7:05 AM · Food", which is the expected time (30 minutes after the 6:34 AM feed, to the nearest 5 minutes).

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

- Food feeds 3 days ago at 6:00 and 6:30 AM
- Food feeds 2 days ago at 6:00, 6:30 and 7:00 AM
- Food feeds 1 day ago at 6:00, 6:30 and 7:00 AM
- Food logged an hour ago, at 6:34 AM today
- Food logged through the sheet at the expected time, 7:05 AM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. 👁 watched, 0.6 s after click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 98,372">

5. 👁 watched, 1.1 s after click at 98,372<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 98,372">

6. 👁 watched, click at 159,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,576">

7. 👁 watched, 0.6 s after click at 159,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 159,576">

8. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 159,576">

9. 👁 watched, 1.6 s after click at 159,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 159,576">

10. 👁 watched, 2.1 s after click at 159,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,576">

11. 👁 watched, 2.6 s after click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 159,576">

12. 👁 watched, 3.1 s after click at 159,576<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 159,576">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
