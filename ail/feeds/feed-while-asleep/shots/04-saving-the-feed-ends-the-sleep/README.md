# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food, the last feed reads "2:23 AM · Food". Home shows the "Awake" row with "10m · 2:23 AM", so the baby is awake since the feed's time. The sleep button reads "Start sleep". Today's sleep reads "10m", which is the sleep from its 2:13 start to the 2:23 feed in clock minutes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving the feed ends the sleep
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 10 minutes
When the parent taps Food
Then the sleep has ended at the feed's time: Home reads "Awake" since then, and the sleep button "Start sleep"
And Today counts the sleep from its start to the feed in clock minutes ("10m", or "11m" when the minute turned between the start and the feed)
```

**Test data**

- a sleep started at 2:13 AM (20 minutes before 2:33) and still running
- a Food feed saved at 2:23 AM (Feed sheet nudged −10m)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 124,347<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,347">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
