# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time read "3:10 PM" followed by "was 3:39 PM", and the "Expected 3:10 PM" chip was filled with a check. After tapping Food, the Lamp reads "Last fed", 30 m, "3:10 PM · Food", which is the expected time (30 minutes after the 2:40 PM feed).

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

- Food at 14:00, 14:30 and 15:00 on each of the two days before today
- Food at 14:00 and 14:30 three days ago
- Food today at 14:40, about an hour before the phone's time of 15:39
- Food logged through the Feed sheet at the expected time, 3:10 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 98,372<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 98,372">

7. 👁 watched, 0.7 s after click at 160,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 160,576">

8. 👁 watched, 1.3 s after click at 160,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.3 s after click at 160,576">

9. 👁 watched, 1.9 s after click at 160,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.9 s after click at 160,576">

10. 👁 watched, 2.5 s after click at 160,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.5 s after click at 160,576">

11. 👁 watched, 3.1 s after click at 160,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 160,576">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
