# RemoveBaby · removing asks first

✅ **Holds.** After tapping Ida's trash button in Settings with Noa and Ida listed, a dialog asks "Remove Ida?" with "Their log is deleted from this phone and your watch. This can't be undone." and the buttons Cancel and Remove.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing asks first
Given Settings with two babies, "Noa" and "Ida"
When the parent taps the button spoken "Remove Ida"
Then a dialog asks "Remove Ida?" with "Their log is deleted from this phone and your watch. This can't be undone.", Cancel and Remove
```

**Test data**

- typed “Noa”
- typed “Ida”
- a first baby named Noa, entered in onboarding
- a second baby named Ida, added in Settings

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, type “Noa” at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, type “Noa” at 159,151">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 159,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,376">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 289,27">

8. 👁 watched, 0.8 s after click at 73,317<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.8 s after click at 73,317">

9. 👁 watched, type “Ida” at 159,89<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, type “Ida” at 159,89">

10. after: click at 73,317<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 73,317">

11. after: click at 275,288<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 275,288">

12. 👁 watched, 0.6 s after click at 283,332<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 283,332">

13. 👁 watched, 1.1 s after click at 283,332<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 283,332">

14. 👁 watched, 1.6 s after click at 283,332<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 283,332">

**The screen it ended on**, after: click at 283,332

<img src="final.png" width="512" alt="removing asks first: the final screen">
