# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged back 25 minutes to 2:08 PM, the sheet has closed. The Lamp still reads "Asleep" 22m since 2:13 PM, the sleep's start, and the sleep button reads "Woke up". Last fed shows 2:08 PM and Today counts 1 feed, so the feed was saved and the sleep kept running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 2:13 PM, and a feed (Just the time) logged at 2:08 PM, 25 minutes back from the Feed tap

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 195,347<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 195,347">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
