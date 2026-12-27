# ForecastNotifications · the next feed in a notification

✅ **Holds.** With notifications allowed and a feed logged with Just the time at 2:46 AM, the shade shows "Next feed in 3h 05m" over "Around 5:45 AM" (3 hours from now, rounded to 5 minutes). After dragging it sideways to clear it, the notification is still in the shade, unchanged, on every screen watched for about 3 seconds and on the screen now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed in a notification
Given notifications allowed, feeds at 8:00 AM and 11:00 AM four days ago and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
And a feed logged now with Just the time
Then the shade shows "Next feed in 3h 05m" over "Around" the time 3 hours from now rounded to 5 minutes, and it cannot be swiped away
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- feeds four days ago (Wed 23 Dec) at 8:00 AM and 11:00 AM
- feeds three days ago (Thu 24 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- feeds two days ago (Fri 25 Dec) at 8:00 AM, 11:00 AM and 2:00 PM
- notifications allowed for the app in the system's notification settings
- a feed logged now (Sun 27 Dec, 2:46 AM) with Just the time

**Steps** (50)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 640,490">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, wait 1.5 s">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: wait 2 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 2 s">

8. after: click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 258,712">

9. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 1 s">

10. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after wait 1 s">

11. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after wait 1 s">

12. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after wait 1 s">

13. 👁 watched, click at 159,143<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,143">

14. after: wait 1 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1 s">

15. after: click at 281,116<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 281,116">

16. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 258,712">

17. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 258,712">

18. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 258,712">

19. 👁 watched, 4.1 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 4.1 s after click at 258,712">

20. 👁 watched, click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 53,712">

21. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 53,712">

22. 👁 watched, click at 53,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 53,712">

23. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 53,712">

24. 👁 watched, click at 258,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 258,712">

25. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 258,712">

26. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 258,712">

27. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 3.1 s after click at 258,712">

28. 👁 watched, click at 359,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 359,712">

29. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.2 s after click at 359,712">

30. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.2 s after click at 359,712">

31. 👁 watched, click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 258,712">

32. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 258,712">

33. 👁 watched, click at 159,143<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 159,143">

34. after: click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 258,712">

35. 👁 watched, 0.6 s after click at 281,116<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 281,116">

36. 👁 watched, click at 53,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 53,712">

37. 👁 watched, 0.6 s after click at 53,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 53,712">

38. 👁 watched, click at 53,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 53,712">

39. 👁 watched, 0.7 s after click at 53,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.7 s after click at 53,712">

40. 👁 watched, click at 85,553<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 85,553">

41. after: click at 281,116<br>
   <img src="step-41.png" width="512" alt="step 41: after: click at 281,116">

42. 👁 watched, 0.6 s after click at 159,642<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 159,642">

43. 👁 watched, 1.1 s after click at 159,642<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 159,642">

44. 👁 watched, click at 258,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 258,712">

45. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 258,712">

46. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 2.1 s after click at 258,712">

47. 👁 watched, drag from 80,114 to 300,114<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, drag from 80,114 to 300,114">

48. 👁 watched, 1.1 s after drag from 80,114 to 300,114<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after drag from 80,114 to 300,114">

49. 👁 watched, 2.1 s after drag from 80,114 to 300,114<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after drag from 80,114 to 300,114">

50. 👁 watched, 3.1 s after drag from 80,114 to 300,114<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 3.1 s after drag from 80,114 to 300,114">

**The screen it ended on**, after: click at 159,642

<img src="final.png" width="512" alt="the next feed in a notification: the final screen">
