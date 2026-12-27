# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** Given: with a sleep since 11:59 PM (Main read "Asleep 5m" at 12:04), Logged read "Food at 12:04 AM" over "Woke up too". After opening Time from it, tapping −5m twice ("Feed · −10m", 11:54 PM) and Done, Logged read "Food at 11:54 PM" and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 7m" at 12:06, the clock minutes since the unchanged 11:59 PM start, and the sleep edge button reads "Woke up".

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

- a fresh watch (New watch) with no earlier logs
- a sleep started at 12:04 AM, its start moved back 5 minutes to 11:59 PM with the crown in Time
- a food feed logged at 12:04 AM during that sleep, then moved to 11:54 PM

**Steps** (71)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: drag from 900,712 to 560,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: drag from 900,712 to 560,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,494<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,494">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 950,712">

7. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 950,712">

8. 👁 watched, click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 840,712">

9. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 840,712">

10. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 840,712">

11. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 840,712">

12. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.1 s after click at 840,712">

13. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 840,712">

14. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 840,712">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 840,712">

17. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 840,712">

18. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 840,712">

19. 👁 watched, click at 240,191<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 240,191">

20. after: click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 950,712">

21. after: scroll up at 227,400<br>
   <img src="step-21.png" width="512" alt="step 21: after: scroll up at 227,400">

22. after: click at 227,508<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,508">

23. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,271">

24. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,271">

25. 👁 watched, 1.6 s after click at 227,271<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 227,271">

26. after: click at 227,271<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 227,271">

27. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,484">

28. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,484">

29. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,484">

30. after: click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 227,484">

31. after: click at 572,712<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 572,712">

32. after: click at 227,494<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,494">

33. after: wait 6 s<br>
   <img src="step-33.png" width="512" alt="step 33: after: wait 6 s">

34. after: click at 240,191<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 240,191">

35. after: scroll up at 227,400<br>
   <img src="step-35.png" width="512" alt="step 35: after: scroll up at 227,400">

36. after: click at 227,508<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 227,508">

37. after: click at 227,271<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 227,271">

38. after: click at 840,712<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 840,712">

39. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 227,484">

40. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 227,484">

41. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 227,484">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. 👁 watched, click at 250,336<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 250,336">

46. 👁 watched, 0.6 s after click at 250,336<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 250,336">

47. 👁 watched, 1.1 s after click at 250,336<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 250,336">

48. 👁 watched, click at 950,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 950,712">

49. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 950,712">

50. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 950,712">

51. 👁 watched, click at 155,324<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 155,324">

52. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.6 s after click at 155,324">

53. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 155,324">

54. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.6 s after click at 155,324">

55. after: click at 227,484<br>
   <img src="step-55.png" width="512" alt="step 55: after: click at 227,484">

56. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 0.6 s after click at 155,324">

57. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 1.1 s after click at 155,324">

58. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 1.6 s after click at 155,324">

59. after: click at 155,324<br>
   <img src="step-59.png" width="512" alt="step 59: after: click at 155,324">

60. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 0.6 s after click at 227,508">

61. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 1.1 s after click at 227,508">

62. 👁 watched, click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, click at 840,712">

63. after: click at 227,508<br>
   <img src="step-63.png" width="512" alt="step 63: after: click at 227,508">

64. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 1.1 s after click at 840,712">

65. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 2.1 s after click at 840,712">

66. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 3.1 s after click at 840,712">

67. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 4.1 s after click at 840,712">

68. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 5.1 s after click at 840,712">

69. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 6.1 s after click at 840,712">

70. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 7.1 s after click at 840,712">

71. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
