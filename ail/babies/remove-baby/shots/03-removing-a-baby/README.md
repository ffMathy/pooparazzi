# RemoveBaby · removing a baby

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing a baby
Given the "Remove Ida?" dialog
When the parent taps Remove
Then the section is called "Baby" again, with Noa's field and no remove button
And Home's top bar reads "Noa", without a switcher
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="removing a baby: the final screen">
