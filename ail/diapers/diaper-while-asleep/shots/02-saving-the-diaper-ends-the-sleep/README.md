# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake" 1m · 10:00 PM (the change's time), the sleep button reads "Start sleep", the diaper row reads "Pee" 1m · 10:00 PM, and Today shows "20m" sleep (9:40 PM to 10:00 PM) and 1 pee.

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

- a running sleep started 20 minutes ago, at 9:40 PM (logged with "sleep 20m to now" on a new US phone)
- a Pee diaper at 10:00 PM, saved from the Diaper sheet while the sleep was running

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

**The screen it ended on**, after: click at 234,648

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
