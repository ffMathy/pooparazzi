# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After pressing Back on the Woke up receipt, the receipt has closed. Home's row reads "Awake" (1m · 11:50 AM), the sleep button reads "Start sleep", and Today still shows 21m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started at 11:29 AM and ended with Woke up at 11:50 AM (21 minutes)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 175,711<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 175,711">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
