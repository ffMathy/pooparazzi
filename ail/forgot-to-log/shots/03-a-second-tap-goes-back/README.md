# ForgotToLog · a second tap goes back

✅ **Holds.** After the second tap on Expected, the Feed sheet's time reads "7:10 PM", which is the time now (the logs panel says now Mon 21 Dec 19:10). There is no "was" after it. The chip "Expected 6:40 PM" is outlined and unfilled, with its upcoming icon and no check, so it is not picked. TalkBack also reads it as an "Expected 6:40 PM · checkbox" that is not checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- a fresh US install with a sample week of feeds 30 minutes apart around 17:40–18:40 on Fri 18, Sat 19 and Sun 20 Dec
- Food logged an hour ago, at 6:10 PM on Mon 21 Dec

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
