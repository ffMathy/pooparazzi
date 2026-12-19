# WidgetReceipt · a sleep ended within a minute is cancelled on the widget

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep ended within a minute is cancelled on the widget
Given a sleep started on the widget a few seconds ago, its guard over
When the parent taps its Woke up
Then the status row reads "Sleep cancelled" with Undo, spoken "Undo sleep cancelled", and the sleep button "Start sleep"
And Undo makes the sleep run again: the sleep button reads "Woke up"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a sleep ended within a minute is cancelled on the widget: the final screen">
