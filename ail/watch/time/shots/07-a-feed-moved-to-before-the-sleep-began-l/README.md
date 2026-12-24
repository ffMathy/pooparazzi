# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** With a sleep running since 10:41 PM and food logged at 10:46 PM (Logged read "Woke up too"), tapping −5m twice and Done in Time brought Logged back reading "Food at 10:36 PM", with "Woke up too" gone. After Logged closed, Main's title reads "Asleep 5m" (since 10:41 PM, clock 10:46) and the sleep edge button reads "Woke up"; the Feed row reads 10m.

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

- typed “sleep 5m to now”
- a running sleep, loaded on the phone with "sleep 5m to now" and its start moved to 10:41 PM on the watch, 5 minutes before the feed
- a food feed logged on the watch at 10:46 PM, moved back to 10:36 PM
- the preview's clock set to 0.85 s a step, so Logged stayed open long enough to act on

**Steps** (77)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 950,712">

7. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 950,712">

8. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 950,712">

9. 👁 watched, drag from 900,712 to 500,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, drag from 900,712 to 500,712">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 912,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 912,712">

12. after: click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 840,712">

13. after: click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 840,712">

14. 👁 watched, 0.6 s after click at 245,191<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 245,191">

15. 👁 watched, 1.1 s after click at 245,191<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 245,191">

16. 👁 watched, 1.6 s after click at 245,191<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 245,191">

17. 👁 watched, click at 155,324<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 155,324">

18. after: click at 245,191<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 245,191">

19. after: scroll down at 227,400<br>
   <img src="step-19.png" width="512" alt="step 19: after: scroll down at 227,400">

20. after: scroll down at 227,400<br>
   <img src="step-20.png" width="512" alt="step 20: after: scroll down at 227,400">

21. after: click at 227,508<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,508">

22. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,271">

23. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,271">

24. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,271">

25. after: click at 227,271<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,271">

26. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 227,484">

27. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 227,484">

28. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 227,484">

29. after: click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 227,484">

30. after: click at 494,712<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 494,712">

31. after: type “sleep 5m to now” at 630,490<br>
   <img src="step-31.png" width="512" alt="step 31: after: type “sleep 5m to now” at 630,490">

32. after: click at 359,712<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 359,712">

33. after: click at 912,712<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 912,712">

34. after: click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 840,712">

35. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 950,712">

36. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 950,712">

37. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 950,712">

38. 👁 watched, scroll down at 227,400<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, scroll down at 227,400">

39. 👁 watched, 0.6 s after scroll down at 227,400<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after scroll down at 227,400">

40. 👁 watched, 1.1 s after scroll down at 227,400<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after scroll down at 227,400">

41. 👁 watched, click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 227,508">

42. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,508">

43. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,508">

44. 👁 watched, click at 227,271<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,271">

45. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 0.6 s after click at 227,271">

46. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 227,271">

47. 👁 watched, click at 227,484<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 227,484">

48. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 0.6 s after click at 227,484">

49. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.1 s after click at 227,484">

50. 👁 watched, click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, click at 950,712">

51. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 0.6 s after click at 950,712">

52. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.1 s after click at 950,712">

53. 👁 watched, click at 248,360<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 248,360">

54. 👁 watched, 0.6 s after click at 248,360<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 0.6 s after click at 248,360">

55. 👁 watched, 1.1 s after click at 248,360<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 1.1 s after click at 248,360">

56. 👁 watched, click at 155,324<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, click at 155,324">

57. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 0.6 s after click at 155,324">

58. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.1 s after click at 155,324">

59. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.6 s after click at 155,324">

60. after: click at 950,712<br>
   <img src="step-60.png" width="512" alt="step 60: after: click at 950,712">

61. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 0.6 s after click at 155,324">

62. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 1.1 s after click at 155,324">

63. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.6 s after click at 155,324">

64. after: click at 155,324<br>
   <img src="step-64.png" width="512" alt="step 64: after: click at 155,324">

65. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 0.6 s after click at 227,508">

66. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 1.1 s after click at 227,508">

67. 👁 watched, double-click at 950,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, double-click at 950,712">

68. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 0.6 s after double-click at 950,712">

69. 👁 watched, 1.1 s after double-click at 950,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 1.1 s after double-click at 950,712">

70. 👁 watched, 1.6 s after double-click at 950,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 1.6 s after double-click at 950,712">

71. after: click at 227,508<br>
   <img src="step-71.png" width="512" alt="step 71: after: click at 227,508">

72. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-72.png" width="512" alt="step 72: 👁 watched, 0.6 s after double-click at 950,712">

73. 👁 watched, 1.1 s after double-click at 950,712<br>
   <img src="step-73.png" width="512" alt="step 73: 👁 watched, 1.1 s after double-click at 950,712">

74. 👁 watched, double-click at 950,712<br>
   <img src="step-74.png" width="512" alt="step 74: 👁 watched, double-click at 950,712">

75. 👁 watched, 0.6 s after double-click at 950,712<br>
   <img src="step-75.png" width="512" alt="step 75: 👁 watched, 0.6 s after double-click at 950,712">

76. 👁 watched, 1.1 s after double-click at 950,712<br>
   <img src="step-76.png" width="512" alt="step 76: 👁 watched, 1.1 s after double-click at 950,712">

77. 👁 watched, 1.6 s after double-click at 950,712<br>
   <img src="step-77.png" width="512" alt="step 77: 👁 watched, 1.6 s after double-click at 950,712">

**The screen it ended on**, after: double-click at 950,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
