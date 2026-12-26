# FeedWhileAsleep · saving the feed ends the sleep

✅ **Holds.** After one tap on Food, Home reads "Last fed 10m, 4:53 PM · Food" and "Awake 10m · 4:53 PM", the feed's own time. The sleep button reads "Start sleep". Today shows 1 feed and "10m" sleep, which matches the sleep's start at 4:43 PM to the feed at 4:53 PM.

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

- a running sleep started 20 minutes ago (4:43 PM, with the phone's time at 5:03 PM), logged through the New: US setup
- a Food feed nudged back 10 minutes to 4:53 PM, saved from the Feed sheet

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

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="saving the feed ends the sleep: the final screen">
