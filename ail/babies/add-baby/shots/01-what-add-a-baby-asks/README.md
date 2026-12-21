# AddBaby · what add a baby asks

✅ **Holds.** With one baby, Noa, tapping "Add a baby" opens a dialog titled "Add a baby". It holds a Name field, an "+ Add birth date" button, the line "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age.", the hint "Names and birth dates stay on this phone and your watch.", and Cancel and Add buttons. TalkBack reads the same items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what add a baby asks
Given Settings with one baby, "Noa"
When the parent taps "Add a baby"
Then a dialog reads "Add a baby" with a Name field, "Add birth date", why a birth date helps, where names and birth dates go, Cancel and Add
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 73,317<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 73,317">

3. after: click at 220,289<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 220,289">

**The screen it ended on**, after: click at 73,317

<img src="final.png" width="512" alt="what add a baby asks: the final screen">
