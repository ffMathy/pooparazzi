# TodayGrid · Today before anything is logged

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today before anything is logged
Given a new install
Then Today reads "0" feeds, "0" pee, "0" poop and "<1m" sleep
And it is spoken "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Today before anything is logged: the final screen">
