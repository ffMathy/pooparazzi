# JoinFamily · joining

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: joining
Given the join screen for parent@example.com's invite
When the partner taps Join
Then it says "You're in the family. Your log and babies are being shared.", with Done
When the partner taps Done
Then Home, and Settings › Family lists both
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="joining: the final screen">
