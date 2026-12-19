# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** The sleep started at 7:54 PM and the Feed sheet opened at 8:15 PM. After tapping −15m the sheet read 8:00 PM. After −10m it read 7:50 PM, 25 minutes back and before the 7:54 start, and the note "Woke up will be logged too" was gone. After tapping +5m the sheet reads "7:55 PM · was 8:15 PM", after the sleep's start, and the note is back under the nudges.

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

- a sleep started at 7:54 PM, running about 21 minutes when the Feed sheet was opened at 8:15 PM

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
