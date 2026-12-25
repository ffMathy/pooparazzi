# ForecastNotifications · the next feed soon

✅ **Holds.** The shade shows one notification reading "Next feed soon" over "Around 12:50 PM", a clock time, with the Given's feeds logged and the last feed 2h 58m before the app was set up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed soon
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then the shade shows "Next feed soon" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds at 8:00 AM and 11:00 AM four days ago (Mon 21 Dec)
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago (Tue 22 Dec) and two days ago (Wed 23 Dec)
- a feed 2 hours 58 minutes ago (Fri 25 Dec, about 9:50 AM)
- notifications allowed in the system's settings for the app

**Steps** (37)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,496">

3. after: click at 956,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,497">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 258,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 258,712">

7. after: click at 53,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 53,712">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

9. after: scroll down at 160,500<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 160,500">

10. after: click at 159,185<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,185">

11. after: click at 281,116<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 281,116">

12. after: click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 53,712">

13. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 258,712">

14. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 258,712">

15. 👁 watched, click at 53,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 53,712">

16. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 53,712">

17. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 53,712">

18. 👁 watched, click at 159,185<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 159,185">

19. 👁 watched, 1.1 s after click at 159,185<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 159,185">

20. 👁 watched, click at 160,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 160,712">

21. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 160,712">

22. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.1 s after click at 160,712">

23. 👁 watched, click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 258,712">

24. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 258,712">

25. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.1 s after click at 258,712">

26. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 258,712">

27. 👁 watched, click at 160,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 160,712">

28. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 160,712">

29. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 160,712">

30. after: click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 258,712">

31. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 102,390">

32. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 102,390">

33. 👁 watched, click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 258,712">

34. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 258,712">

35. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 258,712">

36. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 3.1 s after click at 258,712">

37. 👁 watched, 4.1 s after click at 258,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 4.1 s after click at 258,712">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="the next feed soon: the final screen">
