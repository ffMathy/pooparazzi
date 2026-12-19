# Settings · the sections of settings

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sections of settings
Given a new install, its first run skipped, on Home
When the parent taps Settings
Then the screen reads "Settings" with Back, and its sections in order: Account, Baby, Appearance, Language, Watch, Notifications and About
And at the very bottom "Made with ❤️ by a father in Aarhus, Denmark", "Pooparazzi is open source", and buttons spoken "Source code on GitHub" and "The maker on LinkedIn"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="the sections of settings: the final screen">
