# YourBaby · going back skips your baby

✅ **Holds.** With "Noa" typed on Your baby on a new install, pressing Back once led to the introduction ("Welcome to Pooparazzi", page 1 of 6). After skipping it, Home's top bar reads "Baby", and the screen reader list also says "Baby"; "Noa" was not saved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back skips your baby
Given a new install on Your baby with "Noa" typed
When the parent goes back
Then the introduction follows, and afterwards Home's top bar reads "Baby"
```

**Test data**

- typed “Noa”
- a new US install with "Noa" typed in the Name field on Your baby, not saved

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, type “Noa” at 159,151<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, type “Noa” at 159,151">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 0.7 s after click at 52,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 52,712">

9. 👁 watched, 1.3 s after click at 52,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 52,712">

10. 👁 watched, 1.9 s after click at 52,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.9 s after click at 52,712">

11. 👁 watched, 2.5 s after click at 52,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.5 s after click at 52,712">

12. 👁 watched, click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 288,23">

13. 👁 watched, 0.8 s after click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.8 s after click at 288,23">

14. 👁 watched, 1.4 s after click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.4 s after click at 288,23">

15. 👁 watched, 2 s after click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2 s after click at 288,23">

16. 👁 watched, 2.6 s after click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 288,23">

17. 👁 watched, 3.2 s after click at 288,23<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.2 s after click at 288,23">

**The screen it ended on**, after: click at 52,712

<img src="final.png" width="512" alt="going back skips your baby: the final screen">
