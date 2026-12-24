# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the sheet's time read "10:05 AM" followed by "was 10:33 AM", and the "Expected 10:05 AM" chip was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 29 m, "10:05 AM · Food", which is the expected time.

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

- Food logged at 9:00, 9:30 and 10:00 on each of the two days before today
- Food logged at 9:00 and 9:30 three days ago
- Food logged an hour ago today (9:33 AM, with the time now 10:33 AM)
- Food logged through the Feed sheet at the expected time, 10:05 AM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 103,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 103,372">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
