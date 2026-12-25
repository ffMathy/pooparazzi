# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** With the week logged and Food an hour ago (10:18 PM), tapping Expected made the sheet's time read "10:50 PM · was 11:19 PM", with the "Expected 10:50 PM" chip filled and showing a check. After tapping Food, the Lamp reads "Last fed", 30m, "10:50 PM · Food", which is the expected time.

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

- food 3 days ago at 22:00 and 22:30
- food 2 days ago at 21:45, 22:15 and 22:45
- food 1 day ago at 21:45, 22:15 and 22:45
- food 60 minutes ago (10:18 PM)
- food logged through the Feed sheet at the expected time, 10:50 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,441">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 102,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 102,372">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
