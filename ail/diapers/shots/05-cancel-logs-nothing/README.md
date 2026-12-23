# Diapers · cancel logs nothing

✅ **Holds.** With Pee ticked, tapping Cancel closed the sheet and Home showed no diaper row (Today still 0 pee, 0 poop). Tapping Diaper again opened the "Diaper" sheet at once (already open on the first watched screen, 0.6 s after the tap), over 5:02 PM, with the Pee and Poop checkboxes both empty.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- a fresh install (New: US) with onboarding and the welcome tour skipped, nothing logged
- a Diaper sheet opened now with Pee ticked, then cancelled

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,553">

8. after: click at 87,566<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 87,566">

9. 👁 watched, 0.6 s after click at 265,441<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 265,441">

10. 👁 watched, 1.1 s after click at 265,441<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 265,441">

11. 👁 watched, click at 233,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 233,553">

12. 👁 watched, 0.6 s after click at 233,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 233,553">

13. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 233,553">

14. 👁 watched, 1.6 s after click at 233,553<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 233,553">

**The screen it ended on**, after: click at 265,441

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
