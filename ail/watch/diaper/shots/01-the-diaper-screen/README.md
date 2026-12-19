# WatchDiaper · the diaper screen

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the diaper screen
Given the watch's Main
When the parent taps the Diaper row
Then Diaper reads "Diaper · " and the time of the tap, over the Pee and Poop tiles, both unticked, and Save
And there is no colour or texture yet, and for half a second nothing can be tapped
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="the diaper screen: the final screen">
