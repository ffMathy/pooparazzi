# Watch · main while the baby sleeps

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main while the baby sleeps
Given a sleep that started 10 minutes ago
When the parent is on Main
Then the title line reads "Asleep" and how long in clock minutes since the start ("Asleep 10m" right then, "Asleep 11m" once the minute turns), spoken "Asleep," that duration ", since" the sleep's start
And the sleep edge button reads "Woke up" over that duration after the history icon, spoken "Woke up, end sleep", in the state "Asleep since" the sleep's start
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="main while the baby sleeps: the final screen">
