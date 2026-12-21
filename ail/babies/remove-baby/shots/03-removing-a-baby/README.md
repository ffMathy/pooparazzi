# RemoveBaby · removing a baby

❌ **Does not hold.** I couldn't set up the Given because the app ignored all input on its first screen. After a fresh install (New: US) it showed the "Your baby" onboarding. Typing "Noa" into the Name field several times left only the "Name" placeholder. I tapped "Skip for now" four times (the close-up confirms each touch hit it), switched the clock to real time and used "Wait one step"; the onboarding still shows unchanged, 4 s after the last tap. So I could never reach Settings to add Noa and Ida, open the "Remove Ida?" dialog and tap Remove.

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

- typed “Noa”

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. 👁 watched, 1.1 s after click at 159,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 159,429">

5. 👁 watched, 2.1 s after click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 159,429">

6. 👁 watched, 3.1 s after click at 159,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 159,429">

7. 👁 watched, 4.1 s after click at 159,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 159,429">

**The screen it ended on**, after: click at 159,429

<img src="final.png" width="512" alt="removing a baby: the final screen">
