# ForgotToLog · a second tap goes back

✅ **Holds.** After the second tap on Expected, the sheet's time reads "2:42 PM", the time now, with no "was". The "Expected 2:10 PM" chip is outlined, not filled, and shows its upcoming icon rather than a check. TalkBack reads it as an unchecked "Expected 2:10 PM · checkbox".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- a US install with the sample week: feeds at 13:30 and 14:00 four days ago, 13:30, 14:00 and 14:30 on each of the two days before today, and Food logged an hour ago (1:42 PM)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 97,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 97,371">

**The screen it ended on**, after: click at 97,371

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
