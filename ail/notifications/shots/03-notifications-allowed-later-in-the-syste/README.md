# Notifications · notifications allowed later in the system's settings

❌ **Does not hold.** With a sleep running since 12:18 PM and notifications denied, I turned Allow notifications On in the system's settings and came back to the app with Back. Home read "Asleep", but the shade still said "No notifications" on two separate looks (12:19 and 12:20 PM), and the setting was confirmed still On. The spec says the shade shows "Asleep" for the running sleep, posted at once as the app comes back. "Asleep" appeared only after I also pressed the phone's Home and reopened the app from its icon, as the screen shows now. It then reads "&lt;1m · since 12:18 PM" although the phone's clock says 12:20 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications allowed later in the system's settings
Given a sleep running after notifications were not allowed
When the parent allows them in the system's settings and comes back to the app
Then the shade shows "Asleep" for the running sleep
```

**Test data**

- a new US install, with baby setup and the welcome tour skipped
- a sleep started on Home at 12:18 PM and left running, with the notification question answered Don't allow
- Allow notifications turned On later in the system's App notifications page

**Steps** (60)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 288,23">

10. 👁 watched, click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,641">

11. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 160,641">

12. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 160,641">

13. 👁 watched, click at 159,422<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 159,422">

14. 👁 watched, 1.1 s after click at 159,422<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 159,422">

15. 👁 watched, click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 233,647">

16. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 233,647">

17. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 233,647">

18. 👁 watched, click at 258,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 258,712">

19. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 258,712">

20. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 258,712">

21. 👁 watched, click at 159,143<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 159,143">

22. 👁 watched, 0.6 s after click at 159,143<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 159,143">

23. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 159,143">

24. 👁 watched, click at 281,116<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 281,116">

25. 👁 watched, 0.6 s after click at 281,116<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 0.6 s after click at 281,116">

26. 👁 watched, 1.1 s after click at 281,116<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.1 s after click at 281,116">

27. 👁 watched, click at 53,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 53,712">

28. 👁 watched, 0.6 s after click at 53,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 53,712">

29. 👁 watched, 1.1 s after click at 53,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 53,712">

30. 👁 watched, click at 53,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 53,712">

31. 👁 watched, 0.7 s after click at 53,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.7 s after click at 53,712">

32. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.2 s after click at 53,712">

33. 👁 watched, click at 258,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 258,712">

34. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 258,712">

35. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.1 s after click at 258,712">

36. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.6 s after click at 258,712">

37. 👁 watched, click at 53,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 53,712">

38. 👁 watched, 0.7 s after click at 53,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.7 s after click at 53,712">

39. 👁 watched, 1.2 s after click at 53,712<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.2 s after click at 53,712">

40. 👁 watched, 1.7 s after click at 53,712<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.7 s after click at 53,712">

41. 👁 watched, click at 258,712<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 258,712">

42. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 258,712">

43. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 258,712">

44. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 258,712">

45. 👁 watched, click at 159,143<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 159,143">

46. 👁 watched, 0.6 s after click at 159,143<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 159,143">

47. 👁 watched, 1.1 s after click at 159,143<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 159,143">

48. 👁 watched, click at 160,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 160,712">

49. 👁 watched, 0.6 s after click at 160,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 160,712">

50. 👁 watched, 1.1 s after click at 160,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 160,712">

51. 👁 watched, 1.6 s after click at 160,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.6 s after click at 160,712">

52. after: click at 359,712<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 359,712">

53. 👁 watched, 0.6 s after click at 102,390<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 102,390">

54. 👁 watched, 1.1 s after click at 102,390<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 102,390">

55. 👁 watched, 1.6 s after click at 102,390<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.6 s after click at 102,390">

56. 👁 watched, click at 258,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 258,712">

57. 👁 watched, 0.6 s after click at 258,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 258,712">

58. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 258,712">

59. 👁 watched, 1.6 s after click at 258,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after click at 258,712">

60. 👁 watched, 2.1 s after click at 258,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 2.1 s after click at 258,712">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="notifications allowed later in the system's settings: the final screen">
