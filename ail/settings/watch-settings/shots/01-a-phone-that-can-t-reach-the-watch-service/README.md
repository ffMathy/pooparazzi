# WatchSettings · a phone that can't reach the watch service

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a phone that can't reach the watch service
Given a new install, its first run skipped, on a phone whose watch service fails
When the parent opens Settings
Then once it has tried, Watch reads "Couldn't save · Tap to retry" (while trying, "Syncing with watch…"), with "Sync now" and no "No watch yet"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a phone that can't reach the watch service: the final screen">
