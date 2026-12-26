# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the sheet's time read "4:50 PM · was 5:21 PM" and the Expected 4:50 PM chip was filled with a check. After tapping Food, the sheet closed and the Lamp reads "Last fed", 31 m, "4:50 PM · Food", which is the expected time.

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

- Food logged at 16:00 and 16:30 three days ago
- Food logged at 16:00, 16:30 and 17:00 on each of the two days before today
- Food logged an hour ago today (4:20 PM)
- Food logged through the Feed sheet at the expected time, 4:50 PM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 98,372<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 98,372">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
