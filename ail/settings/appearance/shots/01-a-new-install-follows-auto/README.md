# Appearance · a new install follows auto

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install follows auto
Given a new install, its first run skipped
When the parent opens Settings
Then Appearance offers Auto, Night and Day, with Auto chosen
And under it "Auto uses Night in the evening and at night, while a sleep runs, and when the phone is in dark theme."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a new install follows auto: the final screen">
