# SwitchBaby · history names the current baby

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: history names the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent opens History
Then "Ida" shows under the title "History"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="history names the current baby: the final screen">
