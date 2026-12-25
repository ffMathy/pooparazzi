# AddBaby · cancelling adds nothing

✅ **Holds.** After tapping Cancel with "Ida" typed, the dialog closed and Settings still shows the section called "Baby" with a single, empty Name field, "Add birth date" and "Add a baby". No remove button is shown, and the screen reader list for the section has none either.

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
- "Ida" typed in the Add a baby dialog's Name field, then cancelled

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 288,23">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 289,27">

12. 👁 watched, click at 73,319<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 73,319">

13. 👁 watched, 1.1 s after click at 73,319<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 73,319">

14. 👁 watched, type “Ida” at 159,89<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, type “Ida” at 159,89">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. 👁 watched, 0.8 s after click at 220,288<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.8 s after click at 220,288">

17. 👁 watched, 1.6 s after click at 220,288<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 220,288">

**The screen it ended on**, after: click at 220,288

<img src="final.png" width="512" alt="cancelling adds nothing: the final screen">
