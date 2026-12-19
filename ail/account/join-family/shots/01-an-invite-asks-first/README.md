# JoinFamily · an invite asks first

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite asks first
Given a phone signed in as "partner@example.com", and an invite link from "parent@example.com" opened
Then a screen "Family invite" reads "Opening the invite…", then asks "Join parent@example.com's family?" with "Your babies and your log on this phone are added to the family's and shared with its members. You'll see theirs too."
And "Your first baby and the family's first baby become one baby.", with Join and "Not now"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="an invite asks first: the final screen">
