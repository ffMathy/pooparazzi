# WatchTime · the crown moves the time a minute a step

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown moves the time a minute a step
Given Time for a food feed logged just now
When the parent turns the crown three steps anticlockwise, then one step clockwise
Then Time reads "Feed · −3m", then "Feed · −2m", over the time 2 minutes ago
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="the crown moves the time a minute a step: the final screen">
