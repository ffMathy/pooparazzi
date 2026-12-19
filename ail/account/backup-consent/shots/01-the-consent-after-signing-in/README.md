# BackupConsent · the consent after signing in

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the consent after signing in
Given a new install that has just signed in on the Welcome as "parent@example.com", not agreed on this phone
Then a full screen asks "Back up to Google Firebase?" with "You're signed in as parent@example.com. Nothing has been uploaded yet. Before anything is, please agree to this:"
And it says what is uploaded, who sees it, where, and how to change one's mind, then "Details are in the privacy policy."
And it offers "I agree" and "Not now, sign out"
And nothing is in the backend yet
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the consent after signing in: the final screen">
