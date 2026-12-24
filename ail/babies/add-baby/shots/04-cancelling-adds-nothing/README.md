# AddBaby · cancelling adds nothing

✅ **Holds.** After tapping Cancel with "Ida" typed, the dialog closed and Settings still shows the section called "Baby" (not "Babies"), with a single empty Name field, "Add birth date" and "Add a baby". There is no remove button on the screen, and the screen reader list reads only "Baby, Name · text field, Add birth date · button, Add a baby · button" for the section.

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
- a freshly installed app (New: US) with one unnamed baby, onboarding skipped
- "Ida" typed as the name in the Add a baby dialog, then cancelled

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: click at 73,319<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 73,319">

7. after: type “Ida” at 160,89<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “Ida” at 160,89">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
