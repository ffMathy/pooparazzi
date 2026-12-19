# Family · inviting someone

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: inviting someone
Given the Family section of parent@example.com
When the parent taps "Invite someone"
Then the share sheet opens with "Join my family on Pooparazzi to share our baby log:", the invite's link on the project's website (https://demo-pooparazzi.web.app/join/ and a 22-character code) and "(works once, for 6 days)"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="inviting someone: the final screen">
