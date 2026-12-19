# LogWidget · after waking the sleep button says how long the baby is awake

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: after waking the sleep button says how long the baby is awake
Given a 4×2 widget, and a sleep that has just ended on the widget
Then the sleep button reads "Start sleep" over the clock minutes since the wake-up ("<1m" within its minute), spoken "Start sleep, Awake" and that duration
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="after waking the sleep button says how long the baby is awake: the final screen">
