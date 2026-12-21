# PoopDetails · red poop shows the doctor hint

✅ **Holds.** After picking Red, the sheet read "Pale, red or black poop can be a reason to call your doctor or health visitor." under the colour chips (the sheet grew upward to fit it). A second tap on Red cleared it: on the screen now Red is not picked, no colour is picked, and the hint is gone.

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

- a Diaper sheet opened at 6:19 AM with Poop ticked and Pee not ticked; nothing saved

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 130,483<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 130,483">

**The screen it ended on**, after: click at 130,441

<img src="final.png" width="512" alt="red poop shows the doctor hint: the final screen">
