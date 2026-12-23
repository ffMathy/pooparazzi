# WatchTime · moving a feed's time back ten minutes

✅ **Holds.** After two taps on −5m, Time read "Feed · −10m" over 10:11 PM (the feed was logged at 10:21 PM), spoken "Feed, 10:11 PM, 10 minutes earlier". After Done, Logged was back reading "Food at 10:11 PM". Once Logged had closed, the Feed row counted clock minutes since the moved time: it now reads "13m" at clock 10:24, spoken "Last feed, food, 13 minutes ago, at 10:11 PM". The setup was slowed with the clock's step mode, so the row was read later than "10m" right then. Just after leaving step mode the title clock still showed 10:22 beside "12m"; the two agreed once the minute turned.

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

- a new watch with no earlier feeds or diapers
- a food feed logged at 10:21 PM on the watch, moved back ten minutes to 10:11 PM

**Steps** (65)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 155,324<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 155,324">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,508">

5. 👁 watched, 2.1 s after click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 227,508">

6. 👁 watched, 3.1 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 227,508">

7. 👁 watched, 4.1 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4.1 s after click at 227,508">

8. 👁 watched, 5.1 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 5.1 s after click at 227,508">

9. 👁 watched, 6.1 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6.1 s after click at 227,508">

10. 👁 watched, 7.1 s after click at 227,508<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 7.1 s after click at 227,508">

11. 👁 watched, click at 694,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 694,712">

12. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 694,712">

13. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 694,712">

14. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 694,712">

15. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 694,712">

16. 👁 watched, 5.1 s after click at 694,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 5.1 s after click at 694,712">

17. 👁 watched, 6.1 s after click at 694,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 6.1 s after click at 694,712">

18. 👁 watched, 7.1 s after click at 694,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.1 s after click at 694,712">

19. 👁 watched, click at 572,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 572,712">

20. after: click at 227,508<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 227,508">

21. after: click at 227,271<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 227,271">

22. 👁 watched, 0.6 s after click at 227,483<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.6 s after click at 227,483">

23. 👁 watched, 1.1 s after click at 227,483<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 227,483">

24. 👁 watched, 1.6 s after click at 227,483<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.6 s after click at 227,483">

25. after: click at 227,483<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,483">

26. after: click at 572,712<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 572,712">

27. after: click at 227,271<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 227,271">

28. after: click at 694,712<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 694,712">

29. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 0.6 s after click at 825,712">

30. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.1 s after click at 825,712">

31. 👁 watched, click at 227,380<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 227,380">

32. 👁 watched, 0.6 s after click at 227,380<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 227,380">

33. 👁 watched, 1.1 s after click at 227,380<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 227,380">

34. 👁 watched, click at 825,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 825,712">

35. 👁 watched, 0.5 s after click at 825,712<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.5 s after click at 825,712">

36. 👁 watched, 1 s after click at 825,712<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1 s after click at 825,712">

37. after: click at 825,712<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 825,712">

38. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 0.6 s after click at 155,324">

39. 👁 watched, click at 155,324<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, click at 155,324">

40. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 0.6 s after click at 155,324">

41. 👁 watched, click at 227,508<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 227,508">

42. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 227,508">

43. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 227,508">

44. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.6 s after click at 227,508">

45. 👁 watched, click at 694,712<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, click at 694,712">

46. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, 1.1 s after click at 694,712">

47. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 2.1 s after click at 694,712">

48. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 3.1 s after click at 694,712">

49. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 4.1 s after click at 694,712">

50. 👁 watched, 5.1 s after click at 694,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 5.1 s after click at 694,712">

51. 👁 watched, 6.1 s after click at 694,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 6.1 s after click at 694,712">

52. 👁 watched, 7.1 s after click at 694,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 7.1 s after click at 694,712">

53. 👁 watched, click at 694,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, click at 694,712">

54. 👁 watched, 1.1 s after click at 694,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 1.1 s after click at 694,712">

55. 👁 watched, 2.1 s after click at 694,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 2.1 s after click at 694,712">

56. 👁 watched, 3.1 s after click at 694,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 3.1 s after click at 694,712">

57. 👁 watched, 4.1 s after click at 694,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 4.1 s after click at 694,712">

58. 👁 watched, 5.1 s after click at 694,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 5.1 s after click at 694,712">

59. 👁 watched, 6.1 s after click at 694,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 6.1 s after click at 694,712">

60. 👁 watched, 7.1 s after click at 694,712<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 7.1 s after click at 694,712">

61. 👁 watched, wait 1 s<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, wait 1 s">

62. 👁 watched, wait 1 s<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, wait 1 s">

63. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

64. 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

65. 👁 watched, 10.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 10.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 155,324

<img src="final.png" width="512" alt="moving a feed's time back ten minutes: the final screen">
