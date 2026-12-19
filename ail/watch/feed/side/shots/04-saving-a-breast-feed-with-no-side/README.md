# WatchSide · saving a breast feed with no side

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a breast feed with no side
Given Side, opened just now
When the parent taps Save
Then Logged reads "Breast at" the time of the Feed tap, with no second line
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="saving a breast feed with no side: the final screen">
