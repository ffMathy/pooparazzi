# BreastFeed · ticking the sides in order

✅ **Holds.** After ticking Right and then Left on the Breast step, the Right tile shows badge "1" and a checked box, the Left tile shows badge "2" and a checked box, and the order under the tiles reads "Right → Left".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking the sides in order
Given the Breast step
When the parent ticks Right and then Left
Then Right is ticked first and Left second, and the order reads "Right → Left"
```

**Test data**

- a Breast step on a feed sheet nudged back 20 minutes (4:49 AM, was 5:09 AM), with Right and then Left ticked, not logged

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,566">

**The screen it ended on**, after: click at 87,566

<img src="final.png" width="512" alt="ticking the sides in order: the final screen">
