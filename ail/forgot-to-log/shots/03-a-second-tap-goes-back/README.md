# ForgotToLog · a second tap goes back

✅ **Holds.** After tapping Expected twice, the Feed sheet's time reads "11:21 PM", which is the time now, with no "was". The "Expected 10:50 PM" chip shows its clock icon rather than a check and is outlined, not filled. The screen reader reads it as an unchecked checkbox, so Expected is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- the 'New: US' week: feeds 30 min apart at 22:30–23:30 on the three days before today (two the earliest day, three on each of the next two), plus Food logged 1h ago at 10:21 PM

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 101,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 101,372">

**The screen it ended on**, after: click at 101,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
