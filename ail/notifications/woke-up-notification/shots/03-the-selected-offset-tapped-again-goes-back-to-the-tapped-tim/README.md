# WokeUpNotification · the selected offset tapped again goes back to the tapped time

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the selected offset tapped again goes back to the tapped time
Given the woke-up notification moved with −10m
When the parent taps "✓ −10m"
Then it reads "Woke up at" the time Woke up was tapped again, with "−5m", "−10m" and "−15m"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the selected offset tapped again goes back to the tapped time: the final screen">
