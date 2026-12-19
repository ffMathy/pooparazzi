# LogWidget · the sleep button says how long the baby has slept

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button says how long the baby has slept
Given a 4×2 widget, and a sleep started on Home and nudged 15 minutes back
Then the widget's sleep button reads "Woke up" over how long the baby has slept in clock minutes ("16m" from 7:05 PM to 7:21 PM)
And it is spoken "Woke up, end sleep, Asleep" and that duration
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the sleep button says how long the baby has slept: the final screen">
