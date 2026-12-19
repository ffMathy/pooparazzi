# JoinFamily · an invite from your own family

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite from your own family
Given partner@example.com in parent@example.com's family, holding an invite to it
When the partner opens that invite
Then the join screen says "You're already in this family.", with Done
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="an invite from your own family: the final screen">
