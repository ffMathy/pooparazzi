# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food with the sheet nudged back 20 minutes to 1:45 AM (the sleep's own start minute), Home shows "Last fed 20m, 1:45 AM · Food", the sleep button reads "Start sleep", there is no "Awake" row on screen or in the screen reader list, and Today reads 1 feed and "&lt;1m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago (1:45 AM, now 2:05 AM), logged with New: US and "sleep 20m to now"
- a Food feed at 1:45 AM, nudged back 20 minutes with −10m twice

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 358,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 358,712">

3. after: click at 86,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 86,553">

4. after: click at 124,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,348">

5. after: click at 124,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,348">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
