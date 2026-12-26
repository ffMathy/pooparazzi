# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food at the nudged time 4:01 AM, Home reads "Awake" with "10m · 4:01 AM", the same time as the feed ("4:01 AM · Food"). The sleep button reads "Start sleep", and Today shows "10m" sleep, from 3:51 to 4:01 AM.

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

- a running sleep started 20 minutes ago, at 3:51 AM (now 4:11 AM)
- a Food feed nudged back 10 minutes, logged at 4:01 AM

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,552<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,552">

3. after: click at 124,348<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,348">

**The screen it ended on**, after: click at 159,576

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
