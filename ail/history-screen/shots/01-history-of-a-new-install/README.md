# HistoryScreen · History of a new install

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: History of a new install
Given a new install
When the parent taps History on Home
Then "History" opens with Back and a Statistics button, on "Today ·" and today's short date
And Previous day and Next day can't be tapped
And the counts read 0 feeds, 0 pee, 0 poop and "<1m" sleep, spoken "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep"
And the list reads "Nothing logged on this day.", with "Add entry"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="History of a new install: the final screen">
