# SignedIn · signing out

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: signing out
Given the Account screen signed in as "parent@example.com"
When the parent taps "Sign out"
Then the Account screen is signed out, with the Email field and "Email me a sign-in link"
And Settings › Account's row reads "Not signed in"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="signing out: the final screen">
