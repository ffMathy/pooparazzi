# ForecastLines · Diaper says when the next poop is expected

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper says when the next poop is expected
Given poop diapers at 9:00 AM and 9:00 PM on each of the last four days, and a poop diaper logged now
Then Diaper's second line reads "12h 00m"
And it is spoken "next poop in about 12 hours, around" the time 12 hours from now
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Diaper says when the next poop is expected: the final screen">
