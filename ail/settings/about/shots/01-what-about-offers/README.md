# About · what about offers

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what about offers
Given Settings on a new install
Then About reads "Pooparazzi" and "Version 0.1.0"
And its rows read "Introduction" ("How to use Pooparazzi, step by step"), "Privacy policy" ("What is stored, where, and your rights"), "Download my data" ("The whole log and the babies' names as a ZIP file"), "Import data" ("Merge a downloaded ZIP file into the log") and "Font licences" ("Google Sans Flex and Atkinson Hyperlegible Next, SIL Open Font License 1.1"), in that order
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="what about offers: the final screen">
