# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After pressing Back on the Woke up receipt, the receipt is closed. Home shows "Awake" (1m · 11:55 PM) under "Last fed", and the sleep button reads "Start sleep". Today still shows "20m" sleep, so the log was kept. The "Couldn't save" banner comes from the harness phone having no Play services, as its notes say.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep logged from 23:35 to now (20 minutes, still running) via the harness log box, then ended with Woke up at 23:55

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

**The screen it ended on**, after: click at 175,711

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
