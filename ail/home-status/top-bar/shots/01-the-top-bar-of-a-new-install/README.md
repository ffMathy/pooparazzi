# TopBar · the top bar of a new install

❌ **Does not hold.** The top bar reads "Baby" with the History, Statistics and Settings buttons, as the first Then says. But the watch icon is spoken "Couldn't save · Tap to retry · button", not "Syncing with watch…" as the second Then says. The screen reader list shows the error from the first watched screen (0.7 s after skipping the first run) onward, with nothing logged; a second fresh install showed the same.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar of a new install
Given a new install, its first run skipped without a name
Then the top bar reads "Baby" with the buttons History, Statistics and Settings
And the watch icon is spoken "Syncing with watch…", though no watch was ever paired
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 26,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,26">

6. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 363,712">

7. 👁 watched, 3.1 s after click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 363,712">

8. 👁 watched, 4.6 s after click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.6 s after click at 363,712">

9. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6.1 s after click at 363,712">

10. 👁 watched, 7.6 s after click at 363,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 7.6 s after click at 363,712">

11. 👁 watched, click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 160,429">

12. 👁 watched, 0.6 s after click at 160,429<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 160,429">

13. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,429">

14. 👁 watched, 1.6 s after click at 160,429<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 160,429">

15. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 160,429">

16. 👁 watched, 2.6 s after click at 160,429<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 160,429">

17. 👁 watched, 3.1 s after click at 160,429<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3.1 s after click at 160,429">

18. 👁 watched, 3.6 s after click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.6 s after click at 160,429">

19. 👁 watched, click at 288,22<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 288,22">

20. 👁 watched, 0.7 s after click at 288,22<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.7 s after click at 288,22">

21. 👁 watched, 1.2 s after click at 288,22<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.2 s after click at 288,22">

22. 👁 watched, 1.7 s after click at 288,22<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.7 s after click at 288,22">

23. 👁 watched, 2.3 s after click at 288,22<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.3 s after click at 288,22">

24. 👁 watched, 2.7 s after click at 288,22<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.7 s after click at 288,22">

25. 👁 watched, 3.2 s after click at 288,22<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.2 s after click at 288,22">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
