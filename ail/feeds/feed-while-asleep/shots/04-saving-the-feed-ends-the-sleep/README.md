# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food on the Feed sheet nudged back 10 minutes (to 10:57 AM), the sleep that started at 10:47 AM has ended at the feed's time. Home shows the Lamp as "Awake", "10m · 10:57 AM" (read aloud as "Awake 10 minutes, since 10:57 AM"). The sleep button reads "Start sleep". Today shows "10m sleep", which is 10:47 to 10:57 in clock minutes. The "Last fed 11:04" tile shows a feed left by an earlier scenario, later than this one. The "Couldn't save · Tap to retry" banner was already there before setup, and the scenario doesn't cover it.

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

- a sleep whose start was nudged to 10:47 AM, 20 minutes before the feed sheet was opened
- a Food feed nudged back 10 minutes to 10:57 AM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,131<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,131">

3. after: click at 195,234<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 195,234">

4. after: click at 195,234<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 195,234">

5. after: click at 195,234<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,234">

6. after: click at 233,614<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,614">

7. after: click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,552">

8. after: click at 124,347<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 124,347">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
