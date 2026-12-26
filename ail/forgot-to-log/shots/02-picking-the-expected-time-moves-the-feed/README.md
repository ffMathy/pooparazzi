# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** With Food last logged at 8:53 AM and the week's feeds 30 minutes apart, tapping Expected made the sheet's time read "9:25 AM · was 9:54 AM", with "Expected 9:25 AM" picked (filled, with a check). After tapping Food, the Lamp reads "Last fed", 29 m, "9:25 AM · Food", and the screen reader line says "Last feed, food, 29 minutes ago, at 9:25 AM".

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

- Food logged at 8:30, 9:00 and 9:30 on each of the two days before today (24 and 25 Dec)
- Food logged at 8:30 and 9:00 three days ago (23 Dec)
- Food logged an hour ago today, at 8:53 AM
- Food logged through the Feed sheet at the expected time, 9:25 AM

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

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
