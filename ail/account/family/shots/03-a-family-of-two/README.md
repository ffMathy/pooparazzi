# Family · a family of two

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a family of two
Given partner@example.com joined the family parent@example.com started
When the partner opens Settings
Then Family lists "partner@example.com" with "You", then "parent@example.com" with "Started the family", with "Invite someone" and "Leave family", and no Remove
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a family of two: the final screen">
