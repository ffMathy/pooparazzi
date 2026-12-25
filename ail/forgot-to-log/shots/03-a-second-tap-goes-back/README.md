# ForgotToLog · a second tap goes back

✅ **Holds.** After the first tap the sheet read "10:50 PM · was 11:20 PM" with Expected picked. After the second tap it reads "11:20 PM" (the time now) with no "was", and the "Expected 10:50 PM" chip is outlined and unfilled with its upcoming icon, not a check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- Food logged 3 days ago at 22:00 and 22:30
- Food logged 2 days ago at 21:45, 22:15 and 22:45
- Food logged 1 day ago at 21:45, 22:15 and 22:45
- Food logged 60 minutes ago (10:20 PM, with the time now 11:20 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 102,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 102,372">

**The screen it ended on**, after: click at 102,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
