# QuickWidget · the quick widget shows three labelled buttons

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget shows three labelled buttons
Given a 3×1 widget placed at 260 × 100
Then it shows Feed, Diaper and Start sleep, spoken "Log feed", "Log diaper" and "Start sleep", with no times
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the quick widget shows three labelled buttons: the final screen">
