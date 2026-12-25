# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food with the sheet nudged back 10 minutes, Home reads "Awake" 11m · 10:52 PM, the same time as the feed ("10:52 PM · Food"). The sleep button reads "Start sleep", and Today counts "10m" sleep, from the 10:42 PM start to the 10:52 PM feed.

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

- a running sleep started 20 minutes ago, at 10:42 PM (logged with "sleep 20m to now")
- a Food feed at 10:52 PM, nudged back 10 minutes on the Feed sheet

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: click at 124,348<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,348">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
