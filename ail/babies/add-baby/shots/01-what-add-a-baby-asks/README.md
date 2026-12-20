# AddBaby · what add a baby asks

✅ **Holds.** After tapping "Add a baby" in Settings, where the screen reader lists a single 'Baby' section with 'Name, Noa', a dialog opened. It reads "Add a baby" and has a Name field, "+ Add birth date", the why line "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age.", the hint "Names and birth dates stay on this phone and your watch.", and Cancel and Add buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what add a baby asks
Given Settings with one baby, "Noa"
When the parent taps "Add a baby"
Then a dialog reads "Add a baby" with a Name field, "Add birth date", why a birth date helps, where names and birth dates go, Cancel and Add
```

**Test data**

- one baby named "Noa"

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 73,317

<img src="final.png" width="512" alt="what add a baby asks: the final screen">
