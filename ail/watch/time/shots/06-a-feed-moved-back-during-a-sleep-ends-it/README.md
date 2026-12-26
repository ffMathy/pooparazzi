# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 11:25 AM" (10 minutes before the logged 11:35 AM) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep" and the screen reader list gives its state as "Awake since 11:25 AM", the moved time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved back during a sleep ends it at the moved time
Given a sleep that started 20 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done, and Logged closes
Then Logged read "Food at" the time 10 minutes ago over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the moved time
```

**Test data**

- a sleep started on the watch at 11:35 AM, its start moved back 20 minutes to 11:15 AM
- a food feed logged at 11:35 AM during that sleep, moved back 10 minutes to 11:25 AM

**Steps** (70)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 1.1 s after wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after wait 1 s">

11. 👁 watched, 2.1 s after wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 1 s">

12. 👁 watched, 3.1 s after wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after wait 1 s">

13. 👁 watched, click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 950,712">

14. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 950,712">

15. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 950,712">

16. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 950,712">

17. 👁 watched, click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 950,712">

18. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 950,712">

19. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 950,712">

20. 👁 watched, click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 950,712">

21. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 950,712">

22. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 950,712">

23. 👁 watched, click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 950,712">

24. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 950,712">

25. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 950,712">

26. 👁 watched, click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 950,712">

27. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 950,712">

28. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 950,712">

29. 👁 watched, click at 227,271<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,271">

30. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,271">

31. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,271">

32. 👁 watched, click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, click at 227,484">

33. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,484">

34. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,484">

35. 👁 watched, click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 950,712">

36. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.6 s after click at 950,712">

37. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.1 s after click at 950,712">

38. 👁 watched, click at 227,360<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, click at 227,360">

39. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 227,360">

40. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 227,360">

41. 👁 watched, click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 155,324">

42. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 155,324">

43. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 155,324">

44. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 155,324">

45. after: wait 1 s<br>
   <img src="step-45.png" width="512" alt="step 45: after: wait 1 s">

46. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 155,324">

47. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 155,324">

48. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.6 s after click at 155,324">

49. after: click at 155,324<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 155,324">

50. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,508">

51. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,508">

52. 👁 watched, click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 950,712">

53. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 0.6 s after click at 950,712">

54. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 950,712">

55. 👁 watched, click at 950,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, click at 950,712">

56. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 950,712">

57. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 950,712">

58. 👁 watched, click at 950,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, click at 950,712">

59. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.6 s after click at 950,712">

60. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.1 s after click at 950,712">

61. 👁 watched, click at 950,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 950,712">

62. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.6 s after click at 950,712">

63. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.1 s after click at 950,712">

64. 👁 watched, click at 950,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 950,712">

65. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 950,712">

66. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 950,712">

67. 👁 watched, click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 950,712">

68. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 950,712">

69. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 950,712">

70. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.6 s after click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
