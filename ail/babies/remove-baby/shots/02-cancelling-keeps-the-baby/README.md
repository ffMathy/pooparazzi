# RemoveBaby · cancelling keeps the baby

✅ **Holds.** After tapping Cancel in the "Remove Ida?" dialog, the dialog closed and the Babies section in Settings still lists both babies: the name fields read "Noa" and "Ida", each with its remove button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling keeps the baby
Given the "Remove Ida?" dialog
When the parent taps Cancel
Then the section still lists Noa and Ida
```

**Test data**

- two babies in Settings, "Noa" and "Ida", with the "Remove Ida?" dialog open (left on screen by the earlier scenario)

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 191,134

<img src="final.png" width="512" alt="cancelling keeps the baby: the final screen">
