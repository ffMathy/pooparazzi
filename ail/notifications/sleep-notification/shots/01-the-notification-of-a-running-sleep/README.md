# SleepNotification · the notification of a running sleep

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the notification of a running sleep
Given notifications allowed, and a sleep started on Home and nudged 20 minutes back
Then the shade shows "Asleep" over how long it has run in clock minutes and since when ("21m · since 6:07 PM")
And expanded it adds "Today · 0 feeds · 0 pee · 0 poop ·" and that duration, then "sleep"
And it has one button, Woke up, and cannot be swiped away
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the notification of a running sleep: the final screen">
