# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 12:22 PM" (10 minutes before 12:32) and "Woke up too" was gone. Once Logged closed, Main kept the sleep running: the title reads "Asleep 7m", since 12:27 PM with the clock at 12:34, and the sleep edge button reads "Woke up". It says 7m rather than 5m because minutes passed while I switched the test clock and waited. Just after the switch to real time the top clock briefly read 12:32 while the title said 6m; they now agree.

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

- a sleep started on the watch, its start set to 12:27 PM, 5 minutes before the feed
- a food feed logged at 12:32 PM during that sleep, moved back to 12:22 PM

**Steps** (66)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. 👁 watched, 0.6 s after click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,382">

4. 👁 watched, 1.1 s after click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 227,382">

5. 👁 watched, 1.6 s after click at 227,382<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 227,382">

6. 👁 watched, wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, wait 0.5 s">

7. after: click at 227,382<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,382">

8. after: wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.5 s">

9. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 840,712">

10. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 840,712">

11. 👁 watched, click at 840,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 840,712">

12. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 840,712">

13. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 840,712">

14. 👁 watched, click at 228,191<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 228,191">

15. after: click at 840,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 840,712">

16. after: click at 299,324<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 299,324">

17. after: click at 227,508<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 227,508">

18. after: click at 840,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 840,712">

19. 👁 watched, 0.6 s after click at 227,270<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 227,270">

20. 👁 watched, 1.1 s after click at 227,270<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 227,270">

21. 👁 watched, 1.6 s after click at 227,270<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 227,270">

22. 👁 watched, click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 227,484">

23. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 227,484">

24. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 227,484">

25. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 227,484">

26. 👁 watched, click at 227,360<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 227,360">

27. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,360">

28. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,360">

29. 👁 watched, 1.6 s after click at 227,360<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,360">

30. 👁 watched, click at 227,360<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 227,360">

31. 👁 watched, 0.6 s after click at 227,360<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 227,360">

32. 👁 watched, 1.1 s after click at 227,360<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 227,360">

33. 👁 watched, 1.6 s after click at 227,360<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 227,360">

34. 👁 watched, click at 155,324<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, click at 155,324">

35. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 155,324">

36. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 155,324">

37. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 155,324">

38. after: click at 227,270<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 227,270">

39. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 155,324">

40. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1.1 s after click at 155,324">

41. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, 1.6 s after click at 155,324">

42. after: click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: after: click at 155,324">

43. 👁 watched, 0.6 s after click at 227,508<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 0.6 s after click at 227,508">

44. 👁 watched, 1.1 s after click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, 1.1 s after click at 227,508">

45. 👁 watched, 1.6 s after click at 227,508<br>
   <img src="step-45.png" width="512" alt="step 45: 👁 watched, 1.6 s after click at 227,508">

46. 👁 watched, click at 840,712<br>
   <img src="step-46.png" width="512" alt="step 46: 👁 watched, click at 840,712">

47. 👁 watched, 0.6 s after click at 840,712<br>
   <img src="step-47.png" width="512" alt="step 47: 👁 watched, 0.6 s after click at 840,712">

48. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-48.png" width="512" alt="step 48: 👁 watched, 1.1 s after click at 840,712">

49. 👁 watched, 1.6 s after click at 840,712<br>
   <img src="step-49.png" width="512" alt="step 49: 👁 watched, 1.6 s after click at 840,712">

50. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 2.1 s after click at 840,712">

51. 👁 watched, 2.6 s after click at 840,712<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 2.6 s after click at 840,712">

52. 👁 watched, click at 840,712<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, click at 840,712">

53. 👁 watched, 1.1 s after click at 840,712<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 1.1 s after click at 840,712">

54. 👁 watched, 2.1 s after click at 840,712<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.1 s after click at 840,712">

55. 👁 watched, 3.1 s after click at 840,712<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 840,712">

56. 👁 watched, 4.1 s after click at 840,712<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 4.1 s after click at 840,712">

57. 👁 watched, 5.1 s after click at 840,712<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 5.1 s after click at 840,712">

58. 👁 watched, 6.1 s after click at 840,712<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 6.1 s after click at 840,712">

59. 👁 watched, 7.1 s after click at 840,712<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 7.1 s after click at 840,712">

60. 👁 watched, wait 3 s<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, wait 3 s">

61. 👁 watched, 2.1 s after wait 3 s<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 2.1 s after wait 3 s">

62. 👁 watched, 4.1 s after wait 3 s<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 4.1 s after wait 3 s">

63. 👁 watched, 6.1 s after wait 3 s<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 6.1 s after wait 3 s">

64. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

65. 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 5.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

66. 👁 watched, 10.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-66.png" width="512" alt="step 66: 👁 watched, 10.1 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
