# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** After −15m and then −10m the sheet read "6:44 PM · was 7:09 PM", 25 minutes back and before the sleep began at 6:49 PM, and "Woke up will be logged too" was gone. After a tap on +5m it reads "6:49 PM · was 7:09 PM" and "Woke up will be logged too" is shown again under the nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge to before the sleep began hides the note
Given the Feed sheet opened during a sleep that started 20 minutes ago
When the parent taps −15m and then −10m
Then the time reads 25 minutes ago, before the sleep began, and "Woke up will be logged too" is gone
And a tap on +5m brings it back
```

**Test data**

- a running sleep that started 20 minutes ago (logged as "sleep 20m to now": Wed 23 Dec 18:49, with the phone at 19:09)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 66,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 66,348">

3. after: click at 124,348<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,348">

**The screen it ended on**, after: click at 267,372

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
