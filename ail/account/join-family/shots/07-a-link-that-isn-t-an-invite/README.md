# JoinFamily · a link that isn't an invite

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link that isn't an invite
Given a phone signed in as "partner@example.com"
When the partner opens the link https://demo-pooparazzi.web.app/join/short
Then the join screen says "This invite link isn't valid.", with Done
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a link that isn't an invite: the final screen">
