# YourBaby · what your baby asks

✅ **Holds.** After a fresh install (New: US), the screen reads "Your baby" over "Both are optional. You can skip them now and add them later in Settings › Baby." It offers a Name text field, an "Add birth date" button, Continue and "Skip for now". It says "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and "Names and birth dates stay on this phone and your watch." The TalkBack readout confirms the same order.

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

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="what your baby asks: the final screen">
