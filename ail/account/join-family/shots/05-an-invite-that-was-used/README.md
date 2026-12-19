# JoinFamily · an invite that was used

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite that was used
Given partner@example.com joined with parent@example.com's invite
When the partner opens the same invite link again
Then the join screen says "This invite has expired or was already used. Ask for a new one.", with Done
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="an invite that was used: the final screen">
