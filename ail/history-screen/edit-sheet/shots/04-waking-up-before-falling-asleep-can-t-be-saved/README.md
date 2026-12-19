# EditSheet · waking up before falling asleep can't be saved

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up before falling asleep can't be saved
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets Woke up to 12:00 PM
Then it reads "Waking up must come after falling asleep." and "Duration <1m · was 1h 00m"
And Save can't be tapped
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="waking up before falling asleep can't be saved: the final screen">
