# Babies · one baby has no remove button

✅ **Holds.** The section heading reads "Baby". Under it are one Name field (holding "Noa", the name left from an earlier scenario), the "Add birth date" pill and the "Add a baby" pill. There is no remove button: the screen reader list also goes straight from the Name field to Add birth date and Add a baby. Under them are "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: one baby has no remove button
Given Settings with one baby
Then the section is called "Baby", with one Name field, "Add birth date", "Add a baby" and no remove button
And under them "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="one baby has no remove button: the final screen">
