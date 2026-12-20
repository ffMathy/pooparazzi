# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food with the Feed sheet nudged back 20m (to 4:57 AM, the sleep's start), the sleep was cancelled: the sleep button reads "Start sleep", Home shows no "Awake" row (only "Last fed 21 m · 4:57 AM · Food"), and Today reads 1 feed, 0 pee, 0 poop, "&lt;1m" sleep, the same as when nothing was slept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started at 4:57 AM (logged with 'sleep 20m to now' on a fresh US phone)
- a Food feed at 4:57 AM, saved from the Feed sheet nudged back 20 minutes (−15m, −5m)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,347<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,347">

5. after: click at 195,347<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,347">

6. after: click at 98,575<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 98,575">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
