# Notifications · notifications allowed later in the system's settings

✅ **Holds.** After Don't allow, the shade was empty while the sleep ran. Once notifications were allowed in the system's settings and the app was reopened on Home, the shade shows "Asleep" over "1m · since 2:19 AM" for the sleep started at 2:19 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications allowed later in the system's settings
Given a sleep running after notifications were not allowed
When the parent allows them in the system's settings and comes back to the app
Then the shade shows "Asleep" for the running sleep
```

**Test data**

- a fresh US install with baby setup skipped
- a running sleep started at 2:19 AM, with the system's notification question answered Don't allow
- notifications then allowed in the system's settings, reached through Manage in the shade

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 160,429">

5. 👁 watched, click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 288,23">

6. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.2 s after click at 288,23">

7. 👁 watched, click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, click at 159,422<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 159,422">

10. 👁 watched, 1.1 s after click at 159,422<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,422">

11. 👁 watched, click at 234,648<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 234,648">

12. 👁 watched, 1.1 s after click at 234,648<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 234,648">

13. 👁 watched, click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 258,712">

14. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 258,712">

15. 👁 watched, click at 159,143<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 159,143">

16. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,143">

17. 👁 watched, click at 281,116<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 281,116">

18. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 281,116">

19. 👁 watched, click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 53,712">

20. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 53,712">

21. 👁 watched, click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 53,712">

22. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.2 s after click at 53,712">

23. 👁 watched, click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 258,712">

24. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 258,712">

25. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 258,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="notifications allowed later in the system's settings: the final screen">
