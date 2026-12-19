# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake" with "1m · 11:12 PM", so the sleep ended at the change's time. The sleep button reads "Start sleep". The diaper row reads "Pee" at 11:12 PM. Today shows "20m" sleep, from the 22:52 start to the 23:12 change.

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

- a sleep logged from Sat 19 Dec 22:52, still running, on a fresh US install at 23:12
- a Pee diaper saved at 23:12 from the Diaper sheet

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
