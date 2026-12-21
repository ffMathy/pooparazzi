# AddBaby · cancelling adds nothing

✅ **Holds.** After Cancel the dialog closed. The Settings section is still headed "Baby" with one Name field ("Noa"), "Add birth date" and "Add a baby", and no remove button. The TalkBack list reads "Baby", "Name, Noa · text field", "Add birth date · button" and "Add a baby · button", with no "Remove" button.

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
- a fresh install (New: US) onboarded with one baby named "Noa"

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: type “Noa” at 159,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,150">

4. after: click at 159,375<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,375">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,605">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: click at 72,317<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 72,317">

13. after: type “Ida” at 159,89<br>
   <img src="step-13.png" width="512" alt="step 13: after: type “Ida” at 159,89">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
