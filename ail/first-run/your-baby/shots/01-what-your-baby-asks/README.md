# YourBaby · what your baby asks

✅ **Holds.** On the newly installed app's first screen, "Your baby" stands over "Both are optional. You can skip them now and add them later in Settings › Baby." It offers a Name field, "Add birth date", Continue and "Skip for now". It says "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch."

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

<img src="final.png" width="512" alt="what your baby asks: the final screen">
