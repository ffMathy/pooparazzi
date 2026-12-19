# RemoveBaby · removing asks first

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing asks first
Given Settings with two babies, "Noa" and "Ida"
When the parent taps the button spoken "Remove Ida"
Then a dialog asks "Remove Ida?" with "Their log is deleted from this phone and your watch. This can't be undone.", Cancel and Remove
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="removing asks first: the final screen">
