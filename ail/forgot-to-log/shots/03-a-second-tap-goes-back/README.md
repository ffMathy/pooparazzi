# ForgotToLog · a second tap goes back

✅ **Holds.** After tapping Expected twice the Feed sheet's time reads "6:31 AM" (the time now, per "Logged (now Mon 21 Dec 06:31)") with no "was", and the "Expected 6:00 AM" chip is outlined with its clock icon, not filled; the reader lists it as an unchecked checkbox.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- New: US with a logged week: feeds 30 minutes apart around 5:30–6:30 AM (three on each of the 2 days before today, two on the day before those) and Food logged 1 hour ago at 5:31 AM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 98,372<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
