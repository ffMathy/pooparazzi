# ForgotToLog · a second tap goes back

✅ **Holds.** After the first tap on Expected the sheet read "1:55 AM · was 2:23 AM" with the chip picked. After the second tap the sheet's time reads "2:23 AM" again, the time now, with no "was", and the "Expected 1:55 AM" chip is back to an unfilled outline with the upcoming icon and no check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- feeds (Food) at 1:00, 1:30 and 2:00 AM on each of the two days before today
- feeds (Food) at 1:00 and 1:30 AM three days ago
- Food logged an hour ago, at 1:22 AM today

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
