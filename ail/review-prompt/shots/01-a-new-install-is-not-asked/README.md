# ReviewPrompt · a new install is not asked

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install is not asked
Given a new install, its first run skipped, with a sleep started and ended
When Home is idle
Then no "Enjoying Pooparazzi?" shows
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a new install is not asked: the final screen">
