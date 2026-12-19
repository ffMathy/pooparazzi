# SignInLink · a link opened on a phone that didn't ask for it

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link opened on a phone that didn't ask for it
Given a new install showing the Welcome, and a sign-in link to parent@example.com that another phone asked for
When the parent opens the link on this phone
Then the card asks "To finish signing in, enter the email address the link was sent to.", with the Email field and "Sign in"
When the parent types "parent@example.com" and taps "Sign in"
Then the consent asks "Back up to Google Firebase?" for parent@example.com
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="a link opened on a phone that didn't ask for it: the final screen">
