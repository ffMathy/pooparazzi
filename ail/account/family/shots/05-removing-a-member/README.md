# Family · removing a member

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing a member
Given a family of two that parent@example.com started, the parent signed in again on the phone
When the parent opens Settings
Then partner@example.com's row has Remove, spoken "Remove partner@example.com"
When the parent taps Remove
Then it asks "Remove partner@example.com?" with "They'll stop seeing the family's log from now on. What's already on their phone stays there.", Cancel and Remove
When the parent taps Remove
Then Family lists only "parent@example.com" with "Only you so far. Invite someone to share the log and the babies."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="removing a member: the final screen">
