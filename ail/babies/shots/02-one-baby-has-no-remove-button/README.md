# Babies · one baby has no remove button

✅ **Holds.** Settings with one baby shows the section heading "Baby", a single Name field ("Noa") with no remove button at its end, and the "Add birth date" and "Add a baby" pills; the screen reader list shows no remove button between them either. Under them are "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: one baby has no remove button
Given Settings with one baby
Then the section is called "Baby", with one Name field, "Add birth date", "Add a baby" and no remove button
And under them "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch."
```

**Test data**

- one baby named Noa without a birth date, left from an earlier scenario

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 289,27

<img src="final.png" width="512" alt="one baby has no remove button: the final screen">
