# FeedWhileAsleep · a feed seconds after the sleep began cancels it

✅ **Holds.** After tapping Food on the sheet nudged back 20 minutes (9:19 AM, the sleep's own start minute), the sleep button reads "Start sleep". Home shows only "Last fed 20m, 9:19 AM · Food" with no "Awake" row, on the screen and in the TalkBack list. Today reads 1 feed, 0 pee, 0 poop and "&lt;1m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed seconds after the sleep began cancels it
Given a sleep started 20 minutes ago, and the Feed sheet opened seconds later and nudged back 20 minutes
When the parent taps Food
Then the sleep is gone: the sleep button reads "Start sleep", Home shows no "Awake" row, and Today counts no sleep, its sleep reading "<1m" as with nothing slept
```

**Test data**

- a running sleep started 20 minutes ago (Sat 26 Dec 9:19 AM), logged with New: US and 'sleep 20m to now'
- a Food feed at 9:19 AM, from the Feed sheet opened at 9:39 AM and nudged back 15m and then 5m

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,553">

7. after: click at 52,348<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,348">

8. after: click at 195,348<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,348">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="a feed seconds after the sleep began cancels it: the final screen">
