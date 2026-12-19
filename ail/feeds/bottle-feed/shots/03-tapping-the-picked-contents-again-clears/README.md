# BottleFeed · tapping the picked contents again clears it

✅ **Holds.** After tapping the picked Formula again, neither Milk nor Formula is filled or checked. Both show as plain outlined buttons, and the screen reader reads them as "Milk · radiobutton" and "Formula · radiobutton" with no checked state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked contents again clears it
Given the Bottle step with Formula picked
When the parent taps Formula again
Then neither Milk nor Formula is picked
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 215,473

<img src="final.png" width="512" alt="tapping the picked contents again clears it: the final screen">
