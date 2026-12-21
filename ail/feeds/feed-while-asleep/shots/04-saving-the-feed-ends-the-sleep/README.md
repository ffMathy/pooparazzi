# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food on the Feed sheet nudged back 10 minutes, Home reads "Awake" with "11m · 5:59 AM", which is the feed's time ("Last fed 5:59 AM · Food"). The sleep button reads "Start sleep", and Today shows "10m" sleep, for the sleep from 5:49 to the feed at 5:59.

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

- a fresh US install with a sleep logged from 20 minutes ago and still running (Mon 21 Dec 05:49)
- a Food feed at 5:59 AM, logged from the Feed sheet nudged back 10 minutes

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 124,349<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,349">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
