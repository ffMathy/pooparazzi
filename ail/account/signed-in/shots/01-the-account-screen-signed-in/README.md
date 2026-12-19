# SignedIn · the account screen signed in

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the account screen signed in
Given a phone signed in by email as "parent@example.com", agreed to the backup, and backed up just now
When the parent opens Settings › Account
Then it reads "Signed in as" and "parent@example.com", "Backed up ·" and the backup's time ("Backed up · 14:31"), with "Back up now", "Sign out" and "Delete account…"
And "Signing out keeps the log on this phone."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the account screen signed in: the final screen">
