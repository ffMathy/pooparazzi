# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** The sleep started at 1:57 PM and the Feed sheet opened at 2:17 PM. Tapping −15m then −10m moved the sheet to 1:52 PM, 25 minutes back and before the sleep began. The screen saved before step 3 shows that state, with the "Woke up will be logged too" row gone. Tapping +5m brought the sheet to "1:57 PM · was 2:17 PM", and the row "Woke up will be logged too" shows again under the nudges. Both the screenshot and the screen reader ("Woke up will be logged too") show it.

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

- a sleep started 20 minutes ago (1:57 PM, test log "sleep 20m to now"), with the Feed sheet opened at 2:17 PM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 53,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 53,347">

3. after: click at 124,347<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,347">

**The screen it ended on**, after: click at 267,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
