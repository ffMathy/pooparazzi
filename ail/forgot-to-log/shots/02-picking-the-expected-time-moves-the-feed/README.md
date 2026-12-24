# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time line read "1:50 AM · was 2:22 AM" and the Expected 1:50 AM chip was picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 32 m, "1:50 AM · Food", which is the expected time (30 minutes after the 1:21 AM feed, to the nearest 5 minutes).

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

- Food feeds at 1:00, 1:30 and 2:00 AM on each of the two days before today (22 and 23 Dec)
- Food feeds at 1:00 and 1:30 AM on the day before those (21 Dec)
- Food logged an hour ago, at 1:21 AM today (24 Dec)
- Food logged through the Feed sheet at the expected time, 1:50 AM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
