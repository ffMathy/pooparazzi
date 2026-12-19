# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After pressing Back on the "Woke up" receipt, the receipt is gone. Home shows the Lamp at "Last fed" and the row under it reading "Awake" with "&lt;1m · 1:17 PM". The sleep button reads "Start sleep", and Today's sleep still reads 21m, so the ended sleep stayed in the log.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep of about 21 minutes, ended with Woke up at 1:17 PM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

**The screen it ended on**, after: click at 174,711

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
