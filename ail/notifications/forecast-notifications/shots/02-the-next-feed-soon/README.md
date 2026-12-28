# ForecastNotifications · the next feed soon

✅ **Holds.** With the app closed and notifications allowed, the shade at 10:33 PM shows a notification reading "Next feed soon" over "Around 10:35 PM", a clock time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the next feed soon
Given the same feeds four, three and two days ago, and a feed 2 hours 58 minutes ago
Then the shade shows "Next feed soon" over "Around" a clock time
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- Feeds four days ago at 8:00 AM and 11:00 AM
- Feeds three days ago at 8:00 AM, 11:00 AM and 2:00 PM
- Feeds two days ago at 8:00 AM, 11:00 AM and 2:00 PM
- A feed 2 hours 58 minutes before the new install at 10:32 PM
- Notifications allowed in the system's settings for the app

**Steps** (42)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,451">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 257,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 257,712">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 257,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 257,712">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 102,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 102,390">

11. after: click at 289,27<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 289,27">

12. after: scroll down at 160,500<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 160,500">

13. after: click at 159,191<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,191">

14. after: click at 281,116<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 281,116">

15. after: click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,712">

16. after: click at 257,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 257,712">

17. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after wait 1 s">

18. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.1 s after wait 1 s">

19. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after wait 1 s">

20. 👁 watched, 4.1 s after wait 1 s<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after wait 1 s">

21. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 5.1 s after wait 1 s">

22. 👁 watched, 6.1 s after wait 1 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 6.1 s after wait 1 s">

23. 👁 watched, 7.1 s after wait 1 s<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 7.1 s after wait 1 s">

24. 👁 watched, click at 160,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 160,712">

25. after: wait 1 s<br>
   <img src="step-25.png" width="512" alt="step 25: after: wait 1 s">

26. 👁 watched, 1.1 s after click at 257,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 257,712">

27. 👁 watched, 2.1 s after click at 257,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 257,712">

28. 👁 watched, click at 357,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 357,712">

29. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.2 s after click at 357,712">

30. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 6.2 s after click at 357,712">

31. 👁 watched, click at 289,27<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 289,27">

32. after: click at 257,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 257,712">

33. after: scroll down at 160,500<br>
   <img src="step-33.png" width="512" alt="step 33: after: scroll down at 160,500">

34. after: click at 159,208<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 159,208">

35. after: click at 281,116<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 281,116">

36. after: click at 53,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 53,712">

37. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 160,712">

38. 👁 watched, 2.1 s after click at 160,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 2.1 s after click at 160,712">

39. 👁 watched, click at 257,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 257,712">

40. 👁 watched, 1.1 s after click at 257,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 257,712">

41. 👁 watched, 2.1 s after click at 257,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after click at 257,712">

42. 👁 watched, 3.1 s after click at 257,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 3.1 s after click at 257,712">

**The screen it ended on**, after: click at 160,712

<img src="final.png" width="512" alt="the next feed soon: the final screen">
