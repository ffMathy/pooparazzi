# ForecastNotifications · a kind turned off in the system's settings

✅ **Holds.** Before the change, the shade showed "Next feed in 3h 05m" over "Around 9:50 PM". After turning off Next feed on its system notification page and logging another feed with Just the time, the shade showed "No notifications", so no "Next feed" notification. Settings › Notifications › What comes next now reads Next feed "Off", Next poop "On", Next sleep and wake-up "On".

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
- feeds at 8:00 AM and 11:00 AM four days ago
- feeds at 8:00 AM, 11:00 AM and 2:00 PM three days ago and two days ago
- a feed logged now, whose Next feed notification was in the shade
- notifications allowed for the app in the system's settings
- a second feed logged with Just the time after Next feed was turned off

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 4d 11:00; feed 3d 0…” at 620,490">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 258,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 258,712">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 53,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,712">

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

12. 👁 watched, click at 53,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 53,712">

13. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 53,712">

14. 👁 watched, 2.1 s after click at 53,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 53,712">

15. after: click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,712">

16. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 102,390">

17. 👁 watched, 2.1 s after click at 102,390<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 102,390">

18. 👁 watched, click at 289,27<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 289,27">

19. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 289,27">

20. 👁 watched, scroll down at 160,500<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, scroll down at 160,500">

21. 👁 watched, 0.8 s after scroll down at 160,500<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.8 s after scroll down at 160,500">

22. 👁 watched, click at 159,192<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 159,192">

23. 👁 watched, 0.8 s after click at 159,192<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.8 s after click at 159,192">

24. 👁 watched, click at 281,116<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 281,116">

25. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 281,116">

26. 👁 watched, click at 258,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 258,712">

27. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 258,712">

28. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.1 s after click at 258,712">

29. 👁 watched, click at 53,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 53,712">

30. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 53,712">

31. 👁 watched, click at 53,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 53,712">

32. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 53,712">

33. 👁 watched, click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 258,712">

34. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 258,712">

35. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 258,712">

36. 👁 watched, click at 53,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 53,712">

37. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 53,712">

38. 👁 watched, click at 159,283<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 159,283">

39. 👁 watched, 1.1 s after click at 159,283<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 159,283">

40. 👁 watched, click at 281,138<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 281,138">

41. 👁 watched, 1.1 s after click at 281,138<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 281,138">

42. 👁 watched, click at 53,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 53,712">

43. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 53,712">

44. 👁 watched, click at 26,27<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 26,27">

45. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.2 s after click at 26,27">

46. 👁 watched, click at 85,552<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 85,552">

47. 👁 watched, 1.1 s after click at 85,552<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 85,552">

48. 👁 watched, click at 159,641<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 159,641">

49. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 159,641">

50. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after click at 159,641">

51. 👁 watched, click at 258,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 258,712">

52. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.1 s after click at 258,712">

53. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 258,712">

54. 👁 watched, click at 53,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 53,712">

55. 👁 watched, 0.8 s after click at 53,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.8 s after click at 53,712">

56. 👁 watched, click at 289,27<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 289,27">

57. 👁 watched, 0.8 s after click at 289,27<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.8 s after click at 289,27">

58. 👁 watched, scroll down at 160,500<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, scroll down at 160,500">

59. 👁 watched, 0.8 s after scroll down at 160,500<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.8 s after scroll down at 160,500">

60. 👁 watched, 1.5 s after scroll down at 160,500<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.5 s after scroll down at 160,500">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="a kind turned off in the system's settings: the final screen">
