# LogWidget · a new widget has nothing to show yet

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new widget has nothing to show yet
Given a new install, and a 4×2 widget placed at 358 × 208
Then it shows Feed, Diaper and Start sleep, with no line under any of them
And its status row is empty, as the only baby has no name
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a new widget has nothing to show yet: the final screen">
