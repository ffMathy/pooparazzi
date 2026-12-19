# HomeLamp · the Lamp before the first feed

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp before the first feed
Given a new install
Then the Lamp reads "Last fed" over "–" and "No feeds yet", spoken "Last fed, No feeds yet"
And tapping it opens nothing
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the Lamp before the first feed: the final screen">
