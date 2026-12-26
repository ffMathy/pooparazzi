# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** With a sleep started 5 minutes earlier (7:13 PM, clock 7:18), Logged for the food feed read "Food at 7:18 PM" with "Woke up too". After opening Time, tapping −5m to "Feed · −10m" and Done, Logged read "Food at 7:08 PM" and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 6m" at 7:19, which is the clock minutes since the unchanged 7:13 PM start (the minute had turned since the feed was logged), and the sleep edge button reads "Woke up".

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

- a running sleep, its start moved to 7:13 PM, 5 minutes before the feed was logged
- a food feed logged at 7:18 PM during that sleep, moved back 10 minutes to 7:08 PM

**Steps** (67)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,490<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,490">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,382">

6. after: click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 155,324">

7. after: click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,508">

8. 👁 watched, 0.6 s after wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after wait 0.5 s">

9. 👁 watched, 1.1 s after wait 0.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after wait 0.5 s">

10. 👁 watched, 1.6 s after wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after wait 0.5 s">

11. 👁 watched, 2.1 s after wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after wait 0.5 s">

12. 👁 watched, 2.6 s after wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after wait 0.5 s">

13. 👁 watched, 3.1 s after wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after wait 0.5 s">

14. 👁 watched, 3.6 s after wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.6 s after wait 0.5 s">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 840,712">

17. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 840,712">

18. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 840,712">

19. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.1 s after click at 840,712">

20. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.6 s after click at 840,712">

21. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.1 s after click at 840,712">

22. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.6 s after click at 840,712">

23. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 4.1 s after click at 840,712">

24. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.6 s after click at 840,712">

25. 👁 watched, click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 840,712">

26. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 840,712">

27. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 840,712">

28. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 840,712">

29. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 840,712">

30. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 840,712">

31. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 840,712">

32. 👁 watched, 3.6 s after click at 840,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.6 s after click at 840,712">

33. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 840,712">

34. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.6 s after click at 840,712">

35. 👁 watched, click at 227,191<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, click at 227,191">

36. after: wait 0.5 s<br>
   <img src="step-36.png" width="512" alt="step 36: after: wait 0.5 s">

37. after: scroll down at 227,400<br>
   <img src="step-37.png" width="512" alt="step 37: after: scroll down at 227,400">

38. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 227,508">

39. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 2.1 s after click at 227,508">

40. 👁 watched, wait 10 s<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, wait 10 s">

41. 👁 watched, 2.1 s after wait 10 s<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 2.1 s after wait 10 s">

42. 👁 watched, 4.1 s after wait 10 s<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 4.1 s after wait 10 s">

43. 👁 watched, 6.1 s after wait 10 s<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 6.1 s after wait 10 s">

44. 👁 watched, 8.1 s after wait 10 s<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 8.1 s after wait 10 s">

45. 👁 watched, wait 10 s<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, wait 10 s">

46. 👁 watched, 4.1 s after wait 10 s<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 4.1 s after wait 10 s">

47. 👁 watched, click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, click at 840,712">

48. after: click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: after: click at 227,508">

49. after: click at 227,271<br>
   <img src="step-49.png" width="512" alt="step 49: after: click at 227,271">

50. after: click at 227,484<br>
   <img src="step-50.png" width="512" alt="step 50: after: click at 227,484">

51. after: click at 227,360<br>
   <img src="step-51.png" width="512" alt="step 51: after: click at 227,360">

52. after: click at 155,324<br>
   <img src="step-52.png" width="512" alt="step 52: after: click at 155,324">

53. after: wait 0.5 s<br>
   <img src="step-53.png" width="512" alt="step 53: after: wait 0.5 s">

54. after: wait 0.5 s<br>
   <img src="step-54.png" width="512" alt="step 54: after: wait 0.5 s">

55. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 0.6 s after click at 840,712">

56. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 1.1 s after click at 840,712">

57. 👁 watched, click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, click at 840,712">

58. 👁 watched, 0.7 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 0.7 s after click at 840,712">

59. 👁 watched, 1.3 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 1.3 s after click at 840,712">

60. 👁 watched, 1.9 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 1.9 s after click at 840,712">

61. 👁 watched, 2.5 s after click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.5 s after click at 840,712">

62. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 3.1 s after click at 840,712">

63. 👁 watched, 3.7 s after click at 840,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 3.7 s after click at 840,712">

64. 👁 watched, 4.3 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 4.3 s after click at 840,712">

65. 👁 watched, 4.9 s after click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 4.9 s after click at 840,712">

66. 👁 watched, 5.5 s after click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 5.5 s after click at 840,712">

67. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 6.1 s after click at 840,712">

**The screen it ended on**, after: click at 840,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
