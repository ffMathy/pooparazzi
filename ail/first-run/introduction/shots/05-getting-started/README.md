# Introduction · getting started

✅ **Holds.** After tapping "Get started" on the introduction's last page, Home shows: "Baby" with History, Statistics and Settings, "Last fed – No feeds yet", Today's totals, and the Feed, Diaper and Start sleep buttons; the introduction is gone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: getting started
Given the first run's introduction on its last page
When the parent taps "Get started"
Then Home shows
```

**Test data**

- a fresh US install with no logs, Your baby skipped, and the first run's introduction stepped with Next to its last page

**Steps** (27)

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

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,429">

8. 👁 watched, click at 160,605<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,605">

9. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 160,605">

10. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,605">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 160,605">

13. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 160,605">

14. after: click at 160,605<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,605">

15. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 160,605">

16. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 160,605">

17. after: click at 160,605<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,605">

18. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 160,605">

19. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 160,605">

20. after: click at 160,605<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 160,605">

21. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 160,605">

22. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 160,605">

23. after: click at 160,605<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 160,605">

24. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 160,605">

25. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 160,605">

26. 👁 watched, 1.6 s after click at 160,605<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 160,605">

27. 👁 watched, 2.1 s after click at 160,605<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 160,605">

**The screen it ended on**, after: click at 160,605

<img src="final.png" width="512" alt="getting started: the final screen">
