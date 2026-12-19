# WakeUp · going back from the receipt keeps the log

✅ **Holds.** After Back the Woke up receipt is gone: Home shows the Lamp's 'Last fed', and the row under it reads "Awake" '&lt;1m · 7:23 PM'. The sleep button reads "Start sleep", and Today keeps the logged sleep as '21m'. The screen-reader list now ends at 'Start sleep · Awake since 7:23 PM · button', with no receipt in it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back from the receipt keeps the log
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent goes back
Then the receipt closes and Home reads "Awake"
```

**Test data**

- a sleep of about 21 minutes, ended with Woke up at 7:23 PM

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
