# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged back to 7:50 PM (the sleep began at 7:54 PM), the sleep is still running. The Lamp reads "Asleep", 22m, since 7:54 PM, its start. The sleep button reads "Woke up". The feed was logged: Last fed reads 26m · 7:50 PM, and Today shows 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 7:54 PM
- a feed logged at 7:50 PM, before the sleep began, with Just the time

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 195,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 195,347">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
