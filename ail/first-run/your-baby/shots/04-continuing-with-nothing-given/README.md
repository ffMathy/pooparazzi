# YourBaby · continuing with nothing given

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: continuing with nothing given
Given a new install on Your baby
When the parent taps Continue without typing a name or picking a date
Then the introduction follows, and afterwards Home's top bar reads "Baby"
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="continuing with nothing given: the final screen">
