# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After one press of Back with the "Woke up" receipt open, the receipt is gone and Home shows "Awake" over "&lt;1m · 4:55 PM". Today's sleep still reads "20m" and the button reads "Start sleep", so the ended sleep stayed in the log.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a fresh US install with a sleep started 20 minutes ago (4:35 PM) and still running, logged with "sleep 20m to now"
- that sleep ended at 4:55 PM by tapping Woke up

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,641">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
