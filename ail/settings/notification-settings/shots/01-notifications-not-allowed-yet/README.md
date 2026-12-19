# NotificationSettings · notifications not allowed yet

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications not allowed yet
Given a new install that has not been allowed to notify, its first run skipped
When the parent opens Settings
Then Notifications reads "Notifications are off" over "Turn them on to see a running sleep outside the app"
And under "What comes next" the rows "Next feed", "Next poop" and "Next sleep and wake-up" each read "Off"
And under them "What Home expects next, as a silent notification while the app is closed. Tap one to turn it on or off in Android's notification settings."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="notifications not allowed yet: the final screen">
