# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After Back, the Woke up receipt is closed and Home reads "Awake" (&lt;1m · 4:41 PM). The sleep button reads "Start sleep" and Today still shows 21m sleep, so the ended sleep stayed in the log.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a running sleep started 20 minutes before now (4:20 PM), logged with "sleep 20m to now" on a new US phone
- that sleep ended with Woke up at 4:41 PM (Slept 21m, as the clock had moved on a minute)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
