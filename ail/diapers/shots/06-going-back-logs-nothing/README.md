# Diapers · going back logs nothing

✅ **Holds.** After going back with Pee ticked, the Diaper sheet closed and Home is shown with no diaper row: only "Last fed – No feeds yet", Today at 0 feeds, 0 pee, 0 poop, and the screen reader list has no "Last diaper" line.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back logs nothing
Given the Diaper sheet opened now, Pee ticked
When the parent goes back
Then the sheet closes and Home shows no diaper row
```

**Test data**

- a fresh US install with nothing logged, onboarding skipped
- a Diaper sheet opened now with Pee ticked, left by Back without saving

**Steps** (16)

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

6. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 288,23">

7. 👁 watched, click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 233,553">

8. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,553">

9. 👁 watched, click at 87,566<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 87,566">

10. 👁 watched, 0.6 s after click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 87,566">

11. 👁 watched, 1.1 s after click at 87,566<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 87,566">

12. after: click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,23">

13. 👁 watched, 0.6 s after click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 53,712">

14. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 53,712">

15. 👁 watched, 1.6 s after click at 53,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 53,712">

16. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 53,712">

**The screen it ended on**, after: click at 53,712

<img src="final.png" width="512" alt="going back logs nothing: the final screen">
