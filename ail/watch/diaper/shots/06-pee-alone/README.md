# WatchDiaper · pee alone

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pee alone
Given Diaper, opened just now
When the parent ticks Pee and taps Save
Then Logged reads "Pee at" the time of the Diaper tap
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="pee alone: the final screen">
