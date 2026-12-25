# RemoveBaby · removing a baby

✅ **Holds.** After tapping Remove in the "Remove Ida?" dialog, Settings showed the section called "Baby" with only the Name field holding Noa and no remove (trash) button. Home's top bar now reads "Noa" as plain text, without a switcher: the screen reader lists just "Noa", not a button, and Ida is gone.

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

- two babies in Settings, Noa and Ida, with Ida then removed through the dialog

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 283,332<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 283,332">

3. after: click at 264,134<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 264,134">

4. after: click at 26,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="removing a baby: the final screen">
