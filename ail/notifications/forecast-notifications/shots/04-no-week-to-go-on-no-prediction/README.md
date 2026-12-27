# ForecastNotifications · no week to go on, no prediction

✅ **Holds.** On a new install with notifications allowed (the system switch reads On) and a feed logged now with Just the time, the opened shade says "No notifications" and lists none; it stayed so over the 3 seconds watched.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no week to go on, no prediction
Given notifications allowed, and a feed logged now on a new install
Then the shade shows no notification
```

**Test data**

- a new US install with the baby step and the tour skipped, and no week of logs
- Allow notifications turned on in the system's settings for the app
- a feed logged with Just the time at 2:51 AM, before notifications were allowed
- a feed logged with Just the time at 2:52 AM, with notifications allowed

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,498">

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

8. 👁 watched, click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 85,553">

9. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 85,553">

10. 👁 watched, click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,641">

11. 👁 watched, 1.2 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 159,641">

12. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,641">

13. 👁 watched, click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 258,712">

14. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 258,712">

15. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 258,712">

16. 👁 watched, click at 159,143<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,143">

17. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 159,143">

18. 👁 watched, click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 281,116">

19. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 281,116">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 53,712">

22. 👁 watched, click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 53,712">

23. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 53,712">

24. 👁 watched, click at 85,553<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 85,553">

25. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 85,553">

26. 👁 watched, click at 159,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 159,641">

27. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 159,641">

28. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 159,641">

29. 👁 watched, click at 258,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 258,712">

30. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 258,712">

31. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.1 s after click at 258,712">

32. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 258,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="no week to go on, no prediction: the final screen">
