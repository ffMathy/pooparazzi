# AddPastEntry · every kind of past entry is listed by its kind

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past entry is listed by its kind
Given past entries yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM, a Breast on the Left at 10:00 AM, a diaper with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop", "Diaper", "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="every kind of past entry is listed by its kind: the final screen">
