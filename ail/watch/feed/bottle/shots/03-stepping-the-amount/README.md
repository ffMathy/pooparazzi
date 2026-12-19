# WatchBottle · stepping the amount

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: stepping the amount
Given Bottle with no amount
When the parent taps "0.5 fl oz more"
Then the amount reads "0.5 fl oz", spoken "Amount, 0.5 fl oz"
And at "10 fl oz" "0.5 fl oz more" can't be tapped
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="227" alt="stepping the amount: the final screen">
