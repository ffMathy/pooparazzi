# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the Feed sheet nudged back 20 minutes to 10:43 PM (the sleep's own start minute), Home's sleep button reads "Start sleep", there is no "Awake" row (only "Last fed 21m, 10:43 PM · Food"; the screen reader list has none either), and Today shows 1 feed with sleep "&lt;1m".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago (Fri 25 Dec 22:43), logged through the New: US box as 'sleep 20m to now'
- a Food feed at 10:43 PM, from the Feed sheet opened at 11:03 PM and nudged -15m and -5m

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 710,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 710,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: click at 52,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,348">

6. after: click at 195,348<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 195,348">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
