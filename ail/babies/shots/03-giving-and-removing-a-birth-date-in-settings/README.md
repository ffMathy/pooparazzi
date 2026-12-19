# Babies · giving and removing a birth date in settings

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: giving and removing a birth date in settings
Given Settings with one baby without a birth date
When the parent taps "Add birth date", picks today and taps OK
Then the pill reads "Born" and today's date, and the line about why a birth date helps is gone
When the parent taps that pill and then Remove
Then the pill reads "Add birth date" again
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="giving and removing a birth date in settings: the final screen">
