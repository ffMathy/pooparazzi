# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** With a sleep running since 3:50 AM and the Feed sheet opened at 4:10 AM, tapping −15m then −10m made the time read "3:45 AM · was 4:10 AM" (25 minutes ago, before the sleep began) and "Woke up will be logged too" was gone. One tap on +5m made it read "3:50 AM · was 4:10 AM", and "Woke up will be logged too" is back under the nudges.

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

- a running sleep that started 20 minutes ago (3:50 AM, with the phone's time at 4:10 AM), logged with "sleep 20m to now" on a new US phone

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,348">

5. after: click at 124,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,348">

**The screen it ended on**, after: click at 267,372

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
