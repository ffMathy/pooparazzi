# ForgotToLog · a second tap goes back

✅ **Holds.** After tapping Expected twice, the Feed sheet's time reads "7:28 PM" (the time now, per "now Wed 23 Dec 19:28") with no "was", and the "Expected 7:00 PM" chip is unfilled with its upcoming icon rather than a check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- Food logged at 18:00, 18:30 and 19:00 on each of the two days before today
- Food logged at 18:00 and 18:30 three days ago
- Food logged an hour ago today (6:28 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 97,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 97,372">

**The screen it ended on**, after: click at 97,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
