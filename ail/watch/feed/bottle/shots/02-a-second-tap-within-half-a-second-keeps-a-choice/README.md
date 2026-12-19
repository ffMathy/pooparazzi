# WatchBottle · a second tap within half a second keeps a choice

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within half a second keeps a choice
Given Bottle with nothing chosen
When the parent taps Milk twice within half a second
Then Milk stays chosen
And a tap on Milk a second later clears it
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="a second tap within half a second keeps a choice: the final screen">
