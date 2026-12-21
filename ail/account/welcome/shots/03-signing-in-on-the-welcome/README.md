# Welcome · signing in on the welcome

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: signing in on the welcome
Given the Welcome
When the parent types "parent@example.com", taps "Email me a sign-in link" and opens the link in the email
Then the second card reads "Check your email" until the link is opened, and then the consent asks "Back up to Google Firebase?"
And after "I agree", Your baby follows, its hint reading "Names and birth dates are shared with your family and kept in your backup."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="signing in on the welcome: the final screen">
