# AddBaby · cancelling adds nothing

✅ **Holds.** After tapping Cancel with "Ida" typed, the dialog closed and Settings still shows the section called "Baby" with one Name field ("Noa"), followed only by "Add birth date" and "Add a baby". There is no Ida field and no remove button, on the screen or in the screen reader's list for the section.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancelling adds nothing
Given the Add a baby dialog with "Ida" typed
When the parent taps Cancel
Then the section is still called "Baby", with one Name field and no remove button
```

**Test data**

- typed “Noa”
- typed “Ida”
- a fresh install (New: US) with one baby named "Noa"
- "Ida" typed in the Add a baby dialog, then cancelled

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “Noa” at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,151">

4. after: click at 159,376<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,376">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 289,27">

7. after: click at 73,317<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 73,317">

8. after: type “Ida” at 159,89<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “Ida” at 159,89">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
