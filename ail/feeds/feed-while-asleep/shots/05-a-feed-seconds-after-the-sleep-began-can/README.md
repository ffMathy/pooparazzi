# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the Feed sheet nudged back 20 minutes (to 5:50 AM, the sleep's start), the sleep is gone. The big button reads "Start sleep", Home shows "Last fed · 20m · 5:50 AM · Food" and no "Awake" row, and Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep, the same as with nothing slept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a fresh US install with a running sleep logged from 20 minutes ago (05:50, now 06:10)
- a Food feed at 5:50 AM, logged from the Feed sheet opened seconds after setup and nudged −15m then −5m

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,348">

5. after: click at 196,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 196,348">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
