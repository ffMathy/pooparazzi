# Diapers · cancel logs nothing

✅ **Holds.** With Pee ticked, tapping Cancel closed the sheet and Home showed no diaper row (Today still at 0 pee, 0 poop). Tapping Diaper then opened the sheet again at once (already open on the first watched screen, 0.5 s after the tap), titled "Diaper" 10:25 AM, with the Pee and Poop checkboxes both empty.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: cancel logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent taps Cancel
Then the sheet closes, Home shows no diaper row, and Diaper opens the sheet again at once with nothing ticked
```

**Test data**

- a freshly installed app (New: US), onboarding skipped, nothing logged
- a Diaper sheet opened now with Pee ticked, then cancelled

**Steps** (12)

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

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 0.5 s after click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.5 s after click at 233,553">

9. 👁 watched, 0.9 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.9 s after click at 233,553">

10. 👁 watched, 1.3 s after click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.3 s after click at 233,553">

11. 👁 watched, 1.7 s after click at 233,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.7 s after click at 233,553">

12. 👁 watched, 2.1 s after click at 233,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 233,553">

**The screen it ended on**, after: click at 233,553

<img src="final.png" width="512" alt="cancel logs nothing: the final screen">
