# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After going Back from the Woke up receipt, the receipt is gone and Home shows the row "Awake" (&lt;1m · 5:48 AM), with the sleep button reading "Start sleep"; Today still counts 20m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep logged from 5:28 AM, running ("sleep 20m to now"), ended with Woke up at 5:48 AM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

**The screen it ended on**, after: click at 175,711

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
