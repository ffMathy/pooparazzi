# SignedIn · deleting the account asks first

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting the account asks first
Given the Account screen signed in by email
When the parent taps "Delete account…"
Then "Delete account?" asks in place, saying "This deletes your account and your place in the family. If you're the family's only member, its backup is deleted too. The log on this phone stays."
And "We'll email you a link to confirm. Open it on this phone.", with Cancel and "Email me a link"
When the parent taps Cancel
Then the confirmation closes and "Delete account…" is back
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="deleting the account asks first: the final screen">
