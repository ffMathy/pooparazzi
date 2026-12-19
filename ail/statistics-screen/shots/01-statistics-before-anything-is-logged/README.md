# StatisticsScreen · Statistics before anything is logged

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Statistics before anything is logged
Given a new install
When the parent taps Statistics on Home
Then "Statistics" opens with Back and a History button, and reads "Statistics start as soon as something is logged."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Statistics before anything is logged: the final screen">
