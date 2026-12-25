# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged back 25 minutes, Home shows "Last fed 25m · 1:01 PM" and Today counts 1 feed. The Lamp still reads "Asleep", 20m, since 1:06 PM (the sleep's start), and the sleep button reads "Woke up", so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a running sleep started 20 minutes ago (1:06 PM, with the phone's time at 1:26 PM)
- a feed logged with Just the time, nudged −15m and −10m to 1:01 PM

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,348<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,348">

5. after: click at 124,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 124,348">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
