# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After Food was tapped on the Feed sheet nudged back 20 minutes (5:15 PM to 4:55 PM), Home shows the sleep button "Start sleep", only "Last fed 20m, 4:55 PM · Food" with no "Awake" (or "Asleep") row, and Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago, at 4:55 PM (Logs box: sleep 20m to now, on a new US install)
- a Food feed logged from the Feed sheet, nudged back 20 minutes (−15m, −5m) to 4:55 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 680,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 680,712">

3. after: click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 356,712">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 784,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 784,712">

6. after: click at 784,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 784,712">

7. after: click at 784,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
