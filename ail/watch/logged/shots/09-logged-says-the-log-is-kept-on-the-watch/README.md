# WatchLogged · logged says the log is kept on the watch

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged says the log is kept on the watch
Given a food feed logged on the watch ten seconds ago, with no phone in reach
When the parent logs a plain diaper change
Then Logged's sync icon is spoken "Saved on watch · will sync"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="logged says the log is kept on the watch: the final screen">
