# WatchTime · a feed moved back during a sleep ends it at the moved time

✅ **Holds.** After −5m twice and Done, Logged read "Food at 9:11 AM" (10 minutes before the feed's 9:21 AM) over "Woke up too". Once Logged closed, Main's sleep edge button reads "Start sleep", and the screen reader gives its state as "Awake since 9:11 AM", the moved time.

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

- a sleep started on the watch at 9:21 AM, its start moved back 20 minutes to 9:01 AM
- a food feed logged at 9:21 AM during that sleep, moved back 10 minutes to 9:11 AM

**Steps** (73)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,494">

4. 👁 watched, 1.1 s after click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,494">

5. 👁 watched, 1.6 s after click at 227,494<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,494">

6. 👁 watched, 2.1 s after click at 227,494<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 227,494">

7. after: click at 227,494<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,494">

8. 👁 watched, 0.6 s after click at 227,191<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,191">

9. 👁 watched, 1.1 s after click at 227,191<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,191">

10. after: click at 227,191<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,191">

11. after: click at 155,324<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 155,324">

12. after: click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 155,324">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 227,508">

16. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 227,508">

17. 👁 watched, click at 227,271<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 227,271">

18. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 227,271">

19. 👁 watched, click at 227,484<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 227,484">

20. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 227,484">

21. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 227,484">

22. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 227,484">

23. after: click at 227,508<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,508">

24. after: click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 840,712">

25. after: click at 572,712<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 572,712">

26. after: click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 840,712">

27. after: click at 227,494<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,494">

28. 👁 watched, 0.6 s after click at 240,382<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 240,382">

29. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 240,382">

30. 👁 watched, click at 240,382<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 240,382">

31. 👁 watched, 0.6 s after click at 240,382<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 240,382">

32. 👁 watched, 1.1 s after click at 240,382<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 240,382">

33. 👁 watched, click at 155,324<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, click at 155,324">

34. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 0.6 s after click at 155,324">

35. 👁 watched, click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 155,324">

36. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 0.7 s after click at 155,324">

37. 👁 watched, click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 155,324">

38. 👁 watched, 0.7 s after click at 155,324<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.7 s after click at 155,324">

39. 👁 watched, click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 227,508">

40. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 227,508">

41. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 227,508">

42. 👁 watched, click at 227,250<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 227,250">

43. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 227,250">

44. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,250">

45. 👁 watched, click at 227,250<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 227,250">

46. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 227,250">

47. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 227,250">

48. 👁 watched, click at 227,271<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,271">

49. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,271">

50. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,271">

51. 👁 watched, click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,484">

52. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 227,484">

53. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,484">

54. 👁 watched, click at 240,360<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 240,360">

55. 👁 watched, 0.6 s after click at 240,360<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 240,360">

56. 👁 watched, 1.1 s after click at 240,360<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 240,360">

57. 👁 watched, click at 240,360<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 240,360">

58. 👁 watched, 0.6 s after click at 240,360<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 240,360">

59. 👁 watched, 1.1 s after click at 240,360<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 240,360">

60. 👁 watched, click at 155,324<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 155,324">

61. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 155,324">

62. 👁 watched, click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 155,324">

63. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 0.6 s after click at 155,324">

64. 👁 watched, click at 227,508<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, click at 227,508">

65. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 227,508">

66. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 227,508">

67. 👁 watched, click at 227,236<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, click at 227,236">

68. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after click at 227,236">

69. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after click at 227,236">

70. 👁 watched, click at 227,236<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 227,236">

71. 👁 watched, 0.6 s after click at 227,236<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.6 s after click at 227,236">

72. 👁 watched, 1.1 s after click at 227,236<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1.1 s after click at 227,236">

73. 👁 watched, 1.6 s after click at 227,236<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.6 s after click at 227,236">

**The screen it ended on**, after: click at 240,382

<img src="final.png" width="512" alt="a feed moved back during a sleep ends it at the moved time: the final screen">
