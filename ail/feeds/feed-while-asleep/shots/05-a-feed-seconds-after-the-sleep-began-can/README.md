# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After Food was tapped with the sheet nudged back 20 minutes to 2:55 PM, Home shows the sleep button "Start sleep", no "Awake" row (only "Last fed 20m, 2:55 PM · Food"), and Today reads "&lt;1m" sleep with 1 feed; the screen reader list agrees ("less than a minute sleep", "Start sleep · button").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago (Sat 26 Dec 14:55), logged with "sleep 20m to now" on a new US install
- a Food feed at 2:55 PM, from the Feed sheet opened at 3:15 PM and nudged back 10 minutes twice

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 124,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,348">

5. after: click at 124,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,348">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
