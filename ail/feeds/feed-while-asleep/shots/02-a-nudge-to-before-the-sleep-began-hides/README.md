# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** After −15m and −10m the sheet read "2:06 AM · was 2:31 AM". That is 25 minutes before the 2:31 opening and before the 2:11 sleep start, and the note "Woke up will be logged too" was gone. After one tap on +5m the sheet reads "2:11 AM · was 2:31 AM" and the note "Woke up will be logged too" shows again under the nudges. The feed keeps the seconds of the Feed tap, so 2:11 lands seconds after the sleep's start.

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

- a sleep logged as started 20 minutes before the Feed sheet opened (sleep 2:11 AM, sheet at 2:31 AM)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,347">

3. after: click at 124,347<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,347">

**The screen it ended on**, after: click at 266,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
