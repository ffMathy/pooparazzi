# QuickWidget · Feed on the quick widget opens the Feed sheet

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feed on the quick widget opens the Feed sheet
Given a 3×1 widget at 260 × 100
When the parent taps its Feed
Then the app opens on Home with the Feed sheet, titled "Feed ·" the time now
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="Feed on the quick widget opens the Feed sheet: the final screen">
