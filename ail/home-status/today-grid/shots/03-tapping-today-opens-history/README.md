# TodayGrid · tapping Today opens History

✅ **Holds.** On a fresh install (Home showed 0 feeds), one tap on Today opened the History screen, headed "History", with the day heading "Today · Sat 26 Dec", which is today's date (Saturday 26 December 2026). Next day is disabled and the list says "Nothing logged on this day."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping Today opens History
Given a new install
When the parent taps Today
Then History opens on "Today ·" and today's date
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

3. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 359,712">

4. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.1 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,429">

9. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,429">

10. 👁 watched, click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 288,23">

11. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 288,23">

12. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.2 s after click at 288,23">

13. 👁 watched, click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,429">

14. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 160,429">

15. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 160,429">

16. 👁 watched, 3.1 s after click at 160,429<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 160,429">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="tapping Today opens History: the final screen">
