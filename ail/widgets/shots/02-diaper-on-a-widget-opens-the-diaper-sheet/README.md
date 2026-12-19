# Widgets · Diaper on a widget opens the Diaper sheet

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Diaper on a widget opens the Diaper sheet
Given a 4×2 widget on the home screen
When the parent taps its Diaper button, spoken "Log diaper"
Then the app opens on Home with the Diaper sheet, titled "Diaper ·" the time now, with Pee, Poop and Save
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Diaper on a widget opens the Diaper sheet: the final screen">
