# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time moved to the expected 10:50 PM followed by "was" and the time now, with Expected picked (screen before the Food tap). After tapping Food, the Lamp reads "Last fed" at 10:50 PM · Food, which is 30 minutes after the 10:19 PM feed, rounded to 5 minutes.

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

- a week of feeds 30 minutes apart around 22:30–23:30 (3d: two, 2d: three, 1d: three) and Food logged an hour ago (10:19 PM)
- the feed moved to Expected 10:50 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 101,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 101,371">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
