# BottleFeed · tapping the picked contents again clears it

✅ **Holds.** With Formula picked on the Bottle step, one tap on Formula cleared it: Milk and Formula are now both plain outlined buttons with no fill and no check, so neither is picked. The sheet is still on the Bottle step at 16:45.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the picked contents again clears it
Given the Bottle step with Formula picked
When the parent taps Formula again
Then neither Milk nor Formula is picked
```

**Test data**

- an open Bottle step at 16:45 (United Kingdom phone) with Formula picked and the amount at 300 ml, not logged

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 216,473

<img src="final.png" width="512" alt="tapping the picked contents again clears it: the final screen">
