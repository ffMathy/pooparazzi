# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake" with "&lt;1m · 7:23 PM" (the change's time) and the sleep button reads "Start sleep". The diaper row reads "Pee", "just now · 7:23 PM", and Today shows "20m" sleep, matching the sleep's start at 7:03 PM to the change at 7:23 PM.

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

- a running sleep started 20 minutes ago (Wed 23 Dec 19:03, logged as "sleep 20m to now")
- a pee diaper saved from the Diaper sheet at 7:23 PM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
