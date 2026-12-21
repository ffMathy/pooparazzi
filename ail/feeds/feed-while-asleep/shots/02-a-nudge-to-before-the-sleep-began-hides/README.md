# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** The sleep started at 5:48 and the sheet opened at 6:08. After −15m and −10m the sheet read "5:43 AM · was 6:08 AM", 25 minutes back and before the sleep's start, and "Woke up will be logged too" was gone. After +5m the sheet reads "5:48 AM · was 6:08 AM" and "Woke up will be logged too" is back under the nudges; TalkBack lists it too.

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

- nothing typed or made beyond what the steps below show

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
