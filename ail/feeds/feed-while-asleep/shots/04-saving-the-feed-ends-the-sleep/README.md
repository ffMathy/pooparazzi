# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After tapping Food on the sheet nudged back 10 minutes (10:06 AM, sleep began 9:56 AM), Home reads "Awake" with "10m · 10:06 AM", the feed's time ("Last fed" 10:06 AM · Food). The sleep button reads "Start sleep", and Today shows "10m" sleep, from 9:56 to 10:06.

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

- a running sleep started 20 minutes ago (Thu 24 Dec 09:56, now 10:16), logged through the Logs box on a new US install
- a Food feed at 10:06 AM, nudged back 10 minutes on the Feed sheet

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 124,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 124,348">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
