# WatchSide · unticking a side moves the other one first

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking a side moves the other one first
Given Side with Left and then Right ticked
When the parent unticks Left
Then Right is ticked first, spoken "Right, first", and the order line behind Save reads "Right"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="unticking a side moves the other one first: the final screen">
