# BreastFeed · unticking a side takes it out of the order

✅ **Holds.** Starting from Right ticked first and Left second ("Right → Left"), Right was unticked and ticked again. The Left tile now shows badge "1", the Right tile shows badge "2", both are checked, and the order reads "Left → Right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side takes it out of the order
Given the Breast step with Right and then Left ticked
When the parent unticks Right and ticks it again
Then Left is first and Right second, and the order reads "Left → Right"
```

**Test data**

- a Breast step on a sheet nudged back 20 minutes (9:44 AM, was 10:04 AM), with Right and then Left ticked

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,575<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,575">

**The screen it ended on**, after: click at 231,575

<img src="final.png" width="512" alt="unticking a side takes it out of the order: the final screen">
