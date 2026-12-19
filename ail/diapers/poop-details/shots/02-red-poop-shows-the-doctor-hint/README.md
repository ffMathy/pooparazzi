# PoopDetails · red poop shows the doctor hint

✅ **Holds.** Picking Red on the Diaper sheet with Poop ticked showed the hint "Pale, red or black poop can be a reason to call your doctor or health visitor." under the chips (seen on the screen after the first tap). After the second tap no colour chip is picked: Red reads just "Red · button" and Green is not picked either. No hint text shows anywhere on the sheet or in the screen reader list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: red poop shows the doctor hint
Given the Diaper sheet with Poop ticked
When the parent picks Red
Then the sheet reads "Pale, red or black poop can be a reason to call your doctor or health visitor."
And a second tap on Red clears it, and the hint is gone
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 131,482<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 131,482">

**The screen it ended on**, after: click at 131,441

<img src="final.png" width="512" alt="red poop shows the doctor hint: the final screen">
