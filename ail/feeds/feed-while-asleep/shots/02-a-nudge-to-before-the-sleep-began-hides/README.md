# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** With a sleep running since 1:43 AM and the Feed sheet opened at 2:03 AM showing the note, tapping −15m then −10m made the time read "1:38 AM · was 2:03 AM" (25 minutes ago, before the sleep began) and "Woke up will be logged too" was gone. One tap on +5m then made it read "1:43 AM · was 2:03 AM" and the note "Woke up will be logged too" is back under the nudges.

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

- a fresh US app with a running sleep that started 20 minutes ago (1:43 AM, now 2:03 AM), logged with "sleep 20m to now"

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

**The screen it ended on**, after: click at 266,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
