# BreastFeed · ticking the sides in order

✅ **Holds.** After ticking Right and then Left on the Breast step, Right is checked with badge "1", Left is checked with badge "2", and the order under the tiles reads "Right → Left".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking the sides in order
Given the Breast step
When the parent ticks Right and then Left
Then Right is ticked first and Left second, and the order reads "Right → Left"
```

**Test data**

- a Feed sheet at its Breast step, nudged back 20 minutes (6:46 AM, was 7:06 AM), with Right and then Left ticked, not logged

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,566<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,566">

**The screen it ended on**, after: click at 87,566

<img src="final.png" width="512" alt="ticking the sides in order: the final screen">
