# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After going back, the "Woke up" receipt closed and Home reads "Awake" (&lt;1m · 1:44 AM). The log was kept: Today still shows 20m sleep and the sleep button reads "Start sleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep started 20 minutes ago (1:24 AM), ended with Woke up at 1:44 AM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,641">

3. 👁 watched, 0.6 s after click at 52,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 52,712">

4. 👁 watched, 1.1 s after click at 52,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 52,712">

5. 👁 watched, 1.6 s after click at 52,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 52,712">

6. 👁 watched, 2.1 s after click at 52,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 52,712">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
