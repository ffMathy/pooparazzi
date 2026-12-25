# AddBaby · what add a baby asks

✅ **Holds.** After tapping "Add a baby" in Settings with one baby, Noa, a dialog titled "Add a baby" shows a Name field, an "Add birth date" button, "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age.", "Names and birth dates stay on this phone and your watch.", and the Cancel and Add buttons. The screen reader list names the same items.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what add a baby asks
Given Settings with one baby, "Noa"
When the parent taps "Add a baby"
Then a dialog reads "Add a baby" with a Name field, "Add birth date", why a birth date helps, where names and birth dates go, Cancel and Add
```

**Test data**

- typed “Noa”
- one baby named "Noa", without a birth date, added in onboarding

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 160,151<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 160,151">

3. after: click at 160,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,376">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: wait 3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 3 s">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

**The screen it ended on**, after: click at 73,317

<img src="final.png" width="512" alt="what add a baby asks: the final screen">
