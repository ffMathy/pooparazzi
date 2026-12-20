# RemoveBaby · removing a baby

✅ **Holds.** After tapping Remove, Settings showed the section called "Baby" with only Noa's field and no remove button. Back on Home, the top bar reads "Noa" with no switcher: there is no chevron, and TalkBack reads "Noa" as plain text, not as a button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing a baby
Given the "Remove Ida?" dialog
When the parent taps Remove
Then the section is called "Baby" again, with Noa's field and no remove button
And Home's top bar reads "Noa", without a switcher
```

**Test data**

- two babies, Noa and Ida, of which Ida was removed through the "Remove Ida?" dialog

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 282,332<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 282,332">

3. after: click at 263,134<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 263,134">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="removing a baby: the final screen">
