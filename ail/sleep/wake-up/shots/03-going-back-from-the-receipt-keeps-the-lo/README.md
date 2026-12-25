# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After one tap on Back, the "Woke up" receipt (1:07 PM · Slept 20m) closed and Home reads "Awake" (1m · 1:07 PM). The sleep button reads "Start sleep" and Today still shows 20m sleep, so the log was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a running sleep started 20 minutes ago (Fri 25 Dec 12:47 PM), ended with Woke up at 1:07 PM

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="going back from the receipt keeps the log: the final screen">
