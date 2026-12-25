# ForecastNotifications · no week to go on, no prediction

✅ **Holds.** On a new install with notifications allowed (Settings showed Next feed, Next poop and Next sleep and wake-up all On) and a feed logged now with Just the time, the shade shows "No notifications", and it stayed so over 4 seconds of watching.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no week to go on, no prediction
Given notifications allowed, and a feed logged now on a new install
Then the shade shows no notification
```

**Test data**

- a new install (US) with no earlier logs, onboarding skipped
- notifications turned on in the system's notification settings
- two feeds logged now with Just the time: one at 6:46 PM before notifications were allowed, one at 6:47 PM after

**Steps** (27)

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

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,23">

10. after: click at 85,553<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 85,553">

11. after: click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,641">

12. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 258,712">

13. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 258,712">

14. 👁 watched, click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 53,712">

15. after: click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 258,712">

16. after: click at 289,27<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 289,27">

17. after: scroll down at 159,500<br>
   <img src="step-17.png" width="512" alt="step 17: after: scroll down at 159,500">

18. after: click at 159,201<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,201">

19. after: click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 281,116">

20. after: click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 53,712">

21. after: wait 1.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1.5 s">

22. after: click at 85,553<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 85,553">

23. after: wait 1.5 s<br>
   <img src="step-23.png" width="512" alt="step 23: after: wait 1.5 s">

24. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 258,712">

25. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 258,712">

26. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 258,712">

27. 👁 watched, 4.1 s after click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 4.1 s after click at 258,712">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="no week to go on, no prediction: the final screen">
