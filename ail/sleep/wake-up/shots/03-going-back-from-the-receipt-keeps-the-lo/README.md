# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After one tap on Back, the "Woke up" receipt closed and Home shows "Awake" with "&lt;1m · 8:10 PM". The log was kept: Today still reads 21m sleep and the sleep button reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started 20 minutes before now (7:49 PM), logged as still running, then ended with Woke up at 8:10 PM (Slept 21m)

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
