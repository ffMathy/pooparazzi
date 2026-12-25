# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After going back from the "Woke up" receipt (7:03 PM, Slept 20m), the receipt is closed and Home reads "Awake" with "&lt;1m · 7:03 PM". The sleep button reads "Start sleep" and Today still shows 20m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep that started 20 minutes ago (Fri 25 Dec 18:43), still running, logged on a new US install
- that sleep ended with Woke up at 7:03 PM (Slept 20m)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
