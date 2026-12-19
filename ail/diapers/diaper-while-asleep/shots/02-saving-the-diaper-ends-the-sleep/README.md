# DiaperWhileAsleep · saving the diaper ends the sleep

✅ **Holds.** After Save, Home reads "Awake" with "1m · 3:05 PM", the same time as the change. The sleep button reads "Start sleep". The diaper row reads "Pee" with "1m · 3:05 PM". Today counts "20m" of sleep. So the sleep ended at the change's time, 20 minutes after it started.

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

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 86,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 86,566">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="saving the diaper ends the sleep: the final screen">
