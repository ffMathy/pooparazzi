# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After Back on the Woke up receipt, the receipt has closed. Home reads "Awake" ("&lt;1m · 6:29 PM") under the Lamp, which is back to "Last fed". The sleep button reads "Start sleep", and Today still counts "21m" sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep logged from 20 minutes ago and still running ("sleep 20m to now", started 18:08), then ended with Woke up

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

**The screen it ended on**, after: click at 174,711

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
