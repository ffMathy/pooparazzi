# ForecastNotifications · a kind turned off in the system's settings

✅ **Holds.** With "Next feed" turned off on the system's notification page and another feed logged afterwards (2:54 AM), the shade showed "No notifications", so no "Next feed". Settings › Notifications › What comes next reads Next feed "Off", Next poop "On", Next sleep and wake-up "On".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a kind turned off in the system's settings
Given the same feeds four, three and two days ago, and a feed logged now, its notification in the shade
When the parent turns off "Next feed" in the system's notification settings, and a few seconds later logs another feed
Then the shade shows no "Next feed" notification
And Settings › Notifications › What comes next reads Next feed "Off", Next poop "On", Next sleep and wake-up "On"
```

**Test data**

- typed “feed 4d 08:00; feed 4d 11:00; feed 3d 0…”
- a new US install with feeds at 8:00 AM and 11:00 AM four days ago, and at 8:00 AM, 11:00 AM and 2:00 PM three and two days ago
- a feed logged now, with notifications allowed, which showed "Next feed in 3h 00m" in the shade
- a second feed logged with Just the time at 2:54 AM, after Next feed was turned off

**Steps** (57)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 621,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 621,496">

3. 👁 watched, 2.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 359,712">

4. 👁 watched, 4.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.2 s after click at 359,712">

5. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 359,712">

6. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 8.1 s after click at 359,712">

7. 👁 watched, click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 258,712">

8. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 258,712">

9. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 258,712">

10. 👁 watched, click at 53,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 53,712">

11. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.2 s after click at 53,712">

12. 👁 watched, click at 289,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 289,27">

13. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 289,27">

14. 👁 watched, scroll down at 160,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, scroll down at 160,500">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. 👁 watched, 1.1 s after click at 159,190<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 159,190">

17. 👁 watched, 2.1 s after click at 159,190<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 159,190">

18. 👁 watched, click at 281,116<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 281,116">

19. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 281,116">

20. 👁 watched, 2.1 s after click at 281,116<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 281,116">

21. 👁 watched, click at 258,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 258,712">

22. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 258,712">

23. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 258,712">

24. 👁 watched, click at 53,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 53,712">

25. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 53,712">

26. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 53,712">

27. 👁 watched, click at 53,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 53,712">

28. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 53,712">

29. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 53,712">

30. 👁 watched, click at 258,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 258,712">

31. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 258,712">

32. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 2.1 s after click at 258,712">

33. 👁 watched, click at 53,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 53,712">

34. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 53,712">

35. 👁 watched, click at 159,281<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 159,281">

36. 👁 watched, 1.1 s after click at 159,281<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 159,281">

37. 👁 watched, 2.1 s after click at 159,281<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 2.1 s after click at 159,281">

38. 👁 watched, click at 281,139<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 281,139">

39. 👁 watched, 1.1 s after click at 281,139<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 281,139">

40. 👁 watched, 2.1 s after click at 281,139<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 2.1 s after click at 281,139">

41. 👁 watched, click at 53,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 53,712">

42. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 53,712">

43. 👁 watched, click at 26,27<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 26,27">

44. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.2 s after click at 26,27">

45. 👁 watched, click at 85,552<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 85,552">

46. 👁 watched, 0.8 s after click at 85,552<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.8 s after click at 85,552">

47. 👁 watched, click at 159,641<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 159,641">

48. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 159,641">

49. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 2.1 s after click at 159,641">

50. 👁 watched, click at 258,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 258,712">

51. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 258,712">

52. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 2.1 s after click at 258,712">

53. 👁 watched, click at 53,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 53,712">

54. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 53,712">

55. 👁 watched, click at 289,27<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 289,27">

56. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 289,27">

57. 👁 watched, scroll down at 160,500<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, scroll down at 160,500">

**The screen it ended on**, after: click at 159,190

<img src="final.png" width="512" alt="a kind turned off in the system's settings: the final screen">
