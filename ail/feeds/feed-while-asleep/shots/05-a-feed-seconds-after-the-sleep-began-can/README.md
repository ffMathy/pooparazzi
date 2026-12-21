# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the Feed sheet nudged back 20 minutes (to 2:00 PM, the sleep's own start), Home shows "Last fed 20m, 2:00 PM · Food". The sleep button reads "Start sleep" and there is no "Awake" row. Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep, so no sleep is counted. The screen reader list confirms the same: "Today: 1 feed, 0 pee, 0 poop, less than a minute sleep" and "Start sleep · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a newly installed app (US) with a sleep logged from 20 minutes ago (2:00 PM) and still running
- a Food feed nudged back 20 minutes, to 2:00 PM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,347<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,347">

5. after: click at 195,347<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
