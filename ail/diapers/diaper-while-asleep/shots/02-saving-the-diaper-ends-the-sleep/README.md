# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake" with "&lt;1m · 5:06 PM" (the change's time) and the sleep button reads "Start sleep". The diaper row reads "Pee", "just now · 5:06 PM", and Today shows "20m" sleep, which matches 4:46 PM to 5:06 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving the diaper ends the sleep
Given the Diaper sheet of a sleep that started 20 minutes ago, Pee ticked
When the parent taps Save
Then the sleep has ended at the change's time: Home reads "Awake" since then, and the sleep button "Start sleep"
And Home's diaper row reads "Pee", and Today counts the sleep from its start to the change in clock minutes ("20m", or "21m" when the minute turned between the start and the change)
```

**Test data**

- a running sleep started 20 minutes ago (4:46 PM, now 5:06 PM), logged on a fresh US install
- a Pee diaper saved at 5:06 PM from the Diaper sheet

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 233,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,553">

4. after: click at 87,566<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 87,566">

5. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 233,648">

6. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 233,648">

7. 👁 watched, 3.1 s after click at 233,648<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 233,648">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
