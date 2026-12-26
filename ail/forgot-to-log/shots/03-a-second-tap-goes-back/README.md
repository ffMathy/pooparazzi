# ForgotToLog · a second tap goes back

✅ **Holds.** After the first tap on Expected the sheet read "4:50 PM · was 5:21 PM" with the chip picked. After the second tap the sheet's time reads "5:21 PM" (the time now) with no "was", and the "Expected 4:50 PM" chip is unfilled and outlined with its upcoming icon and no check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- feeds (Food) 3 days ago at 16:00 and 16:30
- feeds (Food) 2 days ago at 16:00, 16:30 and 17:00
- feeds (Food) 1 day ago at 16:00, 16:30 and 17:00
- Food logged an hour ago, at 4:21 PM (time now 5:21 PM)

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
