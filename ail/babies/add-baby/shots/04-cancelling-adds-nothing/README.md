# AddBaby · cancelling adds nothing

✅ **Holds.** After typing "Ida" in the Add a baby dialog and tapping Cancel, the dialog closed and Settings still shows the section called "Baby" (not "Babies"), with a single empty Name field, then "Add birth date" and "Add a baby"; no remove button and no "Ida" is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling adds nothing
Given the Add a baby dialog with "Ida" typed
When the parent taps Cancel
Then the section is still called "Baby", with one Name field and no remove button
```

**Test data**

- typed “Ida”
- a fresh US install with one unnamed baby (first run skipped)
- "Ida" typed as the name in the Add a baby dialog, then cancelled

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 356,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 356,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 73,319<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,319">

8. after: type “Ida” at 159,89<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “Ida” at 159,89">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
