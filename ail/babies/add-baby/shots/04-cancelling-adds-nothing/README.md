# AddBaby · cancelling adds nothing

✅ **Holds.** After tapping Cancel the dialog closed. Settings still shows the section heading "Baby" with a single Name field ("Noa") and no remove button; TalkBack reads "Baby", "Name, Noa · text field", "Add birth date · button", "Add a baby · button", with no "Remove …" button.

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
- one baby named "Noa" (extra babies Ida and Baby 3, left by an earlier scenario, removed through Settings)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 371,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 371,712">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,26">

5. after: click at 282,439<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 282,439">

6. after: click at 264,134<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,134">

7. after: click at 282,332<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 282,332">

8. after: click at 264,134<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 264,134">

9. after: click at 72,317<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 72,317">

10. after: type “Ida” at 159,89<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “Ida” at 159,89">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
