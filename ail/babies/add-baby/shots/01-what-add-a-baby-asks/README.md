# AddBaby · what add a baby asks

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what add a baby asks
Given Settings with one baby, "Noa"
When the parent taps "Add a baby"
Then a dialog reads "Add a baby" with a Name field, "Add birth date", why a birth date helps, where names and birth dates go, Cancel and Add
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="what add a baby asks: the final screen">
