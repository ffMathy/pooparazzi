# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved back during a sleep ends it at the moved time
Given a sleep that started 20 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done, and Logged closes
Then Logged read "Food at" the time 10 minutes ago over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the moved time
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
