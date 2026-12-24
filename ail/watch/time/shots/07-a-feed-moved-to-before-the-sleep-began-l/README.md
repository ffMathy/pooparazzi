# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 5:29 PM" (10 minutes before the 5:39 PM log) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 6m" at 5:40, which is the time since the sleep's 5:34 PM start (the clock minute turned from 5:39 while Logged was closing), and the sleep edge button reads "Woke up", so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 5:39 PM, its start moved to 5:34 PM with −5m, so it was 5 minutes old
- a food feed logged at 5:39 PM during that sleep (Logged read "Woke up too"), then moved to 5:29 PM

**Steps** (78)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 952,712">

5. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 952,712">

6. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 952,712">

7. 👁 watched, 2.1 s after click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 952,712">

8. 👁 watched, 2.6 s after click at 952,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 952,712">

9. 👁 watched, click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 952,712">

10. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 952,712">

11. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 952,712">

12. 👁 watched, click at 155,324<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 155,324">

13. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 155,324">

14. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 155,324">

15. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 155,324">

16. after: click at 952,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 952,712">

17. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 227,508">

18. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 227,508">

19. 👁 watched, click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 952,712">

20. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 952,712">

21. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 952,712">

22. 👁 watched, click at 952,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 952,712">

23. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 952,712">

24. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 952,712">

25. 👁 watched, click at 952,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 952,712">

26. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 952,712">

27. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 952,712">

28. 👁 watched, click at 952,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, click at 952,712">

29. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 952,712">

30. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 952,712">

31. 👁 watched, click at 952,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 952,712">

32. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 952,712">

33. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 952,712">

34. 👁 watched, click at 952,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 952,712">

35. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 952,712">

36. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 952,712">

37. 👁 watched, click at 227,271<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, click at 227,271">

38. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 227,271">

39. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 1.1 s after click at 227,271">

40. 👁 watched, click at 227,484<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 227,484">

41. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 227,484">

42. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 1.1 s after click at 227,484">

43. 👁 watched, click at 952,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, click at 952,712">

44. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 0.6 s after click at 952,712">

45. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.1 s after click at 952,712">

46. 👁 watched, click at 227,360<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 227,360">

47. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 227,360">

48. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 227,360">

49. 👁 watched, click at 155,324<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, click at 155,324">

50. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 155,324">

51. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 155,324">

52. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 155,324">

53. after: click at 227,508<br>
   <img src="step-53.png" width="512" alt="step 53: after: click at 227,508">

54. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 155,324">

55. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 155,324">

56. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.6 s after click at 155,324">

57. after: click at 155,324<br>
   <img src="step-57.png" width="512" alt="step 57: after: click at 155,324">

58. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.6 s after click at 227,508">

59. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.1 s after click at 227,508">

60. 👁 watched, click at 952,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 952,712">

61. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 952,712">

62. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 952,712">

63. 👁 watched, click at 952,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 952,712">

64. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.6 s after click at 952,712">

65. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 1.1 s after click at 952,712">

66. 👁 watched, click at 952,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 952,712">

67. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 952,712">

68. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 952,712">

69. 👁 watched, click at 952,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, click at 952,712">

70. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 0.6 s after click at 952,712">

71. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 1.1 s after click at 952,712">

72. 👁 watched, click at 952,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, click at 952,712">

73. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 0.6 s after click at 952,712">

74. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 1.1 s after click at 952,712">

75. 👁 watched, click at 952,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, click at 952,712">

76. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 0.6 s after click at 952,712">

77. 👁 watched, 1.1 s after click at 952,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 1.1 s after click at 952,712">

78. 👁 watched, 1.6 s after click at 952,712<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.6 s after click at 952,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
