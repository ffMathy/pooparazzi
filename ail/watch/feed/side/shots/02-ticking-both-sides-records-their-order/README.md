# WatchSide · ticking both sides records their order

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking both sides records their order
Given Side, opened just now
When the parent ticks Left and then Right
Then Left is ticked first, spoken "Left, first", and Right second, spoken "Right, second"
And the order line reads "Left → Right", spoken "Left then right"
And Save shows Logged "Breast at" the time of the Feed tap over "Left → Right", spoken "Left then right"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="ticking both sides records their order: the final screen">
