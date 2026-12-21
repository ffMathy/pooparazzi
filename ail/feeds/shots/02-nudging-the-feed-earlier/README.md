# Feeds · nudging the feed earlier

✅ **Holds.** After tapping −15m and then −5m, the time line under "Feed" reads "6:12 PM · was 6:32 PM": 20 minutes before the stamp, followed by "was" and the time the sheet opened (6:32 PM). The screen reader also reads "6:12 PM, was 6:32 PM". The +5m chip is drawn the same as the other nudges and is read as "5 minutes later · button" with no disabled state, so it can be tapped again.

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

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,371<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,371">

**The screen it ended on**, after: click at 196,371

<img src="final.png" width="512" alt="nudging the feed earlier: the final screen">
