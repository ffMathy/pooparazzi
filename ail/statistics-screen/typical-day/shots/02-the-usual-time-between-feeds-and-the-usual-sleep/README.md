# TypicalDay · the usual time between feeds and the usual sleep

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the usual time between feeds and the usual sleep
Given on each of the last four days a feed at 8:00 AM and at 11:00 AM, and a sleep from 12:00 PM to 1:30 PM
When the parent opens Statistics
Then "Typical day" reads "Last 30 days", "By day" and "By night"
And "Between feeds" reads "3h 00m" over "3h 00m–3h 00m" by day and "–" by night
And "Sleep" reads "1h 30m" over "1h 30m–1h 30m" by day and "–" by night, and "Between diapers" and "Awake" read "–"
And "Between feeds" is spoken "Between feeds. By day: about 3 hours, usually 3 hours to 3 hours. By night: not logged."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the usual time between feeds and the usual sleep: the final screen">
