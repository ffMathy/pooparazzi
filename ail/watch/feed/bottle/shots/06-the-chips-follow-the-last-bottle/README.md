# WatchBottle · the chips follow the last bottle

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the chips follow the last bottle
Given a bottle of 4.5 fl oz logged a minute ago
When the parent opens Bottle again
Then the chips read 3.5, 4.5 and 5.5 fl oz, the middle one spoken "4.5 fl oz, as last time", none chosen
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="the chips follow the last bottle: the final screen">
