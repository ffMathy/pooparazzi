# TodayGrid · Today counts what was logged today

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Today counts what was logged today
Given a feed logged now with Just the time, a diaper with Pee and Poop logged now, then a sleep that started 20 minutes ago and still runs
Then Today reads "1" "feed", "1" "pee", "1" "poop" and the running sleep's clock minutes ("20m")
And it is spoken "Today: 1 feed, 1 pee, 1 poop, 20 minutes sleep"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Today counts what was logged today: the final screen">
