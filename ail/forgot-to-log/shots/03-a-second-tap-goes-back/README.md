# ForgotToLog · a second tap goes back

✅ **Holds.** After tapping Expected twice, the Feed sheet's time reads "2:59 AM" (the time now) with no "was". The "Expected 2:30 AM" chip is back to its unpicked look (outlined, upcoming icon, no fill or check), and the tree reads it as an unchecked checkbox.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- a week of food logs 30 minutes apart around 2:00–3:00 AM: three on each of the two days before today and two on the day before those (4d 2:30, 3:00; 3d/2d/1d ... as in the box), plus Food logged an hour ago at 1:59 AM, on a fresh US install

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,371">

**The screen it ended on**, after: click at 98,371

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
