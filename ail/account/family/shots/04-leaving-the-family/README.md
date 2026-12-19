# Family · leaving the family

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: leaving the family
Given the partner's Family section in a family of two
When the partner taps "Leave family"
Then it asks "Leave the family?" with "You'll stop seeing its log and babies. Your phone keeps its log and starts a new family of your own.", Cancel and Leave
When the partner taps Cancel, then "Leave family" again and Leave
Then Family lists only "partner@example.com" with "You · Started the family" and "Only you so far. Invite someone to share the log and the babies."
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="leaving the family: the final screen">
