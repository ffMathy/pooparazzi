# WokenByLog · a log that ended the sleep over half an hour ago says nothing

✅ **Holds.** With notifications allowed and a sleep running since 1:51 AM, Food was logged at 2:07 AM (35 minutes back from 2:42 AM). Home then showed the sleep ended at the feed's time (awake since 2:07 AM, 16m sleep), and the shade reads "No notifications", with no "Woke up at" notification.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log that ended the sleep over half an hour ago says nothing
Given notifications allowed, and a sleep started 50 minutes ago
When the parent logs Food nudged 35 minutes back
Then the sleep ends at the feed's time, and the shade shows no notification
```

**Test data**

- typed “sleep 50m to now”
- a sleep started 50 minutes ago (Sun 27 Dec 01:51), still running
- notifications turned on for Pooparazzi in the phone's settings before logging
- a Food feed logged at 2:07 AM, nudged 35 minutes back (−15m, −15m, −5m)

**Steps** (49)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 50m to now” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 50m to now” at 620,490">

3. after: click at 957,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,498">

4. after: type “sleep 50m to now” at 620,490<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 50m to now” at 620,490">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.2 s after click at 359,712">

7. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.2 s after click at 359,712">

8. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.1 s after click at 359,712">

9. 👁 watched, click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 85,553">

10. after: click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 359,712">

11. after: click at 52,348<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 52,348">

12. after: click at 52,348<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 52,348">

13. after: click at 195,348<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 195,348">

14. 👁 watched, 0.7 s after click at 98,576<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.7 s after click at 98,576">

15. 👁 watched, 1.3 s after click at 98,576<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 98,576">

16. 👁 watched, 1.9 s after click at 98,576<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.9 s after click at 98,576">

17. 👁 watched, 2.5 s after click at 98,576<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.5 s after click at 98,576">

18. 👁 watched, click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 258,712">

19. 👁 watched, 0.7 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 258,712">

20. 👁 watched, 1.3 s after click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.3 s after click at 258,712">

21. 👁 watched, 1.9 s after click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.9 s after click at 258,712">

22. 👁 watched, 2.5 s after click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.5 s after click at 258,712">

23. 👁 watched, click at 159,143<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 159,143">

24. after: click at 98,576<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 98,576">

25. after: click at 281,116<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 281,116">

26. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.6 s after click at 359,712">

27. 👁 watched, click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 258,712">

28. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 258,712">

29. 👁 watched, click at 159,143<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 159,143">

30. after: click at 359,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 359,712">

31. after: click at 281,116<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 281,116">

32. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 53,712">

33. 👁 watched, click at 53,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 53,712">

34. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.2 s after click at 53,712">

35. 👁 watched, click at 85,553<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 85,553">

36. after: click at 53,712<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 53,712">

37. after: click at 52,348<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 52,348">

38. after: click at 52,348<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 52,348">

39. after: click at 195,348<br>
   <img src="step-39.png" width="512" alt="step 39: after: click at 195,348">

40. 👁 watched, 0.7 s after click at 98,576<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.7 s after click at 98,576">

41. 👁 watched, 1.3 s after click at 98,576<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.3 s after click at 98,576">

42. 👁 watched, 2 s after click at 98,576<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 2 s after click at 98,576">

43. 👁 watched, 2.5 s after click at 98,576<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 2.5 s after click at 98,576">

44. 👁 watched, click at 258,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 258,712">

45. 👁 watched, 0.7 s after click at 258,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.7 s after click at 258,712">

46. 👁 watched, 1.3 s after click at 258,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.3 s after click at 258,712">

47. 👁 watched, 1.9 s after click at 258,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.9 s after click at 258,712">

48. 👁 watched, 2.5 s after click at 258,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 2.5 s after click at 258,712">

49. 👁 watched, 3.1 s after click at 258,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 3.1 s after click at 258,712">

**The screen it ended on**, after: click at 98,576

<img src="final.png" width="512" alt="a log that ended the sleep over half an hour ago says nothing: the final screen">
