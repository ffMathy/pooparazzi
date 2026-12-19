# WatchBottle · the bottle screen

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the bottle screen
Given Feed type on a watch set to US English, with no bottle logged
When the parent taps Bottle
Then Bottle reads "Bottle · " and the time of the Feed tap, over Milk and Formula, neither chosen
And the amount reads "No amount", its "0.5 fl oz less" button can't be tapped, and the chips read 2, 3 and 4 fl oz, none chosen
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="the bottle screen: the final screen">
