# WatchTile · a fresh tile

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a fresh tile
Given a new install, with nothing logged
When the parent swipes to the Tile
Then it reads "No feeds yet" in the Feed row, "No diapers yet" in the Diaper row, and "Start sleep", with no title
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="a fresh tile: the final screen">
