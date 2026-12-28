# Feeds · nudging the feed earlier

✅ **Holds.** After −15m and then −5m on the sheet opened at 2:46 AM, the time line reads "2:26 AM · was 2:46 AM": 20 minutes ago, followed by "was" and the time now. +5m is shown enabled like the other nudges, and the screen reader reads "5 minutes later · button" with no disabled state, where it was disabled before the nudges.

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

- a Feed sheet opened at 2:46 AM with nothing logged, nudged back 20 minutes and not saved

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,372<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,372">

3. after: click at 195,372<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 195,372">

**The screen it ended on**, after: scroll down at 640,110

<img src="final.png" width="512" alt="nudging the feed earlier: the final screen">
