# WokeUpNotification · the woke-up notification

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the woke-up notification
Given notifications allowed, and a sleep started 20 minutes ago
When the parent taps Woke up on its notification
Then the shade shows "Woke up at" the time now, over "Slept" the sleep's length in clock minutes "·" its start "–" its end ("Slept 21m · 6:07 PM – 6:28 PM")
And it has the buttons "−5m", "−10m" and "−15m", and can be swiped away
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the woke-up notification: the final screen">
