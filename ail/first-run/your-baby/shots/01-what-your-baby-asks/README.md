# YourBaby · what your baby asks

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what your baby asks
Given a new install
When the app opens
Then the screen reads "Your baby" over "Both are optional. You can skip them now and add them later in Settings › Baby."
And it offers a Name field, "Add birth date", Continue and "Skip for now"
And it says why a birth date helps, and that names and birth dates stay on this phone and the watch
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="what your baby asks: the final screen">
