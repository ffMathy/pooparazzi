# WatchSettings · what the watch face shows

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what the watch face shows
Given Settings on a new install
Then "On the watch face" lists "Next feed", "Next poop" and "Next sleep and wake-up", all ticked
And under them "The watch face shows the earliest of these, while the baby sleeps and while awake."
When the parent taps "Next poop"
Then "Next poop" is no longer ticked, and the other two still are
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="what the watch face shows: the final screen">
