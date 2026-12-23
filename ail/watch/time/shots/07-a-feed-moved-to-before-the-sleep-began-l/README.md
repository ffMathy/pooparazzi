# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 9:03 PM" (10 minutes before the logged 9:13 PM) and "Woke up too" was gone. Once Logged had closed, Main's title reads "Asleep 5m" (since 9:08 PM) and the sleep edge button reads "Woke up".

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

- a running sleep on the watch, its start moved to 9:08 PM, 5 minutes before the feed
- a food feed logged at 9:13 PM during that sleep, then moved to 9:03 PM

**Steps** (82)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: wait 0.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.5 s">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 825,712">

8. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 825,712">

9. 👁 watched, 1.6 s after click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 825,712">

10. 👁 watched, 2.1 s after click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 825,712">

11. 👁 watched, 2.6 s after click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 825,712">

12. 👁 watched, click at 227,250<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 227,250">

13. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 227,250">

14. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 227,250">

15. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 227,250">

16. 👁 watched, click at 245,191<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 245,191">

17. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 245,191">

18. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 245,191">

19. 👁 watched, scroll up at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, scroll up at 227,400">

20. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after scroll up at 227,400">

21. 👁 watched, 1.1 s after scroll up at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after scroll up at 227,400">

22. 👁 watched, wait 0.5 s<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, wait 0.5 s">

23. after: click at 825,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 825,712">

24. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,508">

25. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,508">

26. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,508">

27. 👁 watched, click at 245,191<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 245,191">

28. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 245,191">

29. 👁 watched, scroll down at 227,400<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, scroll down at 227,400">

30. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after scroll down at 227,400">

31. 👁 watched, wait 0.5 s<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, wait 0.5 s">

32. after: click at 227,508<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,508">

33. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,508">

34. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,508">

35. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,508">

36. 👁 watched, wait 1 s<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, wait 1 s">

37. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 5.1 s after wait 1 s">

38. 👁 watched, wait 1 s<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, wait 1 s">

39. 👁 watched, 5.1 s after wait 1 s<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 5.1 s after wait 1 s">

40. 👁 watched, click at 245,191<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, click at 245,191">

41. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 0.6 s after click at 245,191">

42. 👁 watched, scroll up at 227,400<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, scroll up at 227,400">

43. 👁 watched, 0.6 s after scroll up at 227,400<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after scroll up at 227,400">

44. 👁 watched, click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,508">

45. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,508">

46. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,508">

47. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.6 s after click at 227,508">

48. 👁 watched, click at 227,270<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,270">

49. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,270">

50. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,270">

51. 👁 watched, click at 227,484<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 227,484">

52. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 227,484">

53. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 227,484">

54. 👁 watched, click at 227,360<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, click at 227,360">

55. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 227,360">

56. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 227,360">

57. 👁 watched, click at 227,360<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 227,360">

58. 👁 watched, 0.5 s after click at 227,360<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.5 s after click at 227,360">

59. 👁 watched, 0.9 s after click at 227,360<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 0.9 s after click at 227,360">

60. 👁 watched, click at 155,324<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, click at 155,324">

61. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.5 s after click at 155,324">

62. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.9 s after click at 155,324">

63. 👁 watched, click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, click at 155,324">

64. 👁 watched, 0.5 s after click at 155,324<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 0.5 s after click at 155,324">

65. 👁 watched, 0.9 s after click at 155,324<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.9 s after click at 155,324">

66. 👁 watched, click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, click at 227,508">

67. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 0.6 s after click at 227,508">

68. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 1.1 s after click at 227,508">

69. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.6 s after click at 227,508">

70. 👁 watched, click at 227,250<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, click at 227,250">

71. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 0.6 s after click at 227,250">

72. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 1.1 s after click at 227,250">

73. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.6 s after click at 227,250">

74. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, 2.1 s after click at 227,250">

75. 👁 watched, 2.6 s after click at 227,250<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 2.6 s after click at 227,250">

76. 👁 watched, click at 227,250<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, click at 227,250">

77. 👁 watched, 0.6 s after click at 227,250<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 0.6 s after click at 227,250">

78. 👁 watched, 1.1 s after click at 227,250<br>
   <img src="step-78.png" width="512" alt="step 78: 👁 watched, 1.1 s after click at 227,250">

79. 👁 watched, 1.6 s after click at 227,250<br>
   <img src="step-79.png" width="512" alt="step 79: 👁 watched, 1.6 s after click at 227,250">

80. 👁 watched, 2.1 s after click at 227,250<br>
   <img src="step-80.png" width="512" alt="step 80: 👁 watched, 2.1 s after click at 227,250">

81. 👁 watched, 2.6 s after click at 227,250<br>
   <img src="step-81.png" width="512" alt="step 81: 👁 watched, 2.6 s after click at 227,250">

82. 👁 watched, 3.1 s after click at 227,250<br>
   <img src="step-82.png" width="512" alt="step 82: 👁 watched, 3.1 s after click at 227,250">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
