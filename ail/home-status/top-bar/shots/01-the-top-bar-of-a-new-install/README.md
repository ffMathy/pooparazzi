# TopBar · the top bar of a new install

✅ **Holds.** On a new install with its first run skipped without a name, the top bar reads "Baby" with the History, Statistics and Settings buttons (all three spoken as buttons), and the watch icon under the name is spoken "Synced with watch · 10:24 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar of a new install
Given a new install, its first run skipped without a name, on a phone with its watch
Then the top bar reads "Baby" with the buttons History, Statistics and Settings
And the watch icon is spoken "Synced with watch ·" and a time, once the watch has answered
```

**Test data**

- a new US install with no logs, its first run skipped without a baby name

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,497">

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

10. 👁 watched, 3.1 s after click at 160,429<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,429">

11. 👁 watched, 4.1 s after click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 160,429">

12. 👁 watched, 5.1 s after click at 160,429<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 160,429">

13. 👁 watched, click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 288,23">

14. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.2 s after click at 288,23">

15. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.2 s after click at 288,23">

16. 👁 watched, 3.1 s after click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 288,23">

17. 👁 watched, 4.1 s after click at 288,23<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 4.1 s after click at 288,23">

18. 👁 watched, 5.1 s after click at 288,23<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 5.1 s after click at 288,23">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
