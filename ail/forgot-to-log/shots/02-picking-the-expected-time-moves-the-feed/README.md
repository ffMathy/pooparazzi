# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected and then Food, the sheet's time read "12:10 AM, was 12:39 AM" and the chip "Expected 12:10 AM" was selected. 12:10 AM is 30 minutes after the 11:39 PM feed, rounded to 5 minutes. The Lamp now reads "Last fed" 29 m, "12:10 AM · Food". The "Couldn't save" chip is because this phone has no Play services, as the harness notes say.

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

- a week of feeds 30 minutes apart around midnight: three on each of the two previous days (00:00, 00:30, 01:00), two the day before those (00:15, 00:45), and Food logged 1 hour ago

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,441">

3. after: click at 84,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 84,553">

4. after: click at 102,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 102,372">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
