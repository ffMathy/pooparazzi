# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After one press of Back, the "Woke up · 3:54 AM · Slept 20m" receipt closed. Home reads "Awake" (&lt;1m · 3:54 AM), the sleep button reads "Start sleep", and Today still shows 20m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started 20 minutes ago (3:34 AM), still running, logged with "sleep 20m to now" on a fresh US install
- that sleep ended with Woke up at 3:54 AM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
