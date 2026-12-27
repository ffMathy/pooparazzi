# ForgotToLog · a second tap goes back

✅ **Holds.** After tapping Expected twice, the Feed sheet's time reads "5:34 PM" (the time now) with no "was", and the "Expected 5:05 PM" chip is back to its unpicked look: outlined, not filled, with the clock icon rather than a check.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- Food logged at 16:00, 16:30 and 17:00 one day ago and two days ago
- Food logged at 16:00 and 16:30 three days ago
- Food logged 1 hour ago (4:34 PM, with the phone's time at 5:34 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
