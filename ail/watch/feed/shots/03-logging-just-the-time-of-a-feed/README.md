# WatchFeed · logging just the time of a feed

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time of a feed
Given Feed type, opened just now
When the parent taps Just the time
Then Logged reads "Feed at" the time of the Feed tap, with Undo
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="logging just the time of a feed: the final screen">
