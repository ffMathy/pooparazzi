# SinceRows · a diaper shows in the second row

✅ **Holds.** After logging a pee diaper at 2:31 AM, the diaper row on Home reads "Pee" over "just now · 2:31 AM", and the screen reader list says "Last diaper, pee, just now, at 2:31 AM". No sleep has ended yet, so there is no row 1, as the spec decides, and the diaper row stands alone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper shows in the second row
Given a pee diaper logged now
Then the second row reads "Pee" over "just now ·" and the diaper's time
And it is spoken "Last diaper, pee, just now, at" the diaper's time
```

**Test data**

- a pee diaper logged now (2:31 AM) through Home's Diaper button, in a freshly installed US app with no other logs

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 233,553">

9. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 233,553">

10. 👁 watched, click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 87,566">

11. 👁 watched, 0.6 s after click at 87,566<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 87,566">

12. 👁 watched, 1.1 s after click at 87,566<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 87,566">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 233,647">

15. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper shows in the second row: the final screen">
