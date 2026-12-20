# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After Just the time on a sheet nudged to 2:07 AM, Last fed reads "25m · 2:07 AM" and Today counts 1 feed. The sleep keeps running: the Lamp reads "Asleep" 20m with the clock at 2:12 AM, its start, and the sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a fresh install with a sleep started 20 minutes ago (2:12 AM, now 2:32 AM), still running
- a feed logged as just the time at 2:07 AM, before the sleep began

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,347<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,347">

5. after: click at 124,347<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,347">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
