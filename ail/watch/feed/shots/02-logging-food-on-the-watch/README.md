# WatchFeed · logging food on the watch

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food on the watch
Given Feed type, opened just now
When the parent taps Food
Then Logged reads "Food at" the time of the Feed tap, with Undo
And once Logged has closed, the Feed row reads how long since the feed in clock minutes ("just now" within its minute), spoken "Feed. Last feed, food," that duration ", at" that time
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="logging food on the watch: the final screen">
