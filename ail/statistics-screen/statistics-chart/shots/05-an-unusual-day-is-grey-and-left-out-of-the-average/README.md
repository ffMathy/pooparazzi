# StatisticsChart · an unusual day is grey and left out of the average

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an unusual day is grey and left out of the average
Given sleeps from 12:00 PM to 1:30 PM on each of the last five days, and another from 3:00 PM to 7:00 PM yesterday
When the parent opens Sleep
Then Sleep reads "1h 30m"
And the chart shows "Unusual day" and "Grey bars are days unlike the others, such as a half-logged day. They are left out of the average."
And it is spoken with "1 day unlike the others is left out of the average."
And pressing yesterday's bar reads yesterday's short date, "· 5h 30m · Unusual"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="an unusual day is grey and left out of the average: the final screen">
