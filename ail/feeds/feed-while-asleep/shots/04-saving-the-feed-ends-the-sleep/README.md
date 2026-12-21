# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food with the time at 6:39 PM, the sheet closed and Home reads "Last fed 6:39 PM · Food" and "Awake · 10m · 6:39 PM", so the sleep ended at the feed's time. The sleep button reads "Start sleep". Today reads 1 feed and 11m sleep. That is the clock-minute count from the sleep's start at 6:28 to the feed at 6:39, since a minute turned before the feed. The "Couldn't save" banner is the phone's missing Play services, which the harness says to expect.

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

- a fresh US install with a sleep started 20 minutes before (6:28 PM, still running)
- a Food feed at 6:39 PM, logged from the Feed sheet nudged back 10 minutes

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 124,416<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,416">

5. after: click at 124,442<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,442">

6. after: click at 264,393<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,393">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 124,347<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 124,347">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
