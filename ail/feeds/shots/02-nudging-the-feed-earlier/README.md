# Feeds · nudging the feed earlier

✅ **Holds.** After tapping −15m and then −5m, the sheet's time line reads "1:55 AM · was 2:15 AM": 20 minutes before the stamp, followed by "was" and the time the sheet opened (now, 2:15 AM). The +5m chip is drawn like the other nudges, and TalkBack lists it as "5 minutes later · button" with no disabled state, so it can be tapped again.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,322<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,322">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 85,552<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,552">

5. after: click at 52,371<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,371">

**The screen it ended on**, after: click at 195,371

<img src="final.png" width="512" alt="nudging the feed earlier: the final screen">
