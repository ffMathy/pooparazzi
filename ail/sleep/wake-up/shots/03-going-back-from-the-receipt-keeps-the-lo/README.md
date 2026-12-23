# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After pressing Back on the Woke up receipt, the receipt is closed and Home reads "Awake" (&lt;1m · 12:32 PM). The sleep button reads "Start sleep", and Today still shows 20m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started 20 minutes ago (Wed 23 Dec 12:12 PM), still running, then ended with Woke up at 12:32 PM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,641">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
