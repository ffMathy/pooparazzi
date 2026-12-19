# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After pressing Back on the Woke up receipt, the receipt is gone. Home reads "Awake" with "&lt;1m · 9:57 PM" (the time now, 21:57). The sleep button reads "Start sleep", and Today keeps the 20m of sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started 20 minutes ago (21:37) via "sleep 20m to now", ended with Woke up at 21:57

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
