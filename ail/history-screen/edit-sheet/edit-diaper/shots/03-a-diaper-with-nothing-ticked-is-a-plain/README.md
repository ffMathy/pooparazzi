# EditDiaper · a diaper with nothing ticked is a plain change

✅ **Holds.** After unticking Pee (Poop was already off) and tapping Save, the sheet closed and History on "Yesterday · Wed 23 Dec" lists "Diaper" at 9:00 AM, with 0 pee and 0 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper with nothing ticked is a plain change
Given the edit sheet of a pee diaper yesterday at 9:00 AM
When the parent unticks Pee and taps Save
Then yesterday lists "Diaper" at 9:00 AM
```

**Test data**

- a pee diaper logged yesterday (Wed 23 Dec) at 9:00 AM, on a freshly installed app in the US region

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 204,27">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 36,78">

6. 👁 watched, click at 159,298<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,298">

7. 👁 watched, 1.1 s after click at 159,298<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,298">

8. 👁 watched, click at 87,313<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 87,313">

9. 👁 watched, 0.6 s after click at 87,313<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 87,313">

10. 👁 watched, 1.1 s after click at 87,313<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 87,313">

11. after: click at 36,78<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 36,78">

12. 👁 watched, 0.6 s after click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 233,615">

13. 👁 watched, 1.1 s after click at 233,615<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 233,615">

14. 👁 watched, 1.6 s after click at 233,615<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 233,615">

15. 👁 watched, 2.1 s after click at 233,615<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 233,615">

**The screen it ended on**, after: click at 233,615

<img src="final.png" width="512" alt="a diaper with nothing ticked is a plain change: the final screen">
