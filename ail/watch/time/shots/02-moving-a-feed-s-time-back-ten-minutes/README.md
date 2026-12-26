# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After −5m twice, Time read "Feed · −10m" over 6:54 PM with the clock at 7:04, spoken "Feed, 6:54 PM, 10 minutes earlier". After Done, Logged was back reading "Food at 6:54 PM". Once Logged closed, Main's Feed row reads "11m" with the clock at 7:05 (spoken "Last feed, food, 11 minutes ago, at 6:54 PM"), which is the clock minutes since the moved time after the minute turned.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: moving a feed's time back ten minutes
Given Time for a food feed logged just now
When the parent taps −5m twice and Done
Then Time read "Feed · −10m" over the time 10 minutes ago, spoken "Feed," that time ", 10 minutes earlier"
And Logged is back reading "Food at" the time 10 minutes ago
And once Logged has closed, the Feed row reads the clock minutes since the moved time ("10m" right then, "11m" once the minute turns)
```

**Test data**

- a new watch with no earlier logs (New watch)
- a food feed logged on the watch at 7:04 PM, moved back to 6:54 PM

**Steps** (71)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 155,324<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 155,324">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 0.8 s after click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.8 s after click at 227,508">

5. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,508">

6. 👁 watched, 2.3 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.3 s after click at 227,508">

7. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 227,508">

8. 👁 watched, 3.8 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.8 s after click at 227,508">

9. 👁 watched, 4.6 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 4.6 s after click at 227,508">

10. 👁 watched, 5.3 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.3 s after click at 227,508">

11. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 6.1 s after click at 227,508">

12. 👁 watched, 6.8 s after click at 227,508<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 6.8 s after click at 227,508">

13. 👁 watched, 7.6 s after click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 7.6 s after click at 227,508">

14. 👁 watched, 8.3 s after click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 8.3 s after click at 227,508">

15. 👁 watched, click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 840,712">

16. 👁 watched, 0.8 s after click at 840,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.8 s after click at 840,712">

17. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 840,712">

18. 👁 watched, 2.3 s after click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.3 s after click at 840,712">

19. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.1 s after click at 840,712">

20. 👁 watched, 3.8 s after click at 840,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.8 s after click at 840,712">

21. 👁 watched, 4.6 s after click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 4.6 s after click at 840,712">

22. 👁 watched, 5.3 s after click at 840,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 5.3 s after click at 840,712">

23. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 6.1 s after click at 840,712">

24. 👁 watched, 6.8 s after click at 840,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 6.8 s after click at 840,712">

25. 👁 watched, 7.6 s after click at 840,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 7.6 s after click at 840,712">

26. 👁 watched, 8.3 s after click at 840,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 8.3 s after click at 840,712">

27. 👁 watched, click at 572,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 572,712">

28. after: click at 227,508<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 227,508">

29. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 227,271">

30. 👁 watched, 1.1 s after click at 227,271<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 227,271">

31. 👁 watched, click at 840,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 840,712">

32. after: click at 227,271<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 227,271">

33. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 0.6 s after click at 227,484">

34. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.1 s after click at 227,484">

35. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 1.6 s after click at 227,484">

36. 👁 watched, click at 950,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, click at 950,712">

37. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 0.6 s after click at 950,712">

38. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 1.1 s after click at 950,712">

39. 👁 watched, click at 250,382<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 250,382">

40. 👁 watched, 0.6 s after click at 250,382<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 250,382">

41. 👁 watched, 1.1 s after click at 250,382<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.1 s after click at 250,382">

42. 👁 watched, click at 950,712<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, click at 950,712">

43. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 950,712">

44. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 950,712">

45. 👁 watched, click at 950,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 950,712">

46. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 0.6 s after click at 950,712">

47. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 1.1 s after click at 950,712">

48. 👁 watched, click at 227,508<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, click at 227,508">

49. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 0.6 s after click at 227,508">

50. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 1.1 s after click at 227,508">

51. 👁 watched, click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, click at 840,712">

52. 👁 watched, 0.9 s after click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 0.9 s after click at 840,712">

53. 👁 watched, 1.7 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.7 s after click at 840,712">

54. 👁 watched, 2.5 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.5 s after click at 840,712">

55. 👁 watched, 3.3 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.3 s after click at 840,712">

56. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 4.1 s after click at 840,712">

57. 👁 watched, 4.9 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 4.9 s after click at 840,712">

58. 👁 watched, 5.7 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 5.7 s after click at 840,712">

59. 👁 watched, 6.5 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 6.5 s after click at 840,712">

60. 👁 watched, 7.3 s after click at 840,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 7.3 s after click at 840,712">

61. 👁 watched, click at 840,712<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, click at 840,712">

62. 👁 watched, 0.9 s after click at 840,712<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 0.9 s after click at 840,712">

63. 👁 watched, 1.7 s after click at 840,712<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 1.7 s after click at 840,712">

64. 👁 watched, 2.5 s after click at 840,712<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 2.5 s after click at 840,712">

65. 👁 watched, 3.3 s after click at 840,712<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 3.3 s after click at 840,712">

66. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 4.1 s after click at 840,712">

67. 👁 watched, 4.9 s after click at 840,712<br>
   <img src="step-67.png" width="512" alt="step 67: 👁 watched, 4.9 s after click at 840,712">

68. 👁 watched, 5.7 s after click at 840,712<br>
   <img src="step-68.png" width="512" alt="step 68: 👁 watched, 5.7 s after click at 840,712">

69. 👁 watched, 6.5 s after click at 840,712<br>
   <img src="step-69.png" width="512" alt="step 69: 👁 watched, 6.5 s after click at 840,712">

70. 👁 watched, 7.3 s after click at 840,712<br>
   <img src="step-70.png" width="512" alt="step 70: 👁 watched, 7.3 s after click at 840,712">

71. 👁 watched, 8.1 s after click at 840,712<br>
   <img src="step-71.png" width="512" alt="step 71: 👁 watched, 8.1 s after click at 840,712">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
