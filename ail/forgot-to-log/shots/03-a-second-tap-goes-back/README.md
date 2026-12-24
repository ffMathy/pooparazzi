# ForgotToLog · a second tap goes back

✅ **Holds.** After the second tap on Expected the Feed sheet's time reads "8:45 PM" (the time now) with no "was", and the "Expected 8:15 PM" chip is unfilled with its upcoming icon and no check, so it is not picked. The first tap had moved it to 8:15 PM, was 8:45 PM, picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- Feeds (Food) 30 minutes apart: 3 days ago at 19:30 and 20:00; 2 days ago and 1 day ago at 19:30, 20:00 and 20:30
- Food logged an hour ago (7:45 PM, with the time now 8:45 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
