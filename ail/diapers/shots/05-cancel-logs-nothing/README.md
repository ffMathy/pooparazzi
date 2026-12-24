# Diapers · cancel logs nothing

✅ **Holds.** With Pee ticked, Cancel closed the sheet and Home showed no diaper row (Today: 0 pee, 0 poop). One tap on Diaper right after opened the sheet "Diaper" 8:36 PM again, on screen by the 1.1 s watched frame, with the Pee and Poop checkboxes both empty.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- a fresh US install with nothing logged, onboarding and intro skipped
- a Diaper sheet with Pee ticked, then cancelled (nothing saved)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,565<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,565">

7. after: click at 265,441<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 265,441">

8. 👁 watched, 0.6 s after click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 233,553">

9. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 233,553">

10. 👁 watched, 1.6 s after click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 233,553">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
