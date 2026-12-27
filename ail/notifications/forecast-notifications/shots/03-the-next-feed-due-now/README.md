# ForecastNotifications · the next feed due now

✅ **Holds.** With the app closed and notifications allowed, the shade shows a notification titled "Feed due now" with "Around 2:40 AM" beneath it, a clock time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed due now
Given the same feeds four, three and two days ago, and a feed 3 hours 10 minutes ago
Then the shade shows "Feed due now" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds four days ago at 8:00 AM and 11:00 AM
- feeds three and two days ago at 8:00 AM, 11:00 AM and 2:00 PM
- a feed 3 hours 10 minutes ago (11:39 PM)
- notifications allowed for the app in the system's settings

**Steps** (31)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,497<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,497">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 630,497">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,712">

8. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,712">

9. 👁 watched, click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 258,712">

10. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 258,712">

11. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 258,712">

12. 👁 watched, click at 159,143<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 159,143">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 281,116">

15. 👁 watched, 2.1 s after click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.1 s after click at 281,116">

16. 👁 watched, click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 160,712">

17. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 160,712">

18. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after click at 160,712">

19. 👁 watched, click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 258,712">

20. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 258,712">

21. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 258,712">

22. 👁 watched, click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,712">

23. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 160,712">

24. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 160,712">

25. after: click at 281,116<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 281,116">

26. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 102,390">

27. 👁 watched, click at 160,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 160,712">

28. after: click at 102,390<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 102,390">

29. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 258,712">

30. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 258,712">

31. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 258,712">

**The screen it ended on**, after: click at 258,712

<img src="final.png" width="512" alt="the next feed due now: the final screen">
