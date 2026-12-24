# Feeds · nudging the feed earlier

✅ **Holds.** After tapping −15m and then −5m on a Feed sheet opened at 10:02 AM, the time line reads "9:42 AM · was 10:02 AM": 20 minutes earlier, followed by "was" and the opening time. +5m, dimmed when the sheet opened, now shows at full brightness like the other nudges, so it can be tapped again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: nudging the feed earlier
Given the Feed sheet opened now
When the parent taps −15m and then −5m
Then the time reads 20 minutes ago, followed by "was" and the time now
And +5m can be tapped again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,372">

**The screen it ended on**, after: click at 203,372

<img src="final.png" width="512" alt="nudging the feed earlier: the final screen">
