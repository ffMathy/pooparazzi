# Introduction · the introduction from settings

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the introduction from settings
Given Settings
When the parent taps Introduction under About
Then the introduction opens on "Welcome to Pooparazzi"
And going back on its first page returns to Settings
When the parent opens it again and goes back after Next
Then the first page shows again
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the introduction from settings: the final screen">
