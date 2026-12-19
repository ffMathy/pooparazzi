# WatchTile · the tile shows the last feed and diaper

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the tile shows the last feed and diaper
Given a food feed and then a pee logged on the watch a moment ago
When the parent swipes to the Tile
Then its title reads "Pee" and how long ago ("Pee just now", or "Pee 1m ago" once the minute has turned), spoken "Last diaper, pee," and that
And the rows read the same time since, spoken "Feed. Last feed" and "Diaper. Last diaper" and how long ago
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="the tile shows the last feed and diaper: the final screen">
