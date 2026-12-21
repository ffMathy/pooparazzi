# BreastFeed · unticking a side takes it out of the order

✅ **Holds.** After unticking Right (which was first) and ticking it again, the Left tile shows badge "1" and the Right tile shows badge "2", both ticked. The order under the tiles reads "Left → Right". The screen reader agrees: "Left, first", "Right, second", "Left then right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side takes it out of the order
Given the Breast step with Right and then Left ticked
When the parent unticks Right and ticks it again
Then Left is first and Right second, and the order reads "Left → Right"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,575<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,575">

**The screen it ended on**, after: click at 231,565

<img src="final.png" width="512" alt="unticking a side takes it out of the order: the final screen">
