# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the sheet's time read the expected time (6:40 PM) followed by "was" and the time now, with Expected picked. After tapping Food, the Lamp reads "Last fed" with "6:40 PM · Food". That is 30 minutes after the 18:08 feed, rounded to 5 minutes.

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

- a week of feeds 30 minutes apart around 17:38–18:38 on the three days before today, logged through the New box
- Food logged an hour ago (18:08), then a new Food feed moved to the Expected 6:40 PM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 97,372<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 97,372">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
