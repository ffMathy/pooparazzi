# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** After tapping −15m and then −10m, the Feed sheet read 4:50 AM, 25 minutes before 5:15 and before the sleep began at 4:55. "Woke up will be logged too" was gone. After tapping +5m the sheet now reads "4:55 AM · was 5:15 AM", which is after the sleep's start because the feed keeps the seconds of the tap, and "Woke up will be logged too" shows again under the nudges.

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

- a running sleep logged as started 20 minutes before now (sleep 20m to now, from 4:55 AM, now 5:15 AM)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,347">

3. after: click at 124,347<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,347">

**The screen it ended on**, after: click at 267,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
