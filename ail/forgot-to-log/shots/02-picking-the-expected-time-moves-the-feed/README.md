# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After one tap on Expected, the sheet's time line read "1:15 PM · was 1:43 PM" and "Expected 1:15 PM" was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 28 m, "1:15 PM · Food", and the screen reader line says "Last feed, food, 28 minutes ago, at 1:15 PM".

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

- Food three days ago at 13:00 and 13:30
- Food two days ago at 13:00, 13:30 and 14:00
- Food yesterday at 13:00, 13:30 and 14:00
- Food today an hour before the test, at 12:42 PM
- Food logged through the Feed sheet at the expected time, 1:15 PM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 86,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 86,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

5. 👁 watched, 0.9 s after click at 159,576<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.9 s after click at 159,576">

6. 👁 watched, 1.6 s after click at 159,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 159,576">

7. 👁 watched, 2.4 s after click at 159,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.4 s after click at 159,576">

8. 👁 watched, 3.1 s after click at 159,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 159,576">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
