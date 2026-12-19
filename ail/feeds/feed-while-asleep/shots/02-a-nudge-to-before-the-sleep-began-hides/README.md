# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** The Feed sheet opened at 1:36 PM during a sleep since 1:14 PM (22 min). −15m then −10m took it to 1:11 PM, 25 minutes ago and before the sleep began. At that point the note row was gone and the sheet got shorter, so the nudges moved down. +5m then gave 1:16 PM ('1:16 PM · was 1:36 PM'), and 'Woke up will be logged too' shows again under the nudges.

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

- a sleep started at 1:14 PM, still running

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,347">

3. after: click at 124,347<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,347">

4. after: click at 267,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 267,371">

5. after: click at 264,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 264,298">

6. after: click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,552">

7. after: click at 52,347<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,347">

8. after: click at 124,347<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 124,347">

**The screen it ended on**, after: click at 267,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
