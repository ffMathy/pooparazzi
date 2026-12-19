# EditSheet · a nudge shows what the time was

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge shows what the time was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m under Fell asleep
Then Fell asleep reads 12:55 PM and "was 1:00 PM", and "Duration 1h 05m · was 1h 00m"
And Save lists "Sleep · 1h 05m" over "12:55 PM – 2:00 PM"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a nudge shows what the time was: the final screen">
