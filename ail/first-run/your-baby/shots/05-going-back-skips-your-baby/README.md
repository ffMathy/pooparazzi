# YourBaby · going back skips your baby

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back skips your baby
Given a new install on Your baby with "Noa" typed
When the parent goes back
Then the introduction follows, and afterwards Home's top bar reads "Baby"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="going back skips your baby: the final screen">
