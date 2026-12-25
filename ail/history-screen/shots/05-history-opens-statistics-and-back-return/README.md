# HistoryScreen · History opens Statistics, and Back returns

✅ **Holds.** On a new install, tapping Statistics on History opened the Statistics screen (title "Statistics", empty text). The first Back returned to History, and the second Back returned to Home, which now shows "Last fed", "No feeds yet", the Today counts and the Feed, Diaper and Start sleep buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: History opens Statistics, and Back returns
Given a new install, on History
When the parent taps Statistics, then Back, then Back
Then Statistics opens, Back returns to History, and Back again to Home
```

**Test data**

- a new install (New: US) with nothing logged, onboarding and welcome tour skipped

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.1 s after click at 358,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 358,712">

4. 👁 watched, 6.1 s after click at 358,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 358,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 288,23">

10. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 288,23">

11. 👁 watched, click at 204,27<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 204,27">

12. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 204,27">

13. 👁 watched, click at 264,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 264,27">

14. 👁 watched, 1.1 s after click at 264,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 264,27">

15. 👁 watched, click at 26,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 26,27">

16. 👁 watched, 1.1 s after click at 26,27<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 26,27">

17. 👁 watched, click at 26,27<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 26,27">

18. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.2 s after click at 26,27">

19. 👁 watched, 2.2 s after click at 26,27<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.2 s after click at 26,27">

**The screen it ended on**, after: click at 358,712

<img src="final.png" width="512" alt="History opens Statistics, and Back returns: the final screen">
