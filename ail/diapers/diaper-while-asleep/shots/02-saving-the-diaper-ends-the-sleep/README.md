# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After one tap on Save, Home reads "Awake" 1m · 7:29 AM (the change's time) and the sleep button reads "Start sleep". The diaper row reads "Pee" 1m · 7:29 AM, and Today shows 1 pee and "20m" sleep, which matches the sleep's start at 7:09 to the change at 7:29.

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

- a running sleep started 20 minutes ago, at 7:09 AM (logged with "sleep 20m to now")
- a diaper at 7:29 AM with Pee ticked, saved from the Diaper sheet

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,566">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
