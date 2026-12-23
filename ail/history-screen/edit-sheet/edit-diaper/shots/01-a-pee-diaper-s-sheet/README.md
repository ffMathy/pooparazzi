# EditDiaper · a pee diaper's sheet

✅ **Holds.** Tapping the 9:00 AM pee row on yesterday opened a sheet titled "Edit diaper" (Yesterday · Tue 22 Dec) with a single Time block whose day reads "Yesterday" and whose time reads "9:00 AM", and below it the Pee tile (ticked) and the Poop tile (unticked).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a pee diaper's sheet
Given a pee diaper yesterday at 9:00 AM
When the parent taps its row on yesterday
Then "Edit diaper" opens with one Time block reading "Yesterday" and 9:00 AM, and Pee and Poop
```

**Test data**

- typed “pee 1d 09:00”
- a pee diaper logged yesterday, Tue 22 Dec, at 9:00 AM (the phone's now is Wed 23 Dec 17:53)

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00” at 600,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00” at 600,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “pee 1d 09:00” at 600,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00” at 600,490">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 204,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 204,27">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. 👁 watched, 0.6 s after click at 36,78<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 36,78">

11. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 36,78">

12. 👁 watched, click at 159,298<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,298">

13. 👁 watched, 0.6 s after click at 159,298<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 159,298">

14. 👁 watched, 1.1 s after click at 159,298<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,298">

15. 👁 watched, 1.6 s after click at 159,298<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 159,298">

16. 👁 watched, 2.1 s after click at 159,298<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 159,298">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a pee diaper's sheet: the final screen">
