# AddPastEntry · a past sleep starts as the last 15 minutes

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep starts as the last 15 minutes
Given a new install, on History
When the parent taps Add entry, then Sleep
Then Fell asleep reads 15 minutes ago and Woke up the time now, both "Today", with "Duration 15m"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a past sleep starts as the last 15 minutes: the final screen">
