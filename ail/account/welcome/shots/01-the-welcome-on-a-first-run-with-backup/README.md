# Welcome · the welcome on a first run with backup

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the welcome on a first run with backup
Given a new install of a build with a backup, nobody signed in
When the app opens
Then the screen reads "No account needed" over "Pooparazzi works fully without an account. Choose where your log is kept. You can change your mind later."
And a first card "Only on this phone" says the log is lost with the phone, that cloud backup can be switched on later in Settings › Account, and offers "Continue without an account"
And a second card "Back up to the cloud" offers "Continue with Google", then "or use email" with an Email field and "Email me a sign-in link", and "By continuing you agree to the privacy policy."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the welcome on a first run with backup: the final screen">
