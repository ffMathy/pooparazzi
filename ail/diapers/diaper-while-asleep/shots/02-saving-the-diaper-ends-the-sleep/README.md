# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake 1m · 2:32 PM" (the change's time), the sleep button reads "Start sleep", the diaper row reads "Pee 1m · 2:32 PM", and Today shows 1 pee and "20m" sleep (2:12 PM to 2:32 PM).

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

- a sleep started at 2:12 PM (20 minutes before the change), logged through the harness as "sleep 20m to now"
- a Pee diaper saved at 2:32 PM from the Diaper sheet

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,565<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,565">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
