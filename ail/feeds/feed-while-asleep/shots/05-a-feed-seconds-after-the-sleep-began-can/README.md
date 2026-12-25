# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After Food was tapped with the Feed sheet nudged back 20 minutes to 6:59 AM, Home shows the sleep button "Start sleep", only "Last fed 20m, 6:59 AM · Food" with no "Awake" row (none in the TalkBack list either), and Today reads 1 feed and "&lt;1m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a sleep started 20 minutes ago (6:59 AM, now 7:19 AM), still running
- a Food feed nudged back 20 minutes (-15m, then -5m) to 6:59 AM

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,348">

5. after: click at 195,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,348">

6. after: click at 159,576<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,576">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
