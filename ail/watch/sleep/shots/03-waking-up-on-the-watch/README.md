# WatchSleep · waking up on the watch

✅ **Holds.** With a sleep since 8:44 PM and Main reading "Asleep 10m", tapping Woke up showed Logged with "Woke up at 8:54 PM" over "Slept 10m", spoken "Slept 10 minutes", with an Undo button. About five seconds later Logged closed by itself, and the sleep edge button now reads "Start sleep", spoken "Start sleep · Awake since 8:54 PM", while the watch's clock shows 8:54.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up on the watch
Given a sleep that started 10 minutes ago
When the parent taps Woke up
Then Logged reads "Woke up at" the time now over "Slept 10m", spoken "Slept 10 minutes", with Undo
And once Logged has closed, the sleep edge button reads "Start sleep", in the state "Awake since" the time now
```

**Test data**

- a sleep started at 8:50 PM on the watch, its start moved back to 8:44 PM in Time, then left running until Main read Asleep 10m
- an earlier sleep from 8:38 PM to 8:44 PM (6 minutes), left from setting up and not judged

**Steps** (65)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 155,324<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 155,324">

4. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 155,324">

5. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 155,324">

6. 👁 watched, 1.6 s after click at 155,324<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 155,324">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: wait 0.7 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.7 s">

9. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 227,480">

10. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 227,480">

11. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 227,480">

12. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 227,480">

13. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 227,480">

14. 👁 watched, click at 240,508<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 240,508">

15. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 240,508">

16. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 240,508">

17. 👁 watched, click at 240,508<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 240,508">

18. 👁 watched, 0.6 s after click at 240,508<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 240,508">

19. 👁 watched, 1.1 s after click at 240,508<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 240,508">

20. 👁 watched, click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 825,712">

21. 👁 watched, 0.6 s after click at 825,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 825,712">

22. 👁 watched, 1.1 s after click at 825,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 825,712">

23. 👁 watched, click at 695,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, click at 695,712">

24. 👁 watched, 0.6 s after click at 695,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 695,712">

25. 👁 watched, 1.1 s after click at 695,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 695,712">

26. 👁 watched, 1.6 s after click at 695,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 695,712">

27. 👁 watched, 2.1 s after click at 695,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 695,712">

28. 👁 watched, 2.6 s after click at 695,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after click at 695,712">

29. 👁 watched, click at 227,480<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, click at 227,480">

30. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 0.6 s after click at 227,480">

31. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 1.1 s after click at 227,480">

32. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.6 s after click at 227,480">

33. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 2.1 s after click at 227,480">

34. after: click at 227,480<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 227,480">

35. 👁 watched, 0.6 s after click at 228,191<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 0.6 s after click at 228,191">

36. 👁 watched, 1.1 s after click at 228,191<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 1.1 s after click at 228,191">

37. 👁 watched, 1.6 s after click at 228,191<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 1.6 s after click at 228,191">

38. after: click at 228,191<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 228,191">

39. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-39.png" width="512" alt="step 39: 👁 watched, 0.6 s after click at 155,324">

40. 👁 watched, 1 s after click at 155,324<br>
   <img src="step-40.png" width="512" alt="step 40: 👁 watched, 1 s after click at 155,324">

41. 👁 watched, click at 155,324<br>
   <img src="step-41.png" width="512" alt="step 41: 👁 watched, click at 155,324">

42. 👁 watched, 0.6 s after click at 155,324<br>
   <img src="step-42.png" width="512" alt="step 42: 👁 watched, 0.6 s after click at 155,324">

43. 👁 watched, 1.1 s after click at 155,324<br>
   <img src="step-43.png" width="512" alt="step 43: 👁 watched, 1.1 s after click at 155,324">

44. 👁 watched, click at 227,508<br>
   <img src="step-44.png" width="512" alt="step 44: 👁 watched, click at 227,508">

45. after: click at 155,324<br>
   <img src="step-45.png" width="512" alt="step 45: after: click at 155,324">

46. after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-46.png" width="512" alt="step 46: after: wait 15 s, not the 60 s asked for: a wait is at most 15 s, so a longer one takes several">

47. after: wait 15 s<br>
   <img src="step-47.png" width="512" alt="step 47: after: wait 15 s">

48. after: wait 15 s<br>
   <img src="step-48.png" width="512" alt="step 48: after: wait 15 s">

49. after: wait 15 s<br>
   <img src="step-49.png" width="512" alt="step 49: after: wait 15 s">

50. 👁 watched, 0.6 s after click at 227,480<br>
   <img src="step-50.png" width="512" alt="step 50: 👁 watched, 0.6 s after click at 227,480">

51. 👁 watched, 1.1 s after click at 227,480<br>
   <img src="step-51.png" width="512" alt="step 51: 👁 watched, 1.1 s after click at 227,480">

52. 👁 watched, 1.6 s after click at 227,480<br>
   <img src="step-52.png" width="512" alt="step 52: 👁 watched, 1.6 s after click at 227,480">

53. 👁 watched, 2.1 s after click at 227,480<br>
   <img src="step-53.png" width="512" alt="step 53: 👁 watched, 2.1 s after click at 227,480">

54. 👁 watched, 2.6 s after click at 227,480<br>
   <img src="step-54.png" width="512" alt="step 54: 👁 watched, 2.6 s after click at 227,480">

55. 👁 watched, 3.1 s after click at 227,480<br>
   <img src="step-55.png" width="512" alt="step 55: 👁 watched, 3.1 s after click at 227,480">

56. 👁 watched, 3.6 s after click at 227,480<br>
   <img src="step-56.png" width="512" alt="step 56: 👁 watched, 3.6 s after click at 227,480">

57. 👁 watched, 4.1 s after click at 227,480<br>
   <img src="step-57.png" width="512" alt="step 57: 👁 watched, 4.1 s after click at 227,480">

58. 👁 watched, 4.6 s after click at 227,480<br>
   <img src="step-58.png" width="512" alt="step 58: 👁 watched, 4.6 s after click at 227,480">

59. 👁 watched, 5.1 s after click at 227,480<br>
   <img src="step-59.png" width="512" alt="step 59: 👁 watched, 5.1 s after click at 227,480">

60. 👁 watched, 5.6 s after click at 227,480<br>
   <img src="step-60.png" width="512" alt="step 60: 👁 watched, 5.6 s after click at 227,480">

61. 👁 watched, 6.1 s after click at 227,480<br>
   <img src="step-61.png" width="512" alt="step 61: 👁 watched, 6.1 s after click at 227,480">

62. 👁 watched, 6.6 s after click at 227,480<br>
   <img src="step-62.png" width="512" alt="step 62: 👁 watched, 6.6 s after click at 227,480">

63. 👁 watched, 7.1 s after click at 227,480<br>
   <img src="step-63.png" width="512" alt="step 63: 👁 watched, 7.1 s after click at 227,480">

64. 👁 watched, 7.6 s after click at 227,480<br>
   <img src="step-64.png" width="512" alt="step 64: 👁 watched, 7.6 s after click at 227,480">

65. 👁 watched, 8.1 s after click at 227,480<br>
   <img src="step-65.png" width="512" alt="step 65: 👁 watched, 8.1 s after click at 227,480">

**The screen it ended on**, after: click at 227,480

<img src="final.png" width="512" alt="waking up on the watch: the final screen">
